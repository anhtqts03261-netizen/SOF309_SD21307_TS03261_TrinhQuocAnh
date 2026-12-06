package controller.client;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import dao.impl.CustomerDAOImpl;

import entity.Customer;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.mockito.*;

@Timeout(2)
class ClientRegisterControllerTest {
    HttpServletRequest req;
    HttpServletResponse res;
    RequestDispatcher dispatcher;
    MockedConstruction<CustomerDAOImpl> scope;
    CustomerDAOImpl dao;
    ClientRegisterController controller;

    @BeforeEach
    void setup() {
        req = mock(HttpServletRequest.class);
        res = mock(HttpServletResponse.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getRequestDispatcher(anyString())).thenReturn(dispatcher);
        when(req.getContextPath()).thenReturn("/restaurant");
        when(req.getParameter("fullName")).thenReturn("Trịnh Quốc Anh");
        when(req.getParameter("phone")).thenReturn("0901234567");
        when(req.getParameter("email")).thenReturn("anh@example.com");
        when(req.getParameter("password")).thenReturn("Ab1!aaaa");
        when(req.getParameter("confirmPassword")).thenReturn("Ab1!aaaa");
        scope = mockConstruction(CustomerDAOImpl.class);
        controller = new ClientRegisterController();
        dao = scope.constructed().get(0);
    }

    @AfterEach
    void close() {
        if (scope != null) scope.close();
    }

    void rejected(String message) throws Exception {
        controller.doPost(req, res);
        verify(req).setAttribute("error", message);
        verify(dispatcher).forward(req, res);
        verify(dao, never()).insert(any());
        verify(res, never()).sendRedirect(anyString());
    }

    @ParameterizedTest(name = "Bắt buộc {0}, giá trị [{1}]")
    @CsvSource(
            value = {
                "fullName|''",
                "fullName|' '",
                "phone|''",
                "phone|' '",
                "email|''",
                "email|' '",
                "password|''",
                "password|' '"
            },
            delimiter = '|')
    void requiredFields(String field, String value) throws Exception {
        when(req.getParameter(field)).thenReturn(value);
        rejected("Vui lòng nhập đầy đủ thông tin.");
    }

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {"wrong", "ab1!aaaa", "Ab1!aaaa "})
    void confirmationMismatch(String value) throws Exception {
        when(req.getParameter("confirmPassword")).thenReturn(value);
        rejected("Mật khẩu xác nhận không khớp.");
    }

    @Test
    void duplicatePhone() throws Exception {
        when(dao.existsPhone("0901234567")).thenReturn(true);
        rejected("Số điện thoại đã tồn tại.");
        verify(dao, never()).existsEmail(anyString());
    }

    @Test
    void duplicateEmail() throws Exception {
        when(dao.existsEmail("anh@example.com")).thenReturn(true);
        rejected("Email đã tồn tại.");
    }

    @ParameterizedTest(name = "Hành vi hiện tại: mật khẩu {0} ký tự được chuyển DAO")
    @CsvSource({"1", "7", "8", "9", "255", "256", "257"})
    void passwordBoundaries(int length) throws Exception {
        String password = "a".repeat(length);
        when(req.getParameter("password")).thenReturn(password);
        when(req.getParameter("confirmPassword")).thenReturn(password);
        controller.doPost(req, res);
        ArgumentCaptor<Customer> cap = ArgumentCaptor.forClass(Customer.class);
        verify(dao).insert(cap.capture());
        assertEquals(password, cap.getValue().getPassword());
        assertEquals("BRONZE", cap.getValue().getRank());
        assertNotNull(cap.getValue().getCreatedDate());
        assertEquals("Trịnh Quốc Anh", cap.getValue().getFullName());
        assertEquals("0901234567", cap.getValue().getPhone());
        assertEquals("anh@example.com", cap.getValue().getEmail());
        verify(res).sendRedirect("/restaurant/client/login");
    }

    @ParameterizedTest
    @ValueSource(strings = {"fullName", "phone", "email", "password"})
    void missingParameterCurrentlyThrows(String field) {
        when(req.getParameter(field)).thenReturn(null);
        assertThrows(NullPointerException.class, () -> controller.doPost(req, res));
        verify(dao, never()).insert(any());
    }

    @Test
    void getForm() throws Exception {
        controller.doGet(req, res);
        verify(req).getRequestDispatcher("/client/register.jsp");
        verify(dispatcher).forward(req, res);
    }
}
