import java.util.*;

public class Righthalf {
    public static void main(String[] args){
        int  i, j;
        System.out.println("enter your number of row");
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();

        for(i = 1; i <= n; i++){
            for(j = 1; j <= i; j++){
            System.out.print("* ");
        }
        System.out.println();
    }

}
}