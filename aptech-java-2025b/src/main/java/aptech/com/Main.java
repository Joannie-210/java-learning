package aptech.com;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println(Condition.ageValidation(70));

        Scanner scan =  new Scanner(System.in);
        Scanner scan1  = new Scanner(System.in);
//
//        System.out.println("*******************************" +
//                "\nplease select from input\n1:Addition\n2:Substraction\n3.Multiplication\n4 Divison\n" +
//                "*******************************");
//        int choice = scan.nextInt();
//        if(choice==1){
//            System.out.print("enter value of a: ");
//            int a = scan.nextInt();
//            System.out.print("Enter value for b: ");
//            int b = scan.nextInt();
//            int add = Condition.add(a, b);
//            System.out.println(a +"+"+b+"="+add);
//        }else if (choice == 2){
//            System.out.print("enter value of a: ");
//            int a = scan.nextInt();
//            System.out.print("Enter value for b: ");
//            int b = scan.nextInt();
//            int sub = Condition.subtract(a, b);
//            System.out.println(a +"-"+b+"="+sub);
//        }else{
//            System.out.println("Bye bye");
//            System.exit(0);
//
//        }

//        var user1 = new Person(1, "Korede","Uche",17, Gender.FEMALE);
//        user1.setFirst_name("Tinubu");

//        System.out.print("Enter your first name: ");
//        String fname =  scan.next();
//        user1.setFirst_name(fname);

//        System.out.println("Your fname is "+user1.getFirst_name());

//        System.out.println(user1.user_Details());
//
//        System.out.println("********************");
//
//        Person user2  = new Person(2, "Benjamin","Adekunle",56, Gender.MALE);
//        System.out.println(user2.user_Details());

        Students stud1 =  new Students("1","Adebayo","Michael",12,"1010234",Departments.Backend);
        System.out.println(stud1.studentDetail());



//        Manager manger1 =  new Manager()

    }
}