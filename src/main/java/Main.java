import Models.CTModel;

import java.io.File;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(new File("assets/CarbonAPI.txt"))) {
            new CTController(new CTModel(scanner.nextLine().strip()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
