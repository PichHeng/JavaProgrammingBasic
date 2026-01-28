package Basic;

public class Method_Overloading {

    static int PlusMethodInt(int x, int y){
        return x + y;
    }
    static double PlusMethodDouble(double x, double y){
        return x + y;
    }

    static void main(String[] args){


        // Call the overloaded methods 1
        int Number1 = PlusMethodInt(30, 60);
        double Number2 = PlusMethodDouble(3.3, 6.6);
        System.out.println("INT :" + Number1);
        System.out.println("DOUBLE :" + Number2);
    }



}
