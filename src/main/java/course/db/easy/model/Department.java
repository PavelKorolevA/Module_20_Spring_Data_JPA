package course.db.easy.model;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(name = "department_employee",
            joinColumns = @JoinColumn(name = "department_id"),
            inverseJoinColumns = @JoinColumn(name = "employee_id"))
    private Set<Employee> employees = new LinkedHashSet<>();

    public Long getId() {
        return id;
    }

    public Set<Employee> getEmployees() {
        return Set.copyOf(employees);
    }

    public void addEmployee(Employee employee) {
        if (employees.add(employee)) {
            employee.join(this);
        }
    }
}
