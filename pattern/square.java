import java.util.*;
public class square {
    public static void main(String[] args){
        System.out.println("enter number of rows");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i= 1; i<=n; i++){
        for( int j = 1; j<= i; j++ ){
            System.out.print(" ");
        }
            for(int z = 1; z <= n; z++ ){
                System.out.print("* ");
            }
            
            System.out.println();
        }
    }
}
