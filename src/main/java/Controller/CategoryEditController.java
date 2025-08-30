package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;


import java.io.File;
import java.io.IOException;
import Controller.Constant;

import Model.Category;
import Service.CategoryService;
import Service.CategoryServiceImpl;

@WebServlet(urlPatterns = {"/category/edit"})
@MultipartConfig
public class CategoryEditController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        Category category = cateService.get(Integer.parseInt(id));
        req.setAttribute("category", category);
        req.getRequestDispatcher("/edit-category.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Category category = new Category();
        resp.setContentType("text/html; charset=UTF-8");
        req.setCharacterEncoding("UTF-8");

        try {
            String id = req.getParameter("id");
            String name = req.getParameter("name");
            Part iconPart = req.getPart("icon");

            category.setCateId(Integer.parseInt(id));
            category.setCateName(name);

            if (iconPart != null && iconPart.getSize() > 0) {
                String originalFileName = iconPart.getSubmittedFileName();
                String ext = originalFileName.substring(originalFileName.lastIndexOf("."));
                String fileName = System.currentTimeMillis() + ext;
                String filePath = Constant.DIR + "/category/" + fileName;
                iconPart.write(filePath);
                category.setIcon("category/" + fileName);
            } else {
                category.setIcon(null);
            }

            cateService.edit(category);
            resp.sendRedirect(req.getContextPath() + "/category/list");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/category/list?error=true");
        }
    }
}
