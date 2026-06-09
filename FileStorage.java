package blooddonorfinderapp;

import java.io.*;
import javafx.collections.ObservableList;

public class FileStorage {

private static final String FILE_NAME =
        "donors.txt";

public static void saveDonors(
        ObservableList<Donor> donors) {

    try (BufferedWriter writer =
                 new BufferedWriter(
                         new FileWriter(FILE_NAME))) {

        for (Donor donor : donors) {

            writer.write(
                    donor.getName() + "," +
                    donor.getBloodGroup() + "," +
                    donor.getPhone() + "," +
                    donor.getCity()
            );

            writer.newLine();
        }

    } catch (IOException e) {

        e.printStackTrace();
    }
}

public static void loadDonors(
        DonorManager manager) {

    File file = new File(FILE_NAME);

    if (!file.exists()) {
        return;
    }

    try (BufferedReader reader =
                 new BufferedReader(
                         new FileReader(file))) {

        String line;

        while ((line = reader.readLine())
                != null) {

            String[] data =
                    line.split(",");

            if (data.length == 4) {

                manager.addDonor(
                        new Donor(
                                data[0],
                                data[1],
                                data[2],
                                data[3]
                        )
                );
            }
        }

    } catch (IOException e) {

        e.printStackTrace();
    }
}


}
