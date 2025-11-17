package fr._42.producer.dto;

public class StudentData {
    private String name;
    private String studentId;
    private Integer course;
    private String phone;
    private String email;
    private String address;
    private String city;
    private String zipCode;
    private String dateOfBirth;

    public StudentData() {
    }

    public StudentData(String name, String studentId, Integer course, String phone, String email,
                       String address, String city, String zipCode, String dateOfBirth) {
        this.name = name;
        this.studentId = studentId;
        this.course = course;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.city = city;
        this.zipCode = zipCode;
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public Integer getCourse() {
        return course;
    }

    public void setCourse(Integer course) {
        this.course = course;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public String toString() {
        return "StudentData{" +
                "name='" + name + '\'' +
                ", studentId='" + studentId + '\'' +
                ", course=" + course +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", zipCode='" + zipCode + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                '}';
    }
}

