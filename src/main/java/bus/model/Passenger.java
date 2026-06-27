package bus.model;

public class Passenger {
    private String name;
    private String phone;
    private String email;
    private int age;
    private String gender;

    public Passenger(String name, String phone, String email, int age, String gender) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.age = age;
        this.gender = gender;
    }

    public String getName()   { return name; }
    public String getPhone()  { return phone; }
    public String getEmail()  { return email; }
    public int    getAge()    { return age; }
    public String getGender() { return gender; }

    @Override
    public String toString() {
        return "Passenger{name='" + name + "', phone='" + phone +
               "', email='" + email + "', age=" + age + ", gender='" + gender + "'}";
    }
}
