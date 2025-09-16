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

@WebServlet("/categories/update")
@MultipartConfig
public class CategoryUpdateController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CategoryService categoryService;

    @Override
    public void init() throws ServletException {
        categoryService = new CategoryServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        int id = Integer.parseInt(idParam);
        Category category = categoryService.findById(id);

        if (category == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        req.setAttribute("category", category);
        req.getRequestDispatcher("/views/category-update.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idParam = req.getParameter("id");
        int id = Integer.parseInt(idParam);

        String categoryname = req.getParameter("categoryname");

        // Check login
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Category category = categoryService.findById(id);
        if (category == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        category.setCategoryname(categoryname);
        category.setUser(currentUser);

        Part filePart = req.getPart("icon");
        if (filePart != null && filePart.getSize() > 0) {
            String uploadDir = getServletContext().getRealPath("/uploads/icons");
            File uploadFolder = new File(uploadDir);
            if (!uploadFolder.exists()) uploadFolder.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            filePart.write(uploadDir + File.separator + fileName);

            category.setIcon("uploads/icons/" + fileName);
        }

        try {
            categoryService.update(category);
            resp.sendRedirect(req.getContextPath() + "/categories");
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể cập nhật category!");
            req.setAttribute("category", category);
            req.getRequestDispatcher("/views/category-update.jsp").forward(req, resp);
        }
    }
}
