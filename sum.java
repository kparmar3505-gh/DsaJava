import java.util.*;//package name is used to import the java.util package which contains the Scanner class.

public class main //main is the name of the class.
{
    public static void main(String[] args) //main is the entry point of the program. string args[] is used to take input from the user.
    {
        Scanner sc = new Scanner(System.in); //Scanner class is used to take input from the user. sc is the object of the Scanner class. System.in is used to take input from the console.
        int a = sc.nextInt(); //sc. is used to call the nextInt() method. nextInt() is used to take input from the user in the form of an integer. a is the variable which stores the input value.
        int b = sc.nextInt(); //b is the variable which stores the input value.
        int Sum = a+b; //Sum is the variable which stores the sum of a and b.
        System.out.println(Sum); //println() is used to print the value of Sum on the console.
    }
}