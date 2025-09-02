import java.util.*;

public class numberRightHalf {
    public static void main(String[] args){
        int count = 0;
        System.out.println("Enter the number of rows: ");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++){
            for (int j = 1 ; j <= i; j++){
                count ++;
                System.out.print(" "+count);
            }
            System.out.println();
        }
    }
}
