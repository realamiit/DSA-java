package src.Practice;

public class reverseArrWithoutCreatingNewArr {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5,};
        for(int i=arr.length-1; i>=1; i--){
            System.out.println(arr[i]);
        }
        System.out.println(arr.length);
    }

}


// time: O(n)  the reason behind is for loop it go time to time 
// space: O(1)no  use extra space its constant 