package controller.admin;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import dao.impl.RestaurantTableDAOImpl;

import entity.RestaurantTables;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.mockito.*;

import java.util.List;

@Timeout(2)
class TableCrudControllerTest {
    HttpServletRequest req;
    HttpServletResponse res;
    RequestDispatcher dispatcher;
    MockedConstruction<RestaurantTableDAOImpl> scope;

    @BeforeEach
    void setup() {
        req = mock(HttpServletRequest.class);
        res = mock(HttpServletResponse.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getContextPath()).thenReturn("/restaurant");
        when(req.getRequestDispatcher(anyString())).thenReturn(dispatcher);
        scope = mockConstruction(RestaurantTableDAOImpl.class);
    }

    @AfterEach
    void close() {
        if (scope != null) scope.close();
    }

    RestaurantTableDAOImpl dao() {
        return scope.constructed().get(scope.constructed().size() - 1);
    }

    @ParameterizedTest(name = "Capacity {0}: hành vi hiện tại")
    @CsvSource({"-1", "0", "1", "2", "4", "2147483647"})
    void capacityBoundaries(int capacity) throws Exception {
        TableAddController c = new TableAddController();
        when(req.getParameter("tableName")).thenReturn("Bàn thử");
        when(req.getParameter("capacity")).thenReturn("" + capacity);
        when(req.getParameter("status")).thenReturn("EMPTY");
        c.doPost(req, res);
        ArgumentCaptor<RestaurantTables> cap = ArgumentCaptor.forClass(RestaurantTables.class);
        verify(dao()).insert(cap.capture());
        assertEquals(capacity, cap.getValue().getCapacity());
        assertEquals("Bàn thử", cap.getValue().getTableName());
        assertEquals("EMPTY", cap.getValue().getStatus());
        verify(res).sendRedirect("/restaurant/admin/table");
    }

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {"abc", "1.5", "2147483648", " 4 "})
    void invalidCapacityThrows(String value) {
        TableAddController c = new TableAddController();
        when(req.getParameter("capacity")).thenReturn(value);
        assertThrows(NumberFormatException.class, () -> c.doPost(req, res));
        verify(dao(), never()).insert(any());
    }

    @ParameterizedTest
    @CsvSource({"EMPTY,false", "RESERVED,false", "SERVING,true"})
    void deleteStatus(String status, boolean blocked) throws Exception {
        TableDeleteController c = new TableDeleteController();
        when(req.getParameter("id")).thenReturn("10");
        RestaurantTables t = new RestaurantTables();
        t.setStatus(status);
        when(dao().findById(10)).thenReturn(t);
        c.doGet(req, res);
        verify(dao(), times(blocked ? 0 : 1)).delete(10);
        verify(res).sendRedirect("/restaurant/admin/table" + (blocked ? "?error=serving" : ""));
    }

    @Test
    void deleteMissingId() throws Exception {
        TableDeleteController c = new TableDeleteController();
        when(req.getParameter("id")).thenReturn("999");
        c.doGet(req, res);
        verify(dao(), never()).delete(any());
        verify(res).sendRedirect("/restaurant/admin/table");
    }

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {"abc", "1.5"})
    void invalidDeleteId(String id) {
        TableDeleteController c = new TableDeleteController();
        when(req.getParameter("id")).thenReturn(id);
        assertThrows(NumberFormatException.class, () -> c.doGet(req, res));
        verifyNoInteractions(dao());
    }

    @ParameterizedTest
    @CsvSource({"EMPTY,true", "RESERVED,false", "SERVING,true"})
    void edit(String status, boolean active) throws Exception {
        TableEditController c = new TableEditController();
        when(req.getParameter("tableId")).thenReturn("10");
        RestaurantTables t = new RestaurantTables();
        when(dao().findById(10)).thenReturn(t);
        when(req.getParameter("tableName")).thenReturn("Bàn 10");
        when(req.getParameter("capacity")).thenReturn("6");
        when(req.getParameter("position")).thenReturn("Tầng 2");
        when(req.getParameter("status")).thenReturn(status);
        when(req.getParameter("isActive")).thenReturn("" + active);
        c.doPost(req, res);
        verify(dao()).update(t);
        assertEquals(6, t.getCapacity());
        assertEquals("Bàn 10", t.getTableName());
        assertEquals("Tầng 2", t.getPosition());
        assertEquals(status, t.getStatus());
        assertEquals(active, t.getIsActive());
        verify(res).sendRedirect("/restaurant/admin/table");
    }

    @Test
    void listAndCounters() throws Exception {
        TableController c = new TableController();
        List<RestaurantTables> tables = List.of(new RestaurantTables());
        when(dao().findAll()).thenReturn(tables);
        when(dao().countAll()).thenReturn(6);
        when(dao().countEmpty()).thenReturn(3);
        when(dao().countServing()).thenReturn(2);
        when(dao().countReserved()).thenReturn(1);
        c.doGet(req, res);
        verify(req).setAttribute("tables", tables);
        verify(req).setAttribute("totalTable", 6);
        verify(req).setAttribute("available", 3);
        verify(req).setAttribute("occupied", 2);
        verify(req).setAttribute("reserved", 1);
        verify(dispatcher).forward(req, res);
    }

    @Test
    void editForm() throws Exception {
        TableEditController c = new TableEditController();
        when(req.getParameter("id")).thenReturn("10");
        RestaurantTables t = new RestaurantTables();
        when(dao().findById(10)).thenReturn(t);
        c.doGet(req, res);
        verify(req).setAttribute("table", t);
        verify(req).getRequestDispatcher("/admin/table-edit.jsp");
        verify(dispatcher).forward(req, res);
    }

    @Test
    void addForm() throws Exception {
        new TableAddController().doGet(req, res);
        verify(req).getRequestDispatcher("/admin/table-add.jsp");
        verify(dispatcher).forward(req, res);
    }
}
