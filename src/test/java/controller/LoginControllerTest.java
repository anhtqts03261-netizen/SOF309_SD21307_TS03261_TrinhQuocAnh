package controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import dao.impl.UserDAOImpl;

import entity.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.mockito.*;

@Timeout(2)
class LoginControllerTest {
    HttpServletRequest req;
    HttpServletResponse res;
    HttpSession oldSession, session;
    RequestDispatcher dispatcher;
    MockedConstruction<UserDAOImpl> scope;
    UserDAOImpl dao;
    LoginController controller;

    @BeforeEach
    void setup() {
        req = mock(HttpServletRequest.class);
        res = mock(HttpServletResponse.class);
        oldSession = mock(HttpSession.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getSession()).thenReturn(oldSession);
        when(req.getSession(true)).thenReturn(session);
        when(req.getContextPath()).thenReturn("/restaurant");
        when(req.getRequestDispatcher(anyString())).thenReturn(dispatcher);
        when(req.getParameter("username")).thenReturn("staff");
        when(req.getParameter("password")).thenReturn("123456");
        scope = mockConstruction(UserDAOImpl.class);
        controller = new LoginController();
        dao = scope.constructed().get(0);
    }

    @AfterEach
    void close() {
        if (scope != null) scope.close();
    }

    User account(String role, Boolean active) {
        User u = new User();
        u.setRole(role);
        u.setIsActive(active);
        when(dao.checkLogin("staff", "123456")).thenReturn(u);
        return u;
    }

    @ParameterizedTest
    @CsvSource({
        "ADMIN,/admin/dashboard",
        "WAITER,/waiter/dashboard",
        "CHEF,/kitchen/dashboard",
        "STOREKEEPER,/storekeeper/dashboard",
        "CASHIER,/cashier/dashboard"
    })
    void roles(String role, String path) throws Exception {
        User u = account(role, true);
        controller.doPost(req, res);
        verify(oldSession).invalidate();
        verify(session).setAttribute("user", u);
        verify(res).sendRedirect("/restaurant" + path);
    }

    @Test
    void locked() throws Exception {
        account("ADMIN", false);
        controller.doPost(req, res);
        verify(req).setAttribute("error", "Tài khoản đã bị khóa!");
        verify(dispatcher).forward(req, res);
        verify(session, never()).setAttribute(anyString(), any());
    }

    @Test
    void wrongPassword() throws Exception {
        controller.doPost(req, res);
        verify(req).setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
        verify(dispatcher).forward(req, res);
        verify(res, never()).sendRedirect(anyString());
    }

    @Test
    void unknownRole() throws Exception {
        account("UNKNOWN", true);
        controller.doPost(req, res);
        verify(session).invalidate();
        verify(res).sendRedirect("/restaurant/login");
    }

    @Test
    void getForm() throws Exception {
        controller.doGet(req, res);
        verify(req).getRequestDispatcher("/login.jsp");
        verify(dispatcher).forward(req, res);
    }
}
