package Basic;

public class Scope {

    public static void main(String[] args) {


        int x = 90;
        System.out.println(x);


        int y = 300;
        System.out.println(y);


        // Loop scope
        for(int i = 0; i < 10; i++){
            System.out.println(i);  
        }

        for(int i = 0; i < 3; i++){
            System.out.println("Loop 1 :" + i);
        }
        for(int i = 0; i < 2; i++){
            System.out.println("Loop 2 :" + i);
        }
    }
}
