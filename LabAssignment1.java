import java.util.Scanner;
public class LabAssignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("enter your rate per hr");
//        double rate = sc.nextDouble();
//        System.out.println("enter hrs worked per week");
//        double hr = sc.nextDouble();
//        int weeks=6;
//        double grossIncome=rate*hr*weeks;
//        double tax= (double)grossIncome* 0.12;
//        double netIncome=grossIncome-tax;
//        double transport= netIncome * 0.15;
//        double books=netIncome * 0.05;
//        double remaining=netIncome-transport-books;
//        double savings=remaining * 0.30;
//        double parrentsContribution=savings * 0.40;
//        System.out.printf("Gross Income is : %.2f",grossIncome);  //roundoff
//        System.out.println("Tax is : "+tax);
//        System.out.println("Net Income is : "+netIncome);
//        System.out.printf("parents contribution is :%.2f  " ,parrentsContribution);


        //question 2;
//        System.out.println("enter an integer between 0 and 1000");
//        int integer=sc.nextInt();
//        int sum=0;
//        while (integer>0){
//            sum=sum+integer%10;
//            integer=integer/10;
//
//        }
//        System.out.println("Your integer is : "+integer+ "and its sum="+sum);


        //QUESTION 3
//        System.out.printf("%-10s%-10s%-10s%-10s%-10s%n","Degrees","radians","sin","cos","tan");
//        int degrees = 30;
//        double radians = Math.toRadians(degrees);
//        double sin = Math.sin(radians);
//        double cos = Math.cos(radians);
//        double tan = Math.tan(radians);
//        System.out.printf("%-10d%-10.4f%-10.4f%-10.4f%-10.4f%n",degrees,radians,sin,cos,tan);
//        degrees=60;
//        radians = Math.toRadians(degrees);
//        sin = Math.sin(radians);
//        cos = Math.cos(radians);
//        tan = Math.tan(radians);
//        System.out.printf("%-10d%-10.4f-10.4f%-10.4f%-10.4f%n",degrees ,radians,sin,cos,tan);
//

        // pyramid
        int rows=5;
        for(int i=1;i<=rows;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }

        // right traingle
        int row=5;
        for(int i=1;i<=row;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }


        int roow=5;
        for(int i=1;i<=row;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print(i);
            }
            System.out.println();
        }





    }
}
