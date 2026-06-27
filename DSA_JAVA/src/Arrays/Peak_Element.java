package Arrays;

public class Peak_Element {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 10, 5, 4};

        int peak = -1;
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int mid = (left + right) / 2;

            if (arr[mid] > arr[mid + 1]) {
                peak = arr[mid];
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        System.out.println("Peak is " + arr[left]);
    }
}