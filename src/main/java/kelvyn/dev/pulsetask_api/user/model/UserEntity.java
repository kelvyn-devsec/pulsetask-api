package kelvyn.dev.pulsetask_api.user.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Builder
    public UserEntity(String name, String email, String password) {
        changeName(name);
        changeEmail(email);
        changePassword(password);
    }

    public void update(String name, String email, String password) {
        if(name != null){
            changeName(name);
        }
        if(email != null){
            changeEmail(email);
        }
        if(password != null){
            changePassword(password);
        }
    }

    public void changeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("O nome do usuário não pode ser vazio");
        }
        this.name = name.trim();
    }

    public void changeEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail do usuário não pode ser vazio");
        }
        this.email = email.trim().toLowerCase();
    }

    public void changePassword(String encodedPassword) {
        if (encodedPassword == null || encodedPassword.isBlank()) {
            throw new IllegalArgumentException("A senha do usuário não pode ser vazia");
        }
        this.password = encodedPassword;
    }
}
