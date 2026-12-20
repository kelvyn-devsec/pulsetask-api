package kelvyn.dev.pulsetask_api.task.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tasks")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(length = 1000)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private UserEntity user;

    @Builder
    public TaskEntity(String title, String description, UserEntity user) {
        if (user == null) {
            throw new IllegalArgumentException("A tarefa precisa pertencer a um usuário");
        }
        changeTitle(title);
        changeDescription(description);
        this.user = user;
    }

    public void update(String title, String description) {
        if (title != null) {
            changeTitle(title);
        }
        if (description != null) {
            changeDescription(description);
        }
    }

    public void changeTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("O título da tarefa não pode ser vazio");
        }
        this.title = title.trim();
    }

    public void changeDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    public boolean isOwnedBy(Long userId) {
        return userId != null
            && this.user != null
            && userId.equals(this.user.getId());
    }

    public boolean isOwnedBy(UserEntity candidateUser) {
        return candidateUser != null && isOwnedBy(candidateUser.getId());
    }
}
