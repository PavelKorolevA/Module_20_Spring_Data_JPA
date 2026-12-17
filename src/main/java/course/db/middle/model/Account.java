package course.db.middle.model;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String firstName;

    @Column(nullable = false, length = 120)
    private String lastName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "social_network_id")
    private SocialNetwork socialNetwork;

    protected Account() {
    }

    public Account(String firstName, String lastName, SocialNetwork socialNetwork) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialNetwork = socialNetwork;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public SocialNetwork getSocialNetwork() {
        return socialNetwork;
    }
}
