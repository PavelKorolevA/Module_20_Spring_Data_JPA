package course.db.middle.model;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String phoneNumber;

    @ManyToMany
    @JoinTable(name = "person_social_network",
            joinColumns = @JoinColumn(name = "person_id"),
            inverseJoinColumns = @JoinColumn(name = "social_network_id"))
    private Set<SocialNetwork> networks = new LinkedHashSet<>();

    protected Person() {
    }

    public Person(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Set<SocialNetwork> getNetworks() {
        return Set.copyOf(networks);
    }

    public void join(SocialNetwork network) {
        if (networks.add(network)) {
            network.addPerson(this);
        }
    }

    public void leave(SocialNetwork network) {
        if (networks.remove(network)) {
            network.removePerson(this);
        }
    }
}
