package kz.bitlab.trello_project_140.services;

import kz.bitlab.trello_project_140.entities.TaskCategories;

import java.util.List;

public interface CategoryService {
    List<TaskCategories> getCategories();

    void addCategory(TaskCategories category);

    boolean deleteCategory(Long id);

    TaskCategories getCategory(Long id);
}
