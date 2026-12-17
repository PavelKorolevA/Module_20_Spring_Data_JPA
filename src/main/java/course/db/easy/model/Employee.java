package course.db.easy.model;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @ManyToMany(mappedBy = "employees")
    private Set<Department> departments = new LinkedHashSet<>();

    protected Employee() {
    }

    public Employee(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public Set<Department> getDepartments() {
        return Set.copyOf(departments);
    }

    void join(Department department) {
        departments.add(department);
    }
}
