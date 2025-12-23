package kz.bitlab.trello_project_140.services.impls;

import kz.bitlab.trello_project_140.entities.TaskCategories;
import kz.bitlab.trello_project_140.repositories.CategoryRepository;
import kz.bitlab.trello_project_140.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    @Override
    public List<TaskCategories> getCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void addCategory(TaskCategories category) {
        categoryRepository.save(category);
    }

    @Override
    public boolean deleteCategory(Long id) {
        TaskCategories taskCategory = categoryRepository.findById(id).orElse(null);
        if (taskCategory == null) {
            return false;
        } else {
            categoryRepository.deleteById(id);
            return true;
        }
    }

    @Override
    public TaskCategories getCategory(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

}
