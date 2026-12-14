package model;

import exception.InvalidInputException;

public abstract class Person {
    private String name;
    private String bloodGroup;

    public Person(String name, String bloodGroup) throws InvalidInputException {
        setName(name);
        setBloodGroup(bloodGroup);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) throws InvalidInputException {
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            throw new InvalidInputException("Blood group is required.");
        }
        this.bloodGroup = bloodGroup.trim().toUpperCase();
    }

    public abstract String getSummary();
    public abstract boolean isReady();
}
