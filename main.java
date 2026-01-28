import java.util.ArrayList;

public class Main {
    public static ArrayList<Integer> getInRange(ArrayList<Integer> list, int min, int max) {
        ArrayList<Integer> result = new ArrayList<>();

        // Iterate through the list and add elements that fall within the range [min, max]
        for (int num : list) {
            if (num >= min && num <= max) {
                result.add(num);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> myList = new ArrayList<>();

        // Example 1
        myList.add(1); myList.add(2); myList.add(3); myList.add(4); myList.add(5);
        System.out.println(getInRange(myList, 2, 4)); // Output: [2, 3, 4]

        // Example 2
        myList.clear();
        myList.add(3); myList.add(7); myList.add(6); myList.add(2); myList.add(9);
        myList.add(0); myList.add(4); myList.add(8);
        System.out.println(getInRange(myList, 3, 10)); // Output: [3, 7, 6, 9, 4, 8]

        // Example 3
        myList.clear();
        myList.add(1); myList.add(1); myList.add(1);
        System.out.println(getInRange(myList, 1, 1)); // Output: [1, 1, 1]
    }
}
