package controller.video;

import entity.User;
import entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.VideoService;
import service.impl.VideoServiceImpl;

import java.io.IOException;
import java.util.List;

@WebServlet("/videos")
public class VideoListController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private VideoService videoService;

    @Override
    public void init() throws ServletException {
        videoService = new VideoServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Check login
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String categoryIdParam = req.getParameter("categoryId");
        if (categoryIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        long categoryId = Long.parseLong(categoryIdParam);

        // Lấy từ khóa search nếu có
        String keyword = req.getParameter("keyword");

        List<Video> videos;
        if (keyword != null && !keyword.isEmpty()) {
            videos = videoService.searchByNameAndCategory(keyword, categoryId);
        } else {
            videos = videoService.findByCategoryId(categoryId);
        }

        req.setAttribute("videos", videos);
        req.setAttribute("categoryId", categoryId);
        req.setAttribute("keyword", keyword); // để giữ lại input khi search
        req.getRequestDispatcher("/views/video-list.jsp").forward(req, resp);
    }
}
