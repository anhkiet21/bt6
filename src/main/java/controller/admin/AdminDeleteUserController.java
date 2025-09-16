package controller.admin;

import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;
import service.impl.UserServiceImpl;

import java.io.IOException;

@WebServlet("/admin/deleteUser")
public class AdminDeleteUserController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                int id = Integer.parseInt(idParam);

                User user = userService.findById(id);
                if (user != null) {
                    userService.delete(user);
                }
            }

            resp.sendRedirect(req.getContextPath() + "/admin/users");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể xóa user!");
            req.getRequestDispatcher("/views/admin/listUser.jsp").forward(req, resp);
        }
    }
}
