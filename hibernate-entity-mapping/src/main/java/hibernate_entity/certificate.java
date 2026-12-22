package hibernate_entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Generated;

@Entity
@Table(name="s_certificate")
public class certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long c_id;
    @Column(name="c_name")
    private String name;
    @Column(name="c_about")
    private String about;
    private String link;
    @ManyToOne
    @JoinColumn(name="id")
    private Student student;
}
