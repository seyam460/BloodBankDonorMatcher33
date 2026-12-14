package model;

import exception.InvalidInputException;

public class Donor extends Person {
    private int daysSinceLastDonation;

    public Donor(String name, String bloodGroup, int daysSinceLastDonation) throws InvalidInputException {
        super(name, bloodGroup);
        setDaysSinceLastDonation(daysSinceLastDonation);
    }

    public int getDaysSinceLastDonation() {
        return daysSinceLastDonation;
    }

    public void setDaysSinceLastDonation(int daysSinceLastDonation) throws InvalidInputException {
        if (daysSinceLastDonation < 0) {
            throw new InvalidInputException("Days cannot be negative.");
        }
        this.daysSinceLastDonation = daysSinceLastDonation;
    }

    @Override
    public boolean isReady() {
        return daysSinceLastDonation >= 90;
    }

    @Override
    public String getSummary() {
        String status = isReady() ? "Eligible" : "Wait (" + (90 - daysSinceLastDonation) + "d left)";
        return getName() + " [" + getBloodGroup() + "] - " + status;
    }
}
