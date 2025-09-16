package filter;

import entity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebFilter("/*")  // áp dụng cho tất cả request
public class RoleFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        // Cho qua nếu là login, register, hoặc file tĩnh
        if (uri.endsWith("/login") || uri.endsWith("/login.jsp")
                || uri.endsWith("/register") || uri.endsWith("/register.jsp")
                || uri.contains("/css/") || uri.contains("/js/") || uri.contains("/images/") || uri.contains("/categories/")) {
            chain.doFilter(request, response);
            return;
        }

        // Kiểm tra session
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User currentUser = (User) session.getAttribute("currentUser");
        String role = currentUser.getRole().name(); 

        if (uri.startsWith(req.getContextPath() + "/user/") && !role.equals("USER")) {
            resp.sendRedirect(req.getContextPath() + "/accessDenied.jsp");
            return;
        }
        if (uri.startsWith(req.getContextPath() + "/admin/") && !role.equals("ADMIN")) {
            resp.sendRedirect(req.getContextPath() + "/accessDenied.jsp");
            return;
        }

        chain.doFilter(request, response);
    }
}
