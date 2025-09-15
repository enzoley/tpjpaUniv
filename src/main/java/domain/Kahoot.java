package domain;

import jakarta.persistence.*;

@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@NamedQueries({
        @NamedQuery(name = "Kahoot.findById", query = "SELECT k FROM Kahoot k WHERE k.id = :id")
})
@Entity
public abstract class Kahoot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User owner;

    public Kahoot() {
    }

    public Kahoot(User owner) {
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public String toString(){
        return "Kahoot ID: " + id + ", Owner: " + (owner != null ? owner.getId() : "No Owner");
    }
}
