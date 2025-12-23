package kz.bitlab.trello_project_140.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "t_folders")
@Entity
public class Folders extends BaseEntity{
    private String name;

    @ManyToMany
    private List<TaskCategories> categories;
}
