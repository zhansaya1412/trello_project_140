package kz.bitlab.trello_project_140.repositories;

import jakarta.transaction.Transactional;
import kz.bitlab.trello_project_140.entities.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface CommentsRepository extends JpaRepository<Comments, Long> {
}
