package controller.admin;

import entity.User;
import entity.UserRole;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;
import service.impl.UserServiceImpl;

import java.io.IOException;

@WebServlet("/admin/updateUser")
public class AdminUpdateUserController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }

        int id = Integer.parseInt(idParam);
        User user = userService.findById(id);

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }

        req.setAttribute("user", user);
        req.getRequestDispatcher("/views/admin/updateUser.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String roleParam = req.getParameter("role");

        try {
            User user = userService.findById(id);
            if (user == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/users");
                return;
            }

            user.setUsername(username);
            user.setEmail(email);
            if (password != null && !password.isEmpty()) {
                user.setPassword(password);
            }
            user.setRole(UserRole.valueOf(roleParam));

            userService.update(user);

            // Redirect về list user
            resp.sendRedirect(req.getContextPath() + "/admin/users");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Có lỗi xảy ra khi cập nhật user!");
            req.getRequestDispatcher("/views/admin/updateUser.jsp").forward(req, resp);
        }
    }

}
