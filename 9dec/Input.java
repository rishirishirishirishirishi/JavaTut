import java.util.Scanner;

public class Input{

    public static void main(String[] args){

        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age?");
        age = sc.nextInt();
        System.out.println("So you are: "+age);

        double Salary;
         
        System.out.println("How much do you even make bro?");
        Salary = sc.nextDouble();
        System.out.println("Impressive! "+Salary+" is a lot for your dumass");

        float weight;

        System.out.println("You look fat, how much do you weigh?");
        weight = sc.nextFloat();
        System.out.println(weight+" kgs??? fucc");


        String name;
        System.out.println("what do they call you?");
        name = sc.next();
        System.out.println(name+" Chaudhary??!!");


        System.out.println("You GAY bro");

        boolean isntGay = sc.nextBoolean();
        System.out.println(" nah you lying");





    }
}