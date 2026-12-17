package course.db.middle.model;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class SocialNetwork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @OneToMany(mappedBy = "socialNetwork")
    private Set<Account> accounts = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "networks")
    private Set<Person> people = new LinkedHashSet<>();

    protected SocialNetwork() {
    }

    public SocialNetwork(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<Account> getAccounts() {
        return Set.copyOf(accounts);
    }

    public Set<Person> getPeople() {
        return Set.copyOf(people);
    }

    void addPerson(Person person) {
        people.add(person);
    }

    void removePerson(Person person) {
        people.remove(person);
    }
}
