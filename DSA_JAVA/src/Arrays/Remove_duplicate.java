
package Arrays;

public class Remove_duplicate { 
    public static void main(String[] args) {
        
        int arr[] = {2, 3, 6, 2, 2, 3};
        
        for (int i = 0; i < arr.length; i++) {
        boolean duplicate = false;
        // Check whether current element appeared before
        for (int j = 0; j < i; j++) {
            if (arr[i] == arr[j]) {
                duplicate = true;
                break;
            }
        }

        if (!duplicate) {
            System.out.print(arr[i] + " ");
        }
    }
        }
    }
