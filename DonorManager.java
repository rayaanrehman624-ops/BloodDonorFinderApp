package blooddonorfinderapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DonorManager {

private ObservableList<Donor> donors =
        FXCollections.observableArrayList();

public void addDonor(Donor donor) {
    donors.add(donor);
}

public ObservableList<Donor> getDonors() {
    return donors;
}

public ObservableList<Donor> searchDonors(
        String bloodGroup,
        String city) {

    ObservableList<Donor> result =
            FXCollections.observableArrayList();

    for (Donor donor : donors) {

        if (donor.getBloodGroup()
                .equalsIgnoreCase(bloodGroup)
                &&
                donor.getCity()
                .equalsIgnoreCase(city)) {

            result.add(donor);
        }
    }

    return result;
}
}
