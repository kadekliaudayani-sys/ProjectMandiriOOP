package model;

public class Lecturer extends Person {

    private String nidn;

    public Lecturer() {
    }

    public Lecturer(String nidn, String cardID, String name) {
        super(cardID, name);
        this.nidn = nidn;
    }

    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    @Override
    public String toString() {
        return name;
    }
}