package controller.video;

import entity.Video;
import entity.Category;
import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import service.VideoService;
import service.impl.VideoServiceImpl;
import service.CategoryService;
import service.impl.CategoryServiceImpl;

import java.io.File;
import java.io.IOException;

@WebServlet("/videos/update")
@MultipartConfig
public class VideoUpdateController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private VideoService videoService;
    private CategoryService categoryService;

    @Override
    public void init() throws ServletException {
        videoService = new VideoServiceImpl();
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

        long videoId = Long.parseLong(idParam);
        Video video = videoService.findById(videoId);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        req.setAttribute("video", video);
        req.getRequestDispatcher("/views/video-update.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        long id = Long.parseLong(req.getParameter("id"));
        String name = req.getParameter("name");

        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Video video = videoService.findById(id);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        video.setName(name);

        Part videoPart = req.getPart("videoFile"); 
        if (videoPart != null && videoPart.getSize() > 0) {
            String uploadDir = getServletContext().getRealPath("/upload/video");
            File uploadFolder = new File(uploadDir);
            if (!uploadFolder.exists()) uploadFolder.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + videoPart.getSubmittedFileName();
            videoPart.write(uploadDir + File.separator + fileName);

            video.setUrl("upload/video/" + fileName);
        }

        try {
            videoService.update(video);
            resp.sendRedirect(req.getContextPath() + "/videos?categoryId=" + video.getCategory().getId());
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể cập nhật video!");
            req.setAttribute("video", video);
            req.getRequestDispatcher("/views/video-update.jsp").forward(req, resp);
        }
    }
}
