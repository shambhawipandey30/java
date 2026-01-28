
public class Paris {
    public static void printPairs(int numbers[]) {
        for(int i = 0; i<numbers.length; i++) {
            int curr = numbers[i]; //2,4,6,8,10
            for(int j=i+1; j<numbers.length; j++) {
                System.out.print("(" + curr + "," + numbers[j] +") ");
            }
            System.out.println();      
        }
    }  

    public static void main(String args[]) {
        int numbers[] = {2, 4, 6, 8, 10};
        printPairs(numbers);
    }

    public static void insertionSort(int arr[]) {
        for(int i=1; i<arr.length; i++)
        int curr = arr[i];
        int prev = i-1;
        // finding out the correct pos to insert
        while(prev >=0 && arr[prev] > curr){
            arr[prev+1] =arr[prev];
            prev--;
        }  
        //insertion
        arr[prev+1] = curr;
    }
}    

       
    
