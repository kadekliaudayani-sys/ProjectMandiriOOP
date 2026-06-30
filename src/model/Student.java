package model;

public class Student extends Person {

    private String nim;
    private String studiProgram;

    public Student() {
    }

    public Student(String nim, String cardID, String name, String studiProgram) {
        super(cardID, name);
        this.nim = nim;
        this.studiProgram = studiProgram;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getStudiProgram() {
        return studiProgram;
    }

    public void setStudiProgram(String studiProgram) {
        this.studiProgram = studiProgram;
    }

    @Override
    public String toString() {
        return name;
    }
}