package College.st3;
import java.util.Scanner;

public class StringCompression {
    static int compress(char[] arr) {
        int count = 1;
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < arr.length; i++) {
            if (i + 1 < arr.length && arr[i] == arr[i + 1]) {
                count++;
            } else {
                sb.append(arr[i]);  // Append the current character
                if (count > 1) {
                    sb.append(count);  // Append the count as a string
                }
                count = 1;  // Reset count for the next set of characters
            }
        }
        
        System.out.println("Compressed String: " + sb.toString());
        return sb.length();  // Return the length of the compressed string
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = sc.nextLine();
        
        // Convert input string to char array
        char[] arr = input.toCharArray();
        
        int compressedLength = compress(arr);
        System.out.println("Length of compressed string: " + compressedLength);
    }
}
