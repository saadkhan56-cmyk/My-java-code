import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count=0;
        int[] marks = new int[5];
        marks[0] = 34;
        marks[1] = 23;
        marks[2] = 90;
        marks[3] = 98;
        marks[4] = 70;
        for (int i = 0; i < marks.length; i++) {

            System.out.println(marks[i]);           // all marks will be printed
            if(marks[i]>50){
                count+=1;
            }
        }
        System.out.println("marks greater than 50 are :"+count);


//        int[] marks2 = new int[5];
//        int max = marks2[0];
//        for (int i = 0; i < marks2.length; i++) {
//            System.out.println("enter marks " + (i + 1));
//            marks2[i] = sc.nextInt();
//            if (marks2[i] > max) {
//                max = marks2[i];
//            }
//
//
//        }
//        System.out.println("The maximum number is " + max);
        // print array in reverse
        int[] a = {10, 20, 30, 40, 50};
        for (int i=a.length-1;i>=0;i--){
            System.out.println(a[i]);

        }
        //print even numbers
        int countt=0;
        int[] numbers={3, 8, 5, 12, 7, 20};
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]%2==0){
                countt+=1;

            }
        }
        System.out.println("even numbers are :"+countt);


        // search for a number
        int[] data={4, 9, 15, 22, 30};
        System.out.println("enter a number to check");
        int number=sc.nextInt();
        boolean found=false;
        for(int i=0;i<data.length;i++){
            if(data[i]==number) {
                found =true;
            }


            }
        if (found) {
            System.out.println("number is found");
        }
        else{
            System.out.println("number not found");
        }


    }
}
