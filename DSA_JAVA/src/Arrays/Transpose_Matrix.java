package Arrays;

public class Transpose_Matrix {
    public static void main(String[] args) {
        
        int a[][] = { {2,4,-1},
                      {-10,5,11},
                      {18,-7,6}
                    };
        
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(a[j][i]+" ");
            }
            System.out.println();
        }
    }
}
