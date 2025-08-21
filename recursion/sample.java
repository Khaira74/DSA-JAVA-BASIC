package recursion;
import java.util.ArrayList;
import java.util.List;

public class sample {

    // Recursive function to generate subsequences
    public static void generateSubsequences(int[] arr, int index, List<Integer> current) {
        // Base case: if we've considered all elements, print the current subsequence
        if (index == arr.length) {
            System.out.println(current);
            return;
        }

        // Exclude the current element and move to the next
        generateSubsequences(arr, index + 1, current);

        // Include the current element and move to the next
        current.add(arr[index]);
        generateSubsequences(arr, index + 1, current);

        // Backtrack to remove the last element (un-choose it)
        current.remove(current.size() - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3}; // Example input array
        List<Integer> current = new ArrayList<>();
        generateSubsequences(arr, 0, current);
    }
}
