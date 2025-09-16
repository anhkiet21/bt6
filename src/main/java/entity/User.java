package entity;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;
    
    @Enumerated(EnumType.STRING) 
    @Column(nullable = false)
    private UserRole role = UserRole.USER;

    @Column(name = "avatar_url", length = 255)
    private String avatarUrl;


    public User() {}

    public User(String username, String email, String password, UserRole role,String avtUrl) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.avatarUrl=avtUrl;
    }
}
