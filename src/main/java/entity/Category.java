package entity;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.*;
@Getter
@Setter
@Entity
@Table(name = "categorys") 
public class Category implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "categoryname", nullable = false, columnDefinition = "NVARCHAR(255)")
    private String categoryname;

    @Column(name = "icon", columnDefinition = "NVARCHAR(255)")
    private String icon;
    
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "user_id", nullable = false) 
    private User user;


    public Category() {}

    
}
