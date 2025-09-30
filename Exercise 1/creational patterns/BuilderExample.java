class User {
    private final String email, firstName, lastName;
    private final int age;

    private User(Builder b) {
        this.email = b.email;
        this.firstName = b.firstName;
        this.lastName = b.lastName;
        this.age = b.age;
    }

    public static class Builder {
        private final String email;
        private String firstName = "";
        private String lastName = "";
        private int age = 0;

        public Builder(String email) { this.email = email; }
        public Builder firstName(String fn) { this.firstName = fn; return this; }
        public Builder lastName(String ln) { this.lastName = ln; return this; }
        public Builder age(int a) { this.age = a; return this; }
        public User build() { return new User(this); }
    }

    public String toString() {
        return "User{email=" + email + ", first=" + firstName + ", last=" + lastName + ", age=" + age + "}";
    }
}

public class BuilderExample {
    public static void main(String[] args) {
        User u = new User.Builder("john.doe@example.com")
                .firstName("John")
                .lastName("Doe")
                .age(30)
                .build();

        System.out.println(u);
    }
}
