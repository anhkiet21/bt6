package controller.video;

import entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.VideoService;
import service.impl.VideoServiceImpl;

import java.io.IOException;

@WebServlet("/videos/delete")
public class VideoDeleteController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private VideoService videoService;

    @Override
    public void init() throws ServletException {
        videoService = new VideoServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        long videoId = Long.parseLong(idParam);
        Video video = videoService.findById(videoId);

        if (video != null) {
            long categoryId = video.getCategory().getId();
            videoService.delete(videoId);
            resp.sendRedirect(req.getContextPath() + "/videos?categoryId=" + categoryId);
        } else {
            resp.sendRedirect(req.getContextPath() + "/categories");
        }
    }
}
