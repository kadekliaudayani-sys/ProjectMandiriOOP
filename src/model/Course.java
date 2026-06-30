package model;

public class Course {

    private String code;
    private String courseName;
    private int sks;

    public Course() {}

    public Course(String code, String courseName, int sks) {
        this.code = code;
        this.courseName = courseName;
        this.sks = sks;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }
}