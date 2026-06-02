package strings;

public class Replace_Letter {
    public static void main(String[] args) {
        String arr[] ={"a","e","b","e"}; //aibi
        
        String newarr = "";
       for(int i=0;i<arr.length;i++){
           
           if(arr[i] == "e"){
               newarr = newarr+"i";
           }
           else{
               newarr = newarr+arr[i];
           }
       }
        System.out.println(newarr);
    }
}
