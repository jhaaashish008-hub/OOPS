
package Qn_13;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResources {

    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(new FileReader("sample.txt"))) {

            String line;

            System.out.println("Reading data from file:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        }
        catch (IOException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
