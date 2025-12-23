package kz.bitlab.trello_project_140.services.impls;

import kz.bitlab.trello_project_140.entities.Folders;
import kz.bitlab.trello_project_140.entities.TaskCategories;
import kz.bitlab.trello_project_140.repositories.FolderRepository;
import kz.bitlab.trello_project_140.services.FolderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FolderServiceImpl implements FolderService {

    private final FolderRepository folderRepository;

    @Override
    public List<Folders> getFolders() {
        return folderRepository.findAll();
    }

    @Override
    public void addFolder(Folders folders) {
        folderRepository.save(folders);
    }

    @Override
    public boolean deleteFolder(Long id) {
        Folders folder = folderRepository.findById(id).orElse(null);
        if (folder != null) {
            folderRepository.delete(folder);
            return true;
        }
        return false;
    }

    @Override
    public Folders getFolder(Long id) {
        return folderRepository.findById(id).orElse(null);


    }


}
