package kz.bitlab.trello_project_140.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
@Entity
public class Tasks extends BaseEntity{
    private String title;
    private String description;
    private int status; // 0 - todo, 1 - intest, 2 - done, 3 - failed

    @ManyToOne
    @JoinColumn(name = "folder_id")
    private Folders folder;
}
