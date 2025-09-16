package controller.category;

import entity.Category;
import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.CategoryService;
import service.impl.CategoryServiceImpl;

import java.io.IOException;

@WebServlet("/categories/delete")
public class CategoryDeleteController extends HttpServlet {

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

        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Category category = categoryService.findById(id);
        if (category != null) {
            try {
                categoryService.delete(category);
            } catch (Exception e) {
                e.printStackTrace();
                req.setAttribute("error", "Không thể xoá category!");
            }
        }
        resp.sendRedirect(req.getContextPath() + "/categories");
    }
}
