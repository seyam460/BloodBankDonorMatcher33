package service;

import exception.InvalidInputException;
import model.Donor;
import model.Person;

import java.util.ArrayList;
import java.util.List;

public class BloodBankService {
    private final List<Person> people = new ArrayList<>();

    public Donor addDonor(String name, String bloodGroup, int days) throws InvalidInputException {
        Donor donor = new Donor(name, bloodGroup, days);
        people.add(donor);
        return donor;
    }

    public List<Donor> findCompatibleDonors(String patientGroup) {
        List<Donor> matches = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof Donor d && d.isReady() && canDonate(d.getBloodGroup(), patientGroup)) {
                matches.add(d);
            }
        }
        return matches;
    }

    private boolean canDonate(String donorGroup, String patientGroup) {
        return switch (patientGroup) {
            case "O-" -> donorGroup.equals("O-");
            case "O+" -> donorGroup.equals("O-") || donorGroup.equals("O+");
            case "A-" -> donorGroup.equals("O-") || donorGroup.equals("A-");
            case "A+" -> List.of("O-", "O+", "A-", "A+").contains(donorGroup);
            case "B-" -> donorGroup.equals("O-") || donorGroup.equals("B-");
            case "B+" -> List.of("O-", "O+", "B-", "B+").contains(donorGroup);
            case "AB-" -> List.of("O-", "A-", "B-", "AB-").contains(donorGroup);
            case "AB+" -> true;
            default -> false;
        };
    }
}
