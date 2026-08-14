import java.util.Scanner;

public class L1 {
    //public static void main(String an[] ) {
    //     int a=10;
    // int b=12;
    // System.out.println(a+b);

    // int a=10;
    // if(a%2==0){
    //     System.out.println("even");
    // }else{
    //     System.out.println("odd");
    // }
    // }

//wap to sum of two num
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter a:");
    //  int a=sc.nextInt();
    // System.out.println("enter b:");
    // int b=sc.nextInt();
    // System.out.print("the sum is:");
    // System.out.println(a+b);

//wap to check no. is even or odd
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter number");
    // int n=sc.nextInt();
    // if(n%2==0){
    //     System.out.println("even");
    // }else{
    //     System.out.println("odd");
    // }
//wap to check no. is +ve -ve or equal
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter number");
    // int n=sc.nextInt();
    // if(n>0){
    //     System.out.println("positive");
    // }else if(n<0){
    //   System.out.println("-ve");
    // }
    // else{
    //     System.out.println("0");
    // }
 //wap to find out greatest no. of 3 
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter number");
    // int a=sc.nextInt();
    // int b=sc.nextInt();
    // int c=sc.nextInt();
    // if(a>b && a>c){
    //     System.out.println("a");
    // }else if(b>c){
    //   System.out.println("b");
    // }
    // else{
    //     System.out.println("c");
    // }


//calculator
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter c:");
    // char c= sc.next().charAt(0);
    // System.out.println("enter a:");
    // int a=sc.nextInt();
    // System.out.println("enter b:");
    // int b=sc.nextInt();
    // if(c == '*'){
    //   System.out.println(a*b);
    // }else if(c=='+'){
    //     System.out.println(a+b);
    // }else if(c == '-'){
    //     System.out.println(a-b);
    // }else if(c=='/'){
    //     System.out.println(a/b);
    // }
//wap to palindromic
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter number");
    // int n=sc.nextInt();
    // int x=n;
    // int sum=0;
    // while(n>0){
    //  int a=n%10;
    //   sum=sum*10+a;
    //   n=n/10;
    // }
    // if(x==sum){
    //     System.out.println("pal");
    // }else{
    //     System.out.println("not");
    // }
//si
    // Scanner sc=new Scanner(System.in);
    // System.out.println("enter p");
    // int p=sc.nextInt();
    // System.out.println("enter r");
    // float r=sc.nextInt();
    // System.out.println("enter t");
    // int t=sc.nextInt();
    // System.out.println((p*r*t)/100);

//hr
//hd=10% of gs
//md=5% of gs

//  Scanner sc=new Scanner(System.in);
//     System.out.println("enter number");
//     int gs=sc.nextInt();
   

//prime no.
    //  Scanner sc=new Scanner(System.in);
    // System.out.println("enter number");
    // int n=sc.nextInt();
    // int count=0;
    // if(n==0){
    //     System.out.println("0");
    // }
    // for(int i=1;i<n;i++){
    //   if(n%i==0){
    //     count++;
    //   }}
    //   if(count>1){
    //     System.out.println("not a prime no.");
    //   }else{
    //     System.out.println("prime no.");
    //   }
    
    


//}

//wap that accept an hour from the user and output the following as indicated below
//  if hour is. >=0  and <12 then print gm 
// if hour is>=12 and less than 18 then print gan
//if hr>=18 and <24 then print ge
//any other input then print time is out of range


//  Scanner sc=new Scanner(System.in);
//     System.out.println("enter number");
//     int n=sc.nextInt();
//     if(n>=0 && n<12){
//         System.out.println("GOOD MORNING");
//     }else if(n>=12 && n<18){
//         System.out.println("GOOD AFTER NOON");
//     }else if(n>=18 && n<24){
//         System.out.println("GOOD EVENING");
//     }else{
//         System.out.println("OUT OF RANGE");
//     }


// a movie threatre has the following ticket pricing rule
//children under 12 yr old pay 5 rs
//seniors 65 yrs and older pay 7rs
//regular adults 12 to 64 yr old pay 10 rs.
//members get a 2rs discount on all ticket prices 
//we sell prompt the user to input there age and whether they have membership card.
//based on this input the program will determine and print the ticket price
// Scanner sc=new Scanner(System.in);
//     System.out.println("enter age");
//     int age=sc.nextInt();

//     System.out.println("give input 1 for having membership and input 0 for not having");
//     String membership=sc.next();
//     int ticketprice;
    
// if(age<12){
//     ticketprice=5;
// }
// else if(age>=12 && age<64){
//     ticketprice=10;
// }
// else{
//     ticketprice=7;
// }
// if(membership.equals("yes")){
//     ticketprice=ticketprice-2;
// }
// System.out.println(ticketprice);


// //     if(membership==0 ){
// // if(age<12){
// //         System.out.println(5);
// //     }else if(age>=12 && age<65){
// //         System.out.println(10);
// //     }else{
// //         System.out.println(7);
// //     }
// //     }if(membership==1 ){
// //         if(age<12){
// //         System.out.println(5-2);
// //     }else if(age>=12 && age<65){
// //         System.out.println(10-2);
// //     }else{
// //         System.out.println(7-2);
// //     }
// //     }


//a student recieve the marks in three sub
//the propgram will calculate totalmarks,avg marks,and determine the grade based on the avg
//if avg>=90 then print grade a 
//if avg >=80 and <90 then print b
//if avg>=70 and <80 then print grade c
//if avg >=60 and < 70 then print grade d
//if avg <=60  print grade e


// Scanner sc=new Scanner(System.in);
//     System.out.println("enter number");
//     int a=sc.nextInt();
//     int b=sc.nextInt();
//     int c=sc.nextInt();
//     System.out.println("total marks" + a+b+c);
//     float avgmarks=(a+b+c)/3.0f;
//     System.out.println("avg marks" + avgmarks);
//     if(avgmarks>=90){
//         System.out.println("GRADE A");
//     }else if(avgmarks>=80 && avgmarks<90){
//         System.out.println("GRADE B");
//     }else if(avgmarks>=70 && avgmarks<80){
//         System.out.println("GRADE C");
//     }else if(avgmarks>=60 && avgmarks<70){
//         System.out.println("GRADE D");
//     }else{
//       System.out.println("GRADE E");
//     }

//TO CALCULATE FACTORIAL OF INTEGER 
// Scanner sc=new Scanner(System.in);
//     System.out.println("enter number");
//     int a=sc.nextInt();
//     int fact=1;
//     for(int i=a;i>0;i--){
//         fact=fact*i;
//     }
//     System.out.println(fact);

// YOU ARE TASKED WITH DEVELOPING A PROGRAM SIMULATE THE LOGIN SYSTEM.
//USER IS GIVEN 3 ATTEMTS TO TYPRE PASSWORD IN INT FORMAT FOR EXAMPLE 4545
//IF THE USER ENTER THE CORRECT PASSWORD IN 3 ATTEMPTS , THEY ARE GRANTED ACCESS
//IF THE USER FAILS TO ENTERV THE CORRECT PASSWORD IN 3 ATTEMPTS ,THEY ARE LOGGED OUT...

 //}

// public static void main(String[] args) {
//     int pass=4545;
//     login(pass);
// }
// public static void login(int pass){
// Scanner sc=new Scanner(System.in);
// int count=0;
//     for(int i=3;i>0;i--){
//         int enter=sc.nextInt();
// if(pass==enter){
//     System.out.println("login successful");
//     break;
// }else{
//     count++;
//      System.out.println(i-1+" attempt left");
// }
// }
// if(count>2){
//     System.out.println("logout");
// }
// }


//WAP TO DISPLAY A TABLE OF ANY NUMBER  LIKE N*I=N
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter number");
    int a=sc.nextInt();
    for(int i=1;i<=10;i++){
      System.out.println(a+"*"+i+"="+a*i);
    }
}

}
