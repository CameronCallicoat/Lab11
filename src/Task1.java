import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Task1 {
    private static final ArrayList<String> list = new ArrayList<>(Arrays.asList(
            "Wilt Chamberlain",
            "Magic Johnson",
            "Michael Jordan",
            "Steph Curry",
            "LeBron James",
            "Kareem Abdul Jabar",
            "Kobe Bryant",
            "Shaquille O'Neal",
            "Larry Bird",
            "Tim Duncan",
            "Bill Russell",
            "Hakeem Olajuwon",
            "Dirk Nowitzki",
            "Kevin Durant",
            "Julius Erving"
    ));
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean finished = false;
        do {
            printList();
            String choice = InputHelper.getRegExString(in, "Choose an option [A - Add, D - Delete, P - Print, Q - Quit]", "[AaDdPpQq]");

            switch (choice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    finished = quitProgram();
                    break;
            }
        } while (!finished);
    }

    public static void addItem() {
        String item = InputHelper.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
    }

    public static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }
        printList();
        int itemNum = InputHelper.getRangedInt(in, "Enter item number to delete", 1, list.size());
        list.remove(itemNum - 1);
    }

    private static void printList() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + " - " + list.get(i));
        }
    }

    private static boolean quitProgram() {
        return InputHelper.getYNConfirm(in, "Are you sure you want to quit?");
    }
}