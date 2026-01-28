
public class JavaReverse {
    public static void main(String args[]){
        int n = 899;
        int rev = 0;

        while(n > 0) {
        int lastDigit = n % 10;
        rev = (rev*10) + lastDigit;
      //  System.out.print(lastDigit + " ");
        n = n / 10; //n/=10    
        }
        System.out.println(rev);
    }
}
