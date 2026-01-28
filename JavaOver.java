public class JavaOver {

    //func to calc sum of 2 nums
    public static int sum(int a, int b) {
        return a + b;
    }

    //func to calc sum of 3 nums
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
         

    public static boolean isPrime(int n){
        boolean isPrime = true;
        for(int i=2; i<=n-1; i++){
            if(n % i == 0) { // completely dividing
             isPrime = false;
            }

        }   

        return isPrime;
    }

    public static void binToDec(int binNum) {
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while(binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int)Math.pow(2, pow));

            pow++;
            binNum = binNum/10;
        }

        System.out.println("decimal of " + myNum +" = " + decNum);
    }    
    public static void main(String args[]){
        binToDec(1010);
    }
}        