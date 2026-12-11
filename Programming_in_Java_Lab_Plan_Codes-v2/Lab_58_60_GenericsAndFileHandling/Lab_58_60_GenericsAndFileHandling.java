import java.io.*;

public class Lab_58_60_GenericsAndFileHandling {
    public static void main(String[] args) {
        Repository<StudentFileRecord> repo = new Repository<>();
        repo.add(new StudentFileRecord(1, "Aarav", 89.0));
        repo.add(new StudentFileRecord(2, "Diya", 95.5));
        repo.add(new StudentFileRecord(3, "Rohan", 78.0));

        String filename = "students_records.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (StudentFileRecord s : repo.getAll()) {
                writer.write(s.toString());
                writer.newLine();
            }
            System.out.println("Saved records to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Repository<StudentFileRecord> loadedRepo = new Repository<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                loadedRepo.add(new StudentFileRecord(
                        Integer.parseInt(parts[0]),
                        parts[1],
                        Double.parseDouble(parts[2])
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Loaded from file:");
        loadedRepo.getAll().forEach(System.out::println);
    }
}
