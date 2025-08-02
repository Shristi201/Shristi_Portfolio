package ContactFormCoreJava;

public class Contact {
    private String name;
    private String email;
    private String project;

    public Contact(String name, String email, String project) {
        this.name = name;
        this.email = email;
        this.project = project;
    }

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getProject() { return project; }
}
