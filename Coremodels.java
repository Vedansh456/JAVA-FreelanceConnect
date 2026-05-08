package OOPsproject;
import java.io.Serializable;

// UNIT II: Interface
interface StatusTracker {
    void updateStatus(String s);
}

// UNIT II: Abstract Base Class
abstract class Person implements Serializable {
    String name, password;
    public Person(String n, String p) {
        this.name = n;
        this.password = p;
    }
}

// UNIT II: Inheritance
class User extends Person {
    String role;
    public User(String n, String p, String r) {
        super(n, p);
        this.role = r;
    }
}

// UNIT IV/V: Data Object
class Gig implements Serializable, StatusTracker {
    String title, budget, status;
    public Gig(String t, String b) {
        this.title = t;
        this.budget = b;
        this.status = "Open";
    }
    @Override
    public void updateStatus(String s) { this.status = s; }
}