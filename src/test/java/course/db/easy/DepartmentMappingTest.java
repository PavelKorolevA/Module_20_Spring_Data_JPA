package course.db.easy;

import course.db.easy.model.Department;
import course.db.easy.model.Employee;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE,
        properties = "spring.datasource.url=jdbc:h2:mem:department-test")
@Transactional
class DepartmentMappingTest {
    @Autowired
    private EntityManager entityManager;

    @Test
    void persistsBothDirectionsAndAllowsMoreThanOneDepartment() {
        var research = new Department();
        var operations = new Department();
        var employee = new Employee("Анна");
        var second = new Employee("Тимур");
        entityManager.persist(research);
        entityManager.persist(operations);
        entityManager.persist(employee);
        entityManager.persist(second);

        research.addEmployee(employee);
        research.addEmployee(second);
        operations.addEmployee(employee);
        entityManager.flush();
        entityManager.clear();

        assertEquals(2, entityManager.find(Department.class, research.getId()).getEmployees().size());
        assertEquals(2, entityManager.find(Employee.class, employee.getId()).getDepartments().size());
        assertEquals(1, entityManager.find(Employee.class, second.getId()).getDepartments().size());
    }
}
