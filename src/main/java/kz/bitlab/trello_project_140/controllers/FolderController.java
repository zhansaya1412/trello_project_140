package kz.bitlab.trello_project_140.controllers;

import kz.bitlab.trello_project_140.entities.Folders;
import kz.bitlab.trello_project_140.entities.TaskCategories;
import kz.bitlab.trello_project_140.entities.Tasks;
import kz.bitlab.trello_project_140.repositories.FolderRepository;
import kz.bitlab.trello_project_140.repositories.TaskRepository;
import kz.bitlab.trello_project_140.services.CategoryService;
import kz.bitlab.trello_project_140.services.FolderService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class FolderController {

    private final FolderService folderService;
    private final CategoryService categoryService;
    private final FolderRepository folderRepository;
    private final TaskRepository taskRepository;

    @GetMapping(value = "/")
    public String getHomePage(Model model) {
        List<Folders> folders = folderService.getFolders();
        model.addAttribute("folders", folders);
        return "home";
    }

    @PostMapping(value = "/addFolder")
    public String getHomePage(@RequestParam(name = "folderName") String folderName) {
        Folders folder = new Folders();
        folder.setName(folderName);
        folderService.addFolder(folder);
        return "redirect:/";
    }

    @GetMapping(value = "/details-folder/{id}")
    public String getHomePage(@PathVariable(value = "id") Long id, Model model) {
        Folders folder = folderService.getFolder(id);
        model.addAttribute("folder", folder);

        List<TaskCategories> categories = categoryService.getCategories();
        model.addAttribute("categories", categories);

        List<Tasks> tasks = taskRepository.findAllByFolder(folder);
        model.addAttribute("tasks", tasks);
        return "details";
    }

    @PostMapping(value = "/assign-category")
    public String assignCategory(@RequestParam(name = "categorySent") String categorySent,
                              @RequestParam(name = "folderId") String folderId) {

        Folders folder = folderService.getFolder(Long.valueOf(folderId));
        if(folder != null) {
            List <TaskCategories> folderCats = folder.getCategories();
            if (folderCats == null) {
                folderCats = new ArrayList<>();
            }
            folderCats.add(categoryService.getCategory(Long.valueOf(categorySent)));
            folderRepository.save(folder);
        }

        return "redirect:/details-folder/" + folderId;
    }

    @PostMapping(value = "/addTask")
    public String assignCategory(@RequestParam(name = "title") String title,
                                 @RequestParam(name = "description") String description,
                                 @RequestParam(name = "folderId") Long folderId) {

        Tasks task = new Tasks();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(0);

        Folders folder = folderService.getFolder(folderId);
        task.setFolder(folder);

        taskRepository.save(task);
        return "redirect:/details-folder/" + folderId;
    }



}
