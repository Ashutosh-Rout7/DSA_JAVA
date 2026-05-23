package Arrays;

public class Search_2D {
    public static void main(String[] args) {
        int arr[][]={{2,4,6},
                     {3,6,9}};
        
         int no = 6;
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                if(arr[i][j] == no){
                    System.out.println("No found at "+i+" "+j);
                    break;
                }
            }
        }
    }
}
