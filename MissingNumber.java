public class MissingNumber {
    public static void main(String[] args) {
        MissingNumber demo = new MissingNumber();
        System.out.println(demo.missingNumber(new int[]{3, 1, 2}));
        System.out.println(demo.missingNumber(new int[]{0, 1}));
    }

    public int missingNumber(int[] arr) {
        int i = 0;
        int n = arr.length;
        while(i < n){
            int correctIndex = arr[i];
            if(arr[i] < n && arr[i] != arr[correctIndex])
            {
                swap(arr, i, correctIndex);
            }
            else{
                i++;
            }
        }
        for(int ind = 0; ind < arr.length;ind++)
        {
            if(arr[ind] != ind){
                return ind;
            }
        }
        return arr.length;
    }

    public void swap(int[] arr,int a, int b)
    {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;

    }
}
