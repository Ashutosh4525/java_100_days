package Project;

import java.util.HashSet;
import java.util.Set;

public class User {
    private String name;
    private int id;
    private boolean active;
    private Set<String>roles;


    public User(String name, int id, boolean active, Set<String> roles ){
        this.name=name;
        this.id=id;
        this.active=active;
        this.roles=roles;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public boolean isActive() {
        return active;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
