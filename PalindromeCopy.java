import java.util.*;

public class PalindromeCopy {

    public static void main(String args[]){

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        int rev[] = new int[n];

        for(int i = 0;i<n;i++)
        {
            arr[i] = scan.nextInt();
        }

        for(int j = 0;j<n;j++)
        {
            rev[j] = arr[n-j-1];
        }
        if(Arrays.equals(arr, rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
