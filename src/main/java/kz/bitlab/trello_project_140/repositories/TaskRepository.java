package kz.bitlab.trello_project_140.repositories;

import jakarta.transaction.Transactional;
import kz.bitlab.trello_project_140.entities.Folders;
import kz.bitlab.trello_project_140.entities.TaskCategories;
import kz.bitlab.trello_project_140.entities.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public interface TaskRepository extends JpaRepository<Tasks, Long> {
    List<Tasks> findAllByFolder(Folders folder);
}
