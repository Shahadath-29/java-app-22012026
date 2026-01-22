import java.util.Scanner;

class Program2 {
     public static void main(String[] args){
          Scanner scanner = new Scanner(System.in);
          System.out.println("Enter your first name");
          String firstname= scanner.next();
           System.out.println("Enter your last name");
          String lastname= scanner.next();

          System.out.println("Enter your age:");
          int age = scanner.nextInt();
           
          System.out.println("Your first name is " + firstname);
          System.out.println("Your first name is " + lastname);

          System.out.println("Your age is " + age);
}
}