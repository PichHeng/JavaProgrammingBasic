package Basic;

public class Method_Parameters {

    // Single Parameter
    static void myMethod(String fname) {
        System.out.println(fname + " Procy");
    }

    // Multiple Parameters
    static void SecondMethod(String first_name, String last_name, int age) {
        System.out.println(first_name + " " + last_name + " is " + age);
    }

    // Method with If...Else
    static void checkAge(int age) {
        // If age is less than 18, print "Access denied"
        if (age < 18) {
            System.out.println("Access Denied - Too young");
            // If age is greater than, or equal to 18, print "Access granted"
        } else {
            System.out.println("Access Grantged - You are old enough!");
        }
    }

    // Method with return value and parameters
    static int ReturnMethod(int x, int y) {
        return x + y;
    }
    static int CalculateNum(int num1, int num2){
        return num1 * num2;
    }
    static int TheMethod(int u, int o){
        return u + o;
    }
    // Method that double the number
    static int doubleGame(int number){
        return number * 2;
    }



    public static void main(String[] args) {

        // Call the first method (myMethod)
        myMethod("Liam");
        myMethod("Dambo");

        // Calll the second method (SecondMethod)
        SecondMethod("Pich", "Heng", 21);
        SecondMethod("Lebron", "James", 33);
        SecondMethod("Double", "Tank", 30);

        // Call teh third method (checkAge)
        checkAge(18);

        // Call the fourth method (ReturnMethod)
        System.out.println(ReturnMethod(10, 20));
        System.out.println(CalculateNum(30, 0));

        // Call teh fifth method (TheMethod)
        int z = TheMethod(20, 20);
        System.out.println(z);


        // Call the sixth method (doubleGame)
        for(int i = 1; i <= 10; i++){
            System.out.println("Double of " + i + " is : " + doubleGame(i));
        }
    }
}
