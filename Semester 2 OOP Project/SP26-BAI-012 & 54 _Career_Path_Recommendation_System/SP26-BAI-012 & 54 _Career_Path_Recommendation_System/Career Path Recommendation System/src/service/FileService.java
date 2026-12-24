package service;

import interfaces.Saveable;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileService {
       private static final String DIRECTORY_PATH = "data";
    private static final String FILE_PATH = DIRECTORY_PATH + "/student_records.txt";

        private final ArrayList<String> rawRecords;

    public FileService() {
        this.rawRecords = new ArrayList<>();
        ensureFileExists();
        loadRecords();
    }

    
    private void ensureFileExists() {
        try {
            File directory = new File(DIRECTORY_PATH);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Could not create storage file: " + e.getMessage());
        }
    }

        public void saveRecord(Saveable item) throws IOException {
        ensureFileExists();
        String line = item.toFileString();
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(line);
            writer.newLine();
        }

                rawRecords.add(line);
    }
    public void loadRecords() {
        rawRecords.clear();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    rawRecords.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading saved records: " + e.getMessage());
        }
    }

        public ArrayList<String> getAllRecords() {
        return new ArrayList<>(rawRecords);
    }

        public ArrayList<String> searchByName(String searchName) {
        ArrayList<String> matches = new ArrayList<>();
        if (searchName == null || searchName.trim().isEmpty()) {
            return matches;
        }

        String query = searchName.trim().toLowerCase();
        for (String record : rawRecords) {
            String[] parts = record.split("\\|");
            if (parts.length > 0 && parts[0].toLowerCase().contains(query)) {
                matches.add(record);
            }
        }
        return matches;
    }

        public static String formatRecordForDisplay(String rawLine) {
        String[] parts = rawLine.split("\\|");
        if (parts.length < 7) {
            return rawLine;
        }

        return "Name: " + parts[0] + "  |  Age: " + parts[1] + "\n"
                + "Education: " + parts[2] + " in " + parts[3] + "\n"
                + "Interests: " + parts[4] + "\n"
                + "Skills: " + parts[5] + "\n"
                + "Recommendations: " + parts[6] + "\n"
                + "------------------------------------------------------------";
    }
}
