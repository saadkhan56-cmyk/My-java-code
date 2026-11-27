public class PracticeQuestions {
    public static void main(String[] args) {
        for (int i=4;i>=1;i-- ){                //it will print traingle
            for (int j=1;j<=i;j++){
                System.out.print("#");
            }
            System.out.println();
        }

        // find sum of even numbers between 1 to 20
        int sum=0;
        for(int i=1;i<=20;i++){
            if(i%2==0){
                sum+=i;
            }
        }
        System.out.println(sum);

        //Factorial of a given number
        int x=5;        //you can also take a number as input from user
        int factorial=1;
        for (x=5;x>=1;x--)
            factorial=factorial*x;
        System.out.println("Factorial ia: "+factorial);

        //Multiplication table of 7 or any number
        int y=7;
        int table=1;
        for (int i=1;i<=10;i++){        //means upto 10
            System.out.println(i + "x" + y+"=" +(i*y) );
        }

        //repeat 1 5 times
        int number=1;
        for(int i=1;i<=3;i++)
            System.out.print(number +" ");




    }
}
