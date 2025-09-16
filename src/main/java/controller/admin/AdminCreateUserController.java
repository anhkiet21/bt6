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

@WebServlet("/admin/createUser")
public class AdminCreateUserController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/admin/createUser.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String roleParam = req.getParameter("role");

        try {
            if (userService.findByUserName(username) != null) {
                req.setAttribute("error", "Username đã tồn tại!");
                req.getRequestDispatcher("/views/admin/createUser.jsp").forward(req, resp);
                return;
            }

            UserRole role = UserRole.valueOf(roleParam);

            User newUser = new User();
            newUser.setUsername(username);
            newUser.setEmail(email);
            newUser.setPassword(password);
            newUser.setRole(role);

            userService.create(newUser);

            resp.sendRedirect(req.getContextPath() + "/admin/users");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Có lỗi xảy ra khi tạo user!");
            req.getRequestDispatcher("/views/admin/createUser.jsp").forward(req, resp);
        }
    }

}
