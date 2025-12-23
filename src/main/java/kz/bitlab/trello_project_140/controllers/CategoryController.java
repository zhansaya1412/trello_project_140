package kz.bitlab.trello_project_140.controllers;

import kz.bitlab.trello_project_140.entities.Folders;
import kz.bitlab.trello_project_140.entities.TaskCategories;
import kz.bitlab.trello_project_140.services.CategoryService;
import kz.bitlab.trello_project_140.services.FolderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping(value = "/categories")
    public String getHomePage(Model model) {
        List<TaskCategories> categories = categoryService.getCategories();
        model.addAttribute("categories", categories);
        return "categories";
    }


    @PostMapping(value = "/addCategory")
    public String getHomePage(@RequestParam(name = "categoryName") String categoryName) {
        TaskCategories taskCategory = new TaskCategories();
        taskCategory.setName(categoryName);
        categoryService.addCategory(taskCategory);
        return "redirect:/categories";
    }

    @PostMapping(value = "/delete-category/{id}")
    public String getHomePage(@PathVariable(value = "id") Long id) {
        if(categoryService.deleteCategory(id)) {
            return "redirect:/categories";
        } else {
            return "redirect:/categories?error";
        }
    }

}
