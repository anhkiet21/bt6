package controller.category;

import entity.Category;
import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import service.CategoryService;
import service.impl.CategoryServiceImpl;

import java.io.File;
import java.io.IOException;

@WebServlet("/categories/create")
@MultipartConfig // Bắt buộc để xử lý file upload
public class CategoryCreateController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CategoryService categoryService;

    @Override
    public void init() throws ServletException {
        categoryService = new CategoryServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/category-create.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String categoryname = req.getParameter("categoryname");

        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Part filePart = req.getPart("icon"); 
        String fileName = null;
        String uploadDir = getServletContext().getRealPath("/uploads/icons");

        File uploadFolder = new File(uploadDir);
        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs(); 
        }

        if (filePart != null && filePart.getSize() > 0) {
            fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            filePart.write(uploadDir + File.separator + fileName);
        }

        // Tạo Category
        Category category = new Category();
        category.setCategoryname(categoryname);
        category.setUser(currentUser);
        category.setIcon(fileName != null ? "uploads/icons/" + fileName : null);

        try {
            categoryService.create(category);
            resp.sendRedirect(req.getContextPath() + "/categories");
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tạo category!");
            req.getRequestDispatcher("/views/category-create.jsp").forward(req, resp);
        }
    }
}
