import java.util.*;

public class LabPart2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Q6-Q7: Array Sum & Elements
        int[] arr = new int[5];
        System.out.print("Enter 5 integers: ");
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        for (int num : arr) System.out.print(num + " "); // Q6
        System.out.println("Sum: " + sum); // Q7

        // Q8: String Array
        String[] names = new String[4];
        for (int i = 0; i < 4; i++) names[i] = sc.next();
        for (String name : names) System.out.println(name);

        // Q9: Largest Element
        Arrays.sort(arr);
        System.out.println("Largest: " + arr[arr.length - 1]);

        // Q10: Average
        System.out.println("Average: " + (sum / 5.0));

        // Q11: Positive/Negative Count
        int pos = 0, neg = 0;
        for (int num : arr) {
            if (num > 0) pos++; 
            else if (num < 0) neg++;
        }

        // Q12: Sort Array
        Arrays.sort(arr);

        // Q13-Q14: Search & Index
        Integer[] wrapperArr = {10, 20, 30, 40, 50};
        System.out.println(Arrays.asList(wrapperArr).contains(30) ? "Found" : "Not Found"); // Q13
        int index = Arrays.binarySearch(new int[]{5, 10, 15, 20, 25}, 15); // Q14
    }
}