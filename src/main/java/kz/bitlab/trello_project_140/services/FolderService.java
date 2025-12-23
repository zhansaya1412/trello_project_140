package kz.bitlab.trello_project_140.services;

import kz.bitlab.trello_project_140.entities.Folders;

import java.util.List;

public interface FolderService {
    List<Folders> getFolders();

    void addFolder(Folders folders);

    boolean deleteFolder(Long id);

    Folders getFolder(Long id);
}
