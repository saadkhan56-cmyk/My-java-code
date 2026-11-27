import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int apples=9;
        // int students=50;
        // int applesPerStudent=(int)students/apples;
        // int remaining=(int)students%apples ;
        // System.out.println(remaining);
        // System.out.println(applesPerStudent);

        // int num=938;
        // int temp=num;
        // int sum=0;
        // while(temp!=0){
        // int digit=temp%10;
        // sum+=digit;
        // temp=temp/10;

        // }
        // System.out.println(sum);

        // System.out.printf("%-10s%-10s%-10s%-10s%-10s%n","degrees","radians","sin","cos","tan");
        // int degrees=30;
        // double radians=Math.toRadians(degrees);
        // double sin=Math.sin(radians);
        // double cos=Math.cos(radians);
        // double tan=Math.tan(radians);
        // System.out.printf("%-10d%-10.4f%-10.4f%-10.4f%-10.4f%n",degrees,radians,sin,cos,tan);

        // int x = 12;
        // int y = 5;
        // double result = x / y + (double)(x % y) / 2;
        // System.out.printf("Result: %.2f%n", result);

        // int a = 5,
        // b = 2, c = 8;
        // boolean flag = (++a * b-- > 10) ||
        // (c++ % 3 == 0);
        // System.out.println("flag=" + flag + ", a=" + a + ", b=" + b + ", c=" + c);

        // int count = 1, sum = 0;
        // while(count <= 5) {
        // sum += (count % 2 == 0) ? count * 2 : -count; count++; }
        // System.out.println("Sum = " + sum);

        // double temp =
        // 98.6;
        // int code = (int) temp / 10;
        // byte d =(byte) (code * 20);
        // System.out.println("d = " + d);

        // int digit5= 12345;
        // int copy=digit5;
        // int digit6;
        // int sum1=0;
        // while(copy!=0){
        // digit6=copy%10;
        // sum1+=digit6;
        // copy/=10;
        // }
        // if(sum1%3==0){
        // digit6=(digit5*10)+7;
        // System.out.println("digit6 = " + digit6);
        // }
        // else{
        // digit6=(digit5*10)+3;
        // System.out.println("digit6 = " + digit6);
        // }

        // System.out.println("Enter a number greater than 0: ");
        // int num = sc.nextInt();
        // int lowest=num;
        // do{if(num<=0){
        // System.out.println("Invalid input. Please enter a number greater than 0.");
        // System.out.println("Enter a number greater than 0: ");
        // num = sc.nextInt();

        // }
        // else{
        // while(num>0){
        // System.out.println("Enter a number greater than 0: ");
        // num = sc.nextInt();
        // if(num<lowest && num>0){
        // lowest=num;
        // }
        // }
        // }

        // }while(num!=-99);
        // System.out.println("The lowest number entered is: " + lowest);

        // double grandTotal = 0;
        // for(int team=1;team<=3;team++){
        // double teamTotal=0;
        // System.out.println("Enter the salaries for team " + team + ":");
        // for(int dev=1;dev<=5;dev++){
        // System.out.print("developer " + dev + ": ");
        // double salary=sc.nextDouble();
        // double net=salary-(salary*0.05);

        // teamTotal+=net;
        // }
        // grandTotal+=teamTotal;
        // System.out.println("Team " + team + " total salary: " + teamTotal);
        // }
        // System.out.println("Grand total salary for all teams: " + grandTotal);

        // parking lot revenue calculator
        // final int carRate=30;
        // final int bikeRate=20;
        // final int busRate=50;
        // final int limit=2000;
        // double totalRevenue=0;
        // int count=0;
        // int hrWorked;
        // int choice;
        // do{
        // System.out.println("Enter vechicle type");
        // System.out.println("1.car\n"+"2.bike\n"+"3.bus\n"+"4. Exit\n");
        // choice=sc.nextInt();
        // int bill;
        // switch(choice){
        // case 1:
        // System.out.println("enter hr of your parking");
        // hrWorked=sc.nextInt();
        // count++;
        // bill=carRate*hrWorked;
        // totalRevenue+=bill;
        // System.out.println("bill is :"+bill);
        // break;
        // case 2:
        // System.out.println("enter hr of your parking");
        // hrWorked=sc.nextInt();
        // count++;
        // bill=bikeRate*hrWorked;
        // totalRevenue+=bill;
        // System.out.println("bill is :"+bill);

        // break;
        // case 3:
        // System.out.println("enter hr of your parking");
        // hrWorked=sc.nextInt();
        // count++;
        // bill=busRate*hrWorked;
        // totalRevenue+=bill;
        // System.out.println("bill is :"+bill);

        // break;
        // case 4:
        // System.out.println("exiting..");
        // break;
        // default:
        // System.out.println("invalid input");

        // }
        // if(totalRevenue>limit){
        // double netBill=totalRevenue-(totalRevenue*0.15);
        // System.out.println("net bill is :"+netBill);
        // }
        // else{
        // System.out.println("total revenue is :" + totalRevenue);
        // }

        // }while(choice!=4);

        // palindrome checker
        // System.out.println("Enter a number to check if it is a palindrome: ");
        // int num = sc.nextInt();
        // int original = num;
        // int reverse = 0;
        // while(num != 0) {
        // int digit = num % 10;
        // reverse = reverse * 10 + digit;
        // num /= 10;
        // }
        // if (original == reverse) {
        // System.out.println(original + " is a palindrome.");
        // } else {
        // System.out.println(original + " is not a palindrome.");
        // }

        // security token checker
        // int sum = 0;
        // String reverse1="";

        // System.out.println("Enter a security token: ");
        // String token = sc.next();
        // if(token.length()!=10){
        // System.out.println("Invalid token length. Token must be 10 characters
        // long.");
        // return;
        // }
        // else{
        // for (int i=0;i<token.length()-2;i++){
        // if(token.charAt(i)==token.charAt(i+1)&&token.charAt(i+1)==token.charAt(i+2)){
        // System.out.println("High risk token.");
        // break;

        // }

        // }for(int i=0;i<token.length();i++){
        // char ch=token.charAt(i);
        // if(ch >= '0' && ch <= '9'){
        // sum+=Character.getNumericValue(ch);
        // }

        // }
        // if(sum%2!=0){
        // System.out.println("unbalanced key");
        // }
        // else{
        // System.out.println("balanced key");
        // }

        // for (int j=token.length()-1;j>=0;j--){
        // reverse1+=token.charAt(j);
        // String firstThreeChars=token.substring(0,3);
        // if(reverse1.equals(firstThreeChars)){
        // System.out.println("mirror key");
        // }
        // // else{
        // // System.out.println("unbalanced key");
        // // }
        // }

        // }

        // bill calculator
        // System.out.println("enter your plan .1 .basic \n" + "2.premium\n");
        // String plan = sc.next();
        // System.out.println("enter GB used");
        // int gbUsed = sc.nextInt();
        // System.out.println("are you late in payment? (true/false)");
        // boolean late = sc.nextBoolean();
        // double bill = 0;
        // double surcharge = 0;
        // double gst = 0;
        // double totalBill = 0;
        // if (plan.equalsIgnoreCase("basic")) {

        // if (gbUsed <= 50) {
        // bill = gbUsed * 10;
        // } else if (gbUsed > 50) {
        // bill = 50 * 10 + (gbUsed - 50) * 12;
        // }
        // } else if (plan.equalsIgnoreCase("premium")) {

        // if (gbUsed <= 100) {
        // bill = gbUsed * 20;
        // } else if (gbUsed > 100) {
        // bill = 100 * 20 + (gbUsed - 100) * 12;
        // }
        // }
        // if (gbUsed > 200) {
        // surcharge = bill * 0.08;
        // }

        // gst = (bill + surcharge) * 0.15;

        // if (late) {
        // double latFee = 200;
        // }
        // totalBill = (bill + latFee + surcharge + gst);
        // System.out.printf("bill amount: %.2f\n", bill);
        // System.out.printf("surcharge: %.2f\n", surcharge);
        // System.out.printf("GST: %.2f\n", gst);
        // System.out.printf("total bill: %.2f\n", totalBill);

        // // car parking fee calculator
        // System.out.println("enter your vehicle type 1.car 2.bike ");
        // String vehicleType = sc.next();
        // System.out.println("enter hours parked");
        // int hoursParked = sc.nextInt();
        // double billAmount = 0;
        // double totalAmount = 0;
        // System.out.println("is ticket lost? (true/false)");
        // boolean ticketLost = sc.nextBoolean();
        // if (vehicleType.equalsIgnoreCase("car")) {
        // if (hoursParked <= 2) {
        // billAmount = hoursParked * 50;
        // } else {
        // billAmount = 2 * 50 + (hoursParked - 2) * 30;

        // }

        // } else if (vehicleType.equalsIgnoreCase("bike")) {
        // if (hoursParked <= 3) {
        // billAmount = hoursParked * 30;
        // } else {
        // billAmount = 2 * 30 + (hoursParked - 2) * 10;

        // }
        // }
        // if (hoursParked > 12) {
        // totalAmount = billAmount + (billAmount * 0.10);
        // } else {
        // totalAmount = billAmount;
        // }
        // if (ticketLost) {
        // totalAmount += 500;
        // }
        // System.out.printf("bill amount: %.2f\n", billAmount);
        // System.out.printf("total amount: %.2f\n", totalAmount);

        // // password strength checker
        // System.out.println("enter your password");
        // String password = sc.next();
        // if (password.length() < 8) {
        // System.out.println("too short");
        // return;
        // } else {
        // int digitCount = 0;
        // int charCount = 0;
        // for (int i = 0; i < password.length(); i++) {
        // char ch = password.charAt(i);
        // if (Character.isDigit(ch)) {
        // digitCount++;
        // } else if (Character.isUpperCase(ch)) {
        // charCount++;
        // }
        // }
        // if (digitCount == 0 || charCount == 0) {
        // System.out.println("weak password");
        // }
        // boolean repeat = false;
        // for (int i = 0; i < password.length() - 2; i++) {
        // if (password.charAt(i) == password.charAt(i + 1) && password.charAt(i + 1) ==
        // password.charAt(i + 2)) {
        // repeat = true;
        // break;
        // }
        // if (repeat) {
        // System.out.println("repeated characters");
        // }

        // }
        // String reverse = "";
        // for (int j = password.length() - 1; j >= 0; j--) {
        // reverse += password.charAt(j);
        // }
        // if (reverse.equals(password)) {
        // System.out.println("palindrome password");
        // }
        // }

        // // ID validator
        // System.out.println("enter your ID");
        // String id = sc.next();
        // if (id.length() != 8) {
        // System.out.println("invalid ID length");
        // return;
        // }
        // boolean validFormat = true;
        // for (int i = 0; i < id.length(); i++) {
        // char ch = id.charAt(i);
        // if (i < 3) {
        // if (!Character.isUpperCase(ch)) {

        // validFormat = false;
        // }
        // } else {
        // if (!Character.isDigit(ch)) {

        // validFormat = false;
        // }

        // }

        // }
        // if (!validFormat) {
        // System.out.println("invalid ID format");
        // return;
        // }
        // int sum = 0;
        // for (int i = 4; i < 8; i++) {
        // sum += Character.getNumericValue(id.charAt(i));
        // }
        // if (sum > 20) {
        // System.out.println("High series");

        // } else if (sum >= 10) {
        // System.out.println("Medium series");
        // } else {
        // System.out.println("Low series");
        // }

        // int lastDigit = Character.getNumericValue(id.charAt(id.length() - 1));
        // if (lastDigit % 2 == 0) {
        // System.out.println("Even ID");
        // } else {
        // System.out.println("Odd ID");
        // }

        // delivery charges calculator
        // System.out.println("enter the weight of the package");
        // double weight = sc.nextDouble();
        // double bill = 0;
        // double totalBill = 0;
        // double insuranceBill = 0;
        // double grossBill = 0;
        // double extraCharge = 0;
        // System.out.println("do you have insurance? (true/false)");
        // String insurance = sc.next();
        // System.out.println("enter the type of delivery \n" + "1.standard\n" + "2.express\n");
        // int deliveryType = sc.nextInt();
        // switch (deliveryType) {

        //     case 1:
        //         if (weight <= 5) {
        //             bill = weight * 100;
        //         } else if (weight > 5) {
        //             bill = 5 * 100 + (weight - 5) * 80;
        //         }
        //         break;
        //     case 2:
        //         if (weight <= 2) {
        //             bill = weight * 250;
        //         } else if (weight > 2) {
        //             bill = 2 * 250 + (weight - 2) * 180;
        //         }
        //         break;
        //     default:
        //         System.out.println("invalid delivery type");
        //         return;

        // }
        // if (weight > 20) {
        //     totalBill = (bill * 0.12);
        // }
        // if (insurance.equalsIgnoreCase("true")) {
        //     insuranceBill = bill * 0.03;

        // }

        // extraCharge = bill * 0.05;

        // grossBill = bill + insuranceBill + totalBill + extraCharge + 100;

        // System.out.printf("total bill: %.2f\n", grossBill);
        // System.out.printf("bill amount: %.2f\n", bill);
        // System.out.printf("insurance bill: %.2f\n", insuranceBill);
        // System.out.printf("extra charge: %.2f\n", extraCharge);
        // System.out.printf("total bill: %.2f\n", totalBill);

        System.out.println("enter your user name");
        String userName = sc.next();
        if (!(userName.length() >= 6 && userName.length() <= 12)) {
            System.out.println("invalid user name length");
            return;
        }
        if (!Character.isLetter(userName.charAt(0))) {
            System.out.println("invalid user name format");
            return;
        }
        for (int i = 0; i < userName.length(); i++) {
            char ch = userName.charAt(i);
            if (!(Character.isLetterOrDigit(ch) || ch == '_')) {
                System.out.println("invalid user name format");
                return;
            }
        }
        int countDigit = 0;
        int underScoreCount = 0;
        for (int i = 0; i < userName.length(); i++) {
            char ch = userName.charAt(i);
            if (Character.isDigit(ch)) {
                countDigit++;
            }
            if (ch == '_') {
                underScoreCount++;
            }
         }
         if (countDigit >= 3) {
                System.out.println("STRONG NAME");
            } else if (countDigit >= 1 || underScoreCount >= 1) {
                System.out.println("MEDIUM NAME");
            } else {
                System.out.println("plain NAME");
            }
        String lastChar = userName.substring(userName.length() - 2);
        String firstChar = userName.substring(0, 2);
        if (lastChar.equals(firstChar)) {
            System.out.println("ECHO NAME");
        }


        

    }

}
