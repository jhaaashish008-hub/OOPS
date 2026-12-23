package Qn_22;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {

	public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter filename: ");
            String filename = input.nextLine();

            File file = new File(filename);

            Scanner reader = new Scanner(file);

            System.out.println("\nFile Content:");

            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }

            reader.close();

        } catch (FileNotFoundException e) {

            System.out.println("Error: File not found!");
            System.out.println(e.getMessage());

        } finally {
            input.close();
            System.out.println("Program execution completed.");
        }
    }

}
