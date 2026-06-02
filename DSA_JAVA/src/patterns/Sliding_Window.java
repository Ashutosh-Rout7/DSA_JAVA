package patterns;

public class Sliding_Window {

    public static void main(String[] args) {
        //maximum sub array of size
        int arr[] = {2, 8, 5, 3, 10};
        int size = 3;
        int windowsum = arr[0] + arr[1] + arr[2];
        System.out.println(windowsum);
        for (int i = 0; i < arr.length - size; i++) {
            windowsum = windowsum - arr[i] + arr[i + size];
            System.out.println(windowsum);
        }
    }
}
