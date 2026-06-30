package model;

public class Person {

    protected String cardID;
    protected String name;

    public Person() {
    }

    public Person(String cardID, String name) {
        this.cardID = cardID;
        this.name = name;
    }

    public String getCardID() {
        return cardID;
    }

    public void setCardID(String cardID) {
        this.cardID = cardID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}