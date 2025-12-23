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
@Table(name = "t_comments")
@Entity
public class Comments extends BaseEntity{
    private String comment;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Tasks task;
}
