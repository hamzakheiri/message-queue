package fr._42.producer.dto;

public class StudentData {
    private String name;
    private String phone;
    private Integer course;
    private String address;

    public StudentData() {
    }

    public StudentData(String name, String phone, Integer course, String address) {
        this.name = name;
        this.phone = phone;
        this.course = course;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getCourse() {
        return course;
    }

    public void setCourse(Integer course) {
        this.course = course;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "StudentData{" +
                "name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", course=" + course +
                ", address='" + address + '\'' +
                '}';
    }
}

