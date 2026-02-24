import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lists = new ArrayList<>();

        System.out.println("what file do you want to access?");
        String input = sc.nextLine();
        try(Scanner scanner = new Scanner(Paths.get(input))) {
            while (scanner.hasNextLine()) {
                String row = scanner.nextLine();
                lists.add(row);
            }
        } catch (Exception e) {
            System.out.println("Sorry your file does not exist");
        }
        while (true) {
            System.out.println("what name do you want to access?");
            String name = sc.nextLine();

            if (name.isEmpty()) {
                break;
            }
            if(lists.contains(name)) {
                System.out.println("The name is on the list.");
            } else {
                System.out.println("The name is not on the list.");
            }
        }
    }
}