package Service;

import java.io.File;
import java.util.List;

import Controller.Constant;
import DAO.CategoryDao;
import DAO.CategoryDaoImpl;
import Model.Category;





public class CategoryServiceImpl implements CategoryService {
    private CategoryDao categoryDao = new CategoryDaoImpl();

    @Override
    public void insert(Category category) {
        categoryDao.insert(category);
    }

    @Override
    public void edit(Category newCategory) {
        Category oldCategory = categoryDao.get(newCategory.getCateId());
        if (oldCategory != null) {
            oldCategory.setCateName(newCategory.getCateName());
            if (newCategory.getIcon() != null && !newCategory.getIcon().isEmpty()) {
                // Xóa ảnh cũ nếu tồn tại
                String oldFileName = oldCategory.getIcon();
                if (oldFileName != null && !oldFileName.isEmpty()) {
                    File oldFile = new File(Constant.DIR + "/category/" + oldFileName);
                    if (oldFile.exists()) {
                        oldFile.delete();
                    }
                }
                // Cập nhật ảnh mới
                oldCategory.setIcon(newCategory.getIcon());
            }
            categoryDao.edit(oldCategory);
        }
    }

    @Override
    public void delete(int id) {
        // Xóa ảnh liên quan trước khi xóa danh mục
        Category category = categoryDao.get(id);
        if (category != null && category.getIcon() != null && !category.getIcon().isEmpty()) {
            File file = new File(Constant.DIR + "/category/" + category.getIcon());
            if (file.exists()) {
                file.delete();
            }
        }
        categoryDao.delete(id);
    }

    @Override
    public Category get(int id) {
        return categoryDao.get(id);
    }

    @Override
    public Category get(String name) {
        return categoryDao.get(name);
    }

    @Override
    public List<Category> getAll() {
        return categoryDao.getAll();
    }

    @Override
    public List<Category> search(String keyword) {
        return categoryDao.search(keyword);
    }
}