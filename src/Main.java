import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        boolean quit = false;

        String action = "";

        ArrayList<String> myArrList = new ArrayList<>();

        Scanner scan = new Scanner(System.in);

        System.out.println("Welcome to Listmaker!");
        System.out.println();

        viewList(myArrList);

        do {

            action = SafeInput.getRegExString(scan, "Which action would you like to take", "[AaDdIiPpQq]");

            if (action.equalsIgnoreCase("A")) {

                addToList(scan, myArrList);

            }
            else if (action.equalsIgnoreCase("D")) {

                deleteFromList(scan, myArrList);

            }
            else if (action.equalsIgnoreCase("I")) {

                if (myArrList.size() > 0) {

                    replaceInList(scan, myArrList);

                }
                else {

                    System.out.println("There must be an item inside the list in order to replace it...");

                }

            }
            else if (action.equalsIgnoreCase("P")) {

                viewList(myArrList);

            }
            else {

                quit = quit(scan, myArrList);

            }

        }while (quit == false);


    }

    private static void addToList (Scanner scan, ArrayList myArrList) {

        String addedString = SafeInput.getNonZeroLenString(scan, "Please enter what you would like to add");

        myArrList.add(addedString);

    }

    private static void deleteFromList(Scanner scan, ArrayList myArrList) {

        int listSize = myArrList.size();

        ArrayList<String> tempArrList = new ArrayList<>();

        for (int i = 0; i < listSize; i++){
            tempArrList.add(""+i);
        }

        System.out.println(myArrList);
        System.out.println(tempArrList);

        myArrList.remove(SafeInput.getRangedInt(scan, "Please enter the index for which entry you want to delete", 0, listSize));

    }

    private static void replaceInList (Scanner scan, ArrayList myArrList) {

        int listSize = myArrList.size();

        ArrayList<String> tempArrList = new ArrayList<>();

        for (int i = 0; i < listSize; i++){
            tempArrList.add(""+i);
        }

        System.out.println(myArrList);
        System.out.println(tempArrList);

        String addedString = SafeInput.getNonZeroLenString(scan, "Please enter what you would like to add");

        int addIndex = SafeInput.getRangedInt(scan, "Please enter the index that this input should replace", 0, listSize);

        myArrList.set(addIndex, addedString);

    }

    private static void viewList(ArrayList myArrList) {

        System.out.println(myArrList);
        System.out.println();

        System.out.println("A-Add | D-Delete | I-Insert | P-Print | Q-Quit");

    }

    private static boolean quit(Scanner scan, ArrayList myArrList) {

        return SafeInput.getYNConfirm(scan, "Are you sure? [Y/N]");

    }



}
