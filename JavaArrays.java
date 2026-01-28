import java.util.*;

public class JavaArrays {
    public static void main(String args[]) {
        //int marks[] = new int [100];
        //String marks[] = new String[3];

        Scanner sc = new Scanner(System.in);

        String marks[] = new String[3];

        System.out.print("phy:");
        marks[0] = sc.nextLine(); //phy

        System.out.print("chem:");
        marks[1] = sc.nextLine(); //chem

        System.out.print("math:");
        marks[2] = sc.nextLine(); //math
        
        System.out.println("phy : " + marks[0]);
        System.out.println("chem : " + marks[1]);
        System.out.println("math : " + marks[2]);
    }
}