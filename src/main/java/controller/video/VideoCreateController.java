package controller.video;

import entity.User;
import entity.Video;
import entity.Category;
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

@WebServlet("/videos/create")
@MultipartConfig
public class VideoCreateController extends HttpServlet {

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

        String categoryIdParam = req.getParameter("categoryId");
        if (categoryIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        req.setAttribute("categoryId", categoryIdParam);
        req.getRequestDispatcher("/views/video-create.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        long categoryId = Long.parseLong(req.getParameter("categoryId"));

        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Category category = categoryService.findById((int) categoryId);
        if (category == null) {
            resp.sendRedirect(req.getContextPath() + "/categories");
            return;
        }

        Part videoPart = req.getPart("videoFile"); // input type="file" name="videoFile"
        String videoFileName = null;
        if (videoPart != null && videoPart.getSize() > 0) {
            String uploadDir = getServletContext().getRealPath("/upload/video");
            File uploadFolder = new File(uploadDir);
            if (!uploadFolder.exists()) uploadFolder.mkdirs();

            videoFileName = System.currentTimeMillis() + "_" + videoPart.getSubmittedFileName();
            videoPart.write(uploadDir + File.separator + videoFileName);
        }

        Video video = new Video();
        video.setName(name);
        video.setCategory(category);
        video.setUrl(videoFileName != null ? "uploads/video/" + videoFileName : null);

        try {
            videoService.insert(video);
            resp.sendRedirect(req.getContextPath() + "/videos?categoryId=" + categoryId);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tạo video!");
            req.setAttribute("categoryId", categoryId);
            req.getRequestDispatcher("/views/video-create.jsp").forward(req, resp);
        }
    }
}
