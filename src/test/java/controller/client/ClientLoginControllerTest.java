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
class ClientLoginControllerTest {
    HttpServletRequest req;
    HttpServletResponse res;
    HttpSession session;
    RequestDispatcher dispatcher;
    MockedConstruction<CustomerDAOImpl> scope;
    CustomerDAOImpl dao;
    ClientLoginController controller;

    @BeforeEach
    void setup() {
        req = mock(HttpServletRequest.class);
        res = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getSession()).thenReturn(session);
        when(req.getContextPath()).thenReturn("/restaurant");
        when(req.getRequestDispatcher(anyString())).thenReturn(dispatcher);
        scope = mockConstruction(CustomerDAOImpl.class);
        controller = new ClientLoginController();
        dao = scope.constructed().get(0);
    }

    @AfterEach
    void close() {
        if (scope != null) scope.close();
    }

    @ParameterizedTest
    @CsvSource(
            value = {
                "0901234567|wrong",
                "unknown|Ab1!aaaa",
                "''|Ab1!aaaa",
                "0901234567|''",
                "' '|x",
                "NULL|NULL"
            },
            delimiter = '|',
            nullValues = "NULL")
    void invalidCredentials(String phone, String password) throws Exception {
        when(req.getParameter("phone")).thenReturn(phone);
        when(req.getParameter("password")).thenReturn(password);
        controller.doPost(req, res);
        verify(dao).login(phone, password);
        verify(req).setAttribute("error", "Sai số điện thoại hoặc mật khẩu.");
        verify(dispatcher).forward(req, res);
        verify(session, never()).setAttribute(anyString(), any());
        verify(res, never()).sendRedirect(anyString());
    }

    @Test
    void success() throws Exception {
        Customer c = new Customer();
        when(req.getParameter("phone")).thenReturn("0901234567");
        when(req.getParameter("password")).thenReturn("Ab1!aaaa");
        when(dao.login("0901234567", "Ab1!aaaa")).thenReturn(c);
        controller.doPost(req, res);
        verify(session).setAttribute("customer", c);
        verify(res).sendRedirect("/restaurant/client/home");
    }

    @Test
    void getForm() throws Exception {
        controller.doGet(req, res);
        verify(req).getRequestDispatcher("/client/login.jsp");
        verify(dispatcher).forward(req, res);
    }
}
