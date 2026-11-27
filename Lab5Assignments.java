import java.util.Scanner;

public class Lab5Assignments {
    public static void  main(String[] args) {
//        int num1 = (int) (Math.random() * 10);   /*Math.random chooses a random value between 0 and 1
//                 and the multiplied by 10 to become 1-9 ,and then casted to int*/
//        int num2 = (int) (Math.random() * 10);
//        System.out.println("what is " + num1 + "+ " + num2 + "?");
//        int result = num1 + num2;
//        Scanner sc = new Scanner(System.in);
//        int answer = sc.nextInt();
//        while (result != answer) {
//            System.out.println("Wrong answer, please try again,,What is " + num1 + "+" + num2);
//            answer = sc.nextInt();
//        }
//        System.out.println("You got " + answer);


        //ACTIVITY 2
        Scanner console=new Scanner(System.in);
        System.out.println("enter a limit");
        int limit=console.nextInt();
        System.out.println("Enter number of limit "+limit);

        int number=0;

        int sum=0;


        for( int i=1;i<+limit;i++) {
            number = console.nextInt();
            sum += number;
        }
        System.out.println("The sum is "+sum);
        if(limit!=0){
            double avg=(double)sum/limit;
            System.out.println("The average is "+avg);
        }
        else{
            System.out.println("not input");
        }


    //Activity 3
    final int SENTINAL=-999;    //
        int number1;
        int sum1=0;
        int count=0;
        System.out.println("enter a number ending with " +SENTINAL);
        number1=console.nextInt();
        while(number1!=SENTINAL){       //sentinal_controlled while loop,exits on a speccifi value
            sum1+=number1;
            count++;
            number1=console.nextInt();
        }
        System.out.println("The sum is "+sum1);
        if(count!=0){
            double avg1=(double)sum1/count;
            System.out.println("The average is "+avg1);
        }
        else{
            System.out.println("no input");
        }







    }

}

