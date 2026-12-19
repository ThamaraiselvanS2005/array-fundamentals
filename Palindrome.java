import java.io.*;
import java.util.*;

public class Palindrome {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];

        for(int i = 0;i<n;i++)
        {
            arr[i] = scan.nextInt();
        }

        int start = 0;
        int end = arr.length-1;
        boolean is = true;

        while(start < end)
        {
            if(arr[start] == arr[end])
            {
                start++;
                end--;
            }
            else
            {
                is = false;
                break;
            }

        }

        if(is)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
