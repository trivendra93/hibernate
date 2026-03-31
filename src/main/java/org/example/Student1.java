package org.example;
import javax.persistence.*;

@Entity
@Table(name = "student1")
public class Student1 {
    @Id
    @Column(name = "Student_id")
    private int id;
    @Column(name = "Student_name",length = 10,nullable = false)
    private String name;
    @Column(name = "Student_qualification",length = 10)
    private String Qualification;
    @Embedded
    private Address address;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getQualification() {
        return Qualification;
    }

    public void setQualification(String qualification) {
        Qualification = qualification;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student1{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Qualification='" + Qualification + '\'' +
                ", address=" + address +
                '}';
    }
}
