package hospital.model;

import java.io.Serializable;

/**
 * Abstract class Person - base for all human entities in the hospital.
 * Demonstrates: Abstract Class, Encapsulation, Constructors, toString, this & super keyword,
 * Access control (protected fields for subclasses, private for internal),
 * and implements Serializable for Unit 4 Object Serialization.
 * Syllabus Topics: Unit 1 (OOPs concepts), Unit 2 (Abstract classes, this, super, Access control), Unit 4 (Serialization)
 */
public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    // Encapsulated fields (protected access modifier demonstrates access control for subclasses)
    protected String id;
    protected String name;
    protected int age;
    protected String gender;
    protected String contactNumber;
    protected String email;
    protected String address;

    // Default constructor
    public Person() {
        this.id = "";
        this.name = "Unknown";
        this.age = 0;
        this.gender = "Not Specified";
        this.contactNumber = "";
        this.email = "";
        this.address = "";
    }

    // Parameterized constructor
    public Person(String id, String name, int age, String gender, String contactNumber, String email, String address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.email = email;
        this.address = address;
    }

    // Copy constructor
    public Person(Person other) {
        this.id = other.id;
        this.name = other.name;
        this.age = other.age;
        this.gender = other.gender;
        this.contactNumber = other.contactNumber;
        this.email = other.email;
        this.address = other.address;
    }

    // Abstract method - must be implemented by subclasses
    public abstract String getRole();
    public abstract String toFileString();

    // Getters and Setters (Encapsulation)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name.trim();
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0 || age > 150) throw new IllegalArgumentException("Invalid age: " + age);
        this.age = age;
    }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    // toString override - Polymorphism
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age +
               " | Gender: " + gender + " | Contact: " + contactNumber +
               " | Email: " + email + " | Role: " + getRole();
    }

    // equals override
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return this.id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
