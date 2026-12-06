package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.poly.sof309.ui.pages.*;

import org.testng.annotations.*;

public class CrudTest extends BaseUiTest {
    private CrudPage page;
    private final String name =
            "QA_W4_" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    private final String changedName = name + "_B";

    @BeforeClass(alwaysRun = true)
    public void dangNhapAdmin() {
        LoginPage login = new LoginPage(driver, baseUrl);
        login.open();
        login.login("qa_admin_w4", "Admin123!");
        login.waitForPath("/admin/dashboard");
        page = new CrudPage(driver, baseUrl);
        page.open();
    }

    @Test(
            groups = {"frontend", "smoke"},
            description = "UI_CRUD_01 - Thêm bản ghi thử mới")
    public void testThem() {
        page.create(name);
        assertTrue(page.has(name), "Phải thấy dữ liệu vừa thêm");
    }

    @Test(
            dependsOnMethods = "testThem",
            groups = {"frontend", "smoke"},
            description = "UI_CRUD_02 - Tải lại để kiểm tra dữ liệu được lưu")
    public void testDoc() {
        page.open();
        assertTrue(page.has(name));
        assertTrue(page.details(name).contains("4 người"));
    }

    @Test(
            dependsOnMethods = "testDoc",
            groups = {"frontend", "regression"},
            description = "UI_CRUD_03 - Sửa rồi tải lại kiểm tra")
    public void testSua() {
        page.update(name, changedName);
        page.open();
        assertTrue(page.has(changedName));
        assertFalse(page.has(name));
        assertTrue(page.details(changedName).contains("6 người"));
    }

    @Test(
            dependsOnMethods = "testSua",
            groups = {"frontend", "regression"},
            description = "UI_CRUD_04 - Xóa đúng bản ghi do ca test tạo")
    public void testXoa() {
        page.delete(changedName);
        page.open();
        assertFalse(page.has(changedName));
    }

    @AfterClass(alwaysRun = true)
    public void donDuLieuThu() {
        if (page == null || driver == null) return;
        page.open();
        if (page.has(name)) page.delete(name);
        if (page.has(changedName)) page.delete(changedName);
    }
}
