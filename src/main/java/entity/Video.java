package entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "videos")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment
    private Long id;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false) // khóa ngoại tới Category
    private Category category;

    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private String name;

    // Constructors
    public Video() {}

    public Video(Category category, String url, String name) {
        this.category = category;
        this.url = url;
        this.name = name;
    }

}
