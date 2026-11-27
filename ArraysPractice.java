import java.util.Scanner;

public class ArraysPractice {
    //  method checking prime numbers in 2D array
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // methode for transpose of matrix
    public  static int[][] transpose(int[][] matrix){
        int[][] trans =new int[4][3];
        for(int i=0;i<4;i++){
            for(int j=0; j<3;j++){
                trans[i][j]= matrix[j][i];

            }
            
        }
        return trans;


    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[] marks = { 34, 54, 23, 45, 67, 89, 90 };
        int sum = 0;
        for (int element : marks) {
            sum = sum + element;
        }
        System.out.println("Avg of marks: " + sum / marks.length);
        // find max number in array
        int[] arr = { 3, 4, 5, 7, 5, 8 };
        int max = 0;
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                index = i;

            }
        }
        System.out.println("max number is " + max);
        System.out.println("found at index " + index);

        // reverse an array
        int[] numbers = { 3, 4, 5, 6, 2, 7 };
        int[] reversed = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }
        System.out.println("Reversed array is: ");
        for (int element : reversed) {
            System.out.print(element + " ");
        }

        // find prime numbers in a 2D array
        int[][] twoDimensionalArray = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };
        int primeCount = 0;
        System.out.println("\nPrime numbers in 2D array: ");
        for (int i = 0; i < twoDimensionalArray.length; i++) {
            for (int j = 0; j < twoDimensionalArray[i].length; j++) {
                if (isPrime(twoDimensionalArray[i][j])) {               //calling below method
                    System.out.print(twoDimensionalArray[i][j] + " ");
                    primeCount++;
                }
            }
        }
        System.out.println("\nTotal prime numbers in 2D array: " + primeCount);



        // transpose of matrix
        int[][] matrix={{3,5,6,3},{4,5,3,7},{5,8,3,9}};
        for(int i=0; i<3;i++){
            for(int j=0;j<4;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println("");
        }
        int[][] matrix2=new int[4][3];
        matrix2=transpose(matrix);   // calling method
        System.out.println("transpose of matrix are");
        for(int i=0; i<4;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix2[i][j]+" ");
            }
            System.out.println("");
        }



        // sum of diognal elelments of matrix
        // int[][] nums= new int[4][3];
        // for(int i=0;i<4;i++){
        //     for (int j=0;j<3;j++){
        //         nums[i][j]=sc.nextInt();
        //     }
        // }
        // System.out.println("sum of nums diagonal elelments are :");
        // int sum2=0;
        // for(int i=0; i<4; i++){
        //     for (int j=0; j<3; j++){
        //         if(i==j){
        //             sum2+=nums[i][j];
        //             break;

        //         }
        //     }

        // }
        // System.out.println("sum of diagonal elements are :"+ sum);


        
        System.out.println("enter elements :");
        int[][] number= new int[4][3];
        for(int i=0;i<4;i++){
            for (int j=0;j<3;j++){
                number[i][j]=sc.nextInt();
            }
        }
        // find row having maximum sum
        int maxRowSum=Integer.MIN_VALUE;
        int rowIndex=0;
        for(int i=0;i<4;i++){
            int rowSum=0;
            for (int j=0;j<3;j++){
                rowSum+=number[i][j];
            }
            if(rowSum>maxRowSum){
                maxRowSum=rowSum;
                rowIndex=i;
            }
        }
        System.out.println("row having maximum sum are at index " +rowIndex+ "sum is "+maxRowSum);

        // find column with max sum
        int maxColumnSum=Integer.MIN_VALUE;
        int colIndex=0;
        for(int i=0;i<4;i++){
            int colSum=0;
            for (int j=0;j<3;j++){
                colSum+=number[i][j];
            }
            if(colSum>maxColumnSum){
                maxColumnSum=colSum;
                colIndex=i;
            }
        }
        System.out.println("column having maximum sum are at index " +colIndex+ "   sum is "+maxColumnSum);
        


        System.out.println("enter elements :");
        int[][] number2= new int[4][3];
        for(int i=0;i<4;i++){
            for (int j=0;j<3;j++){
                number2[i][j]=sc.nextInt();
            }
        }
        // find row having maximum prime numbers
        int maxPrimeCount = Integer.MIN_VALUE;
        int indexx = 0;
        for (int i = 0; i < 4; i++) {
            int primeCountt = 0;
            for (int j = 0; j < 3; j++) {
                if (isPrime(number2[i][j])) {
                    primeCountt++;
                }
            }

            if (primeCountt > maxPrimeCount) {
                maxPrimeCount = primeCountt;
                indexx = i;
            }
        }
        System.out.println("row having max prime are: " + maxPrimeCount + " at index " + indexx);

        int maxColPrimeCount=Integer.MIN_VALUE;
        int primeIndex=0;
        for(int j=0; j<3; j++){
            int primecountt=0;
            for(int i=0;i<4;i++){
                if(isPrime(number2[i][j])){
                    primeCount++;
                }
            }
            if(primeCount>maxColPrimeCount){
                maxColPrimeCount=primeCount;
                primeIndex=j;
            }
        }
        System.out.println("column having max prime are: " + maxColPrimeCount + " at index " + primeCount);

    }
}