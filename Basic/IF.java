package Basic;

public class IF {
    public static void main(String[] args){

        // Example 1
        System.out.println("---------Example 1---------\n");
        boolean isRaining = true;
        if(isRaining){
            System.out.println("Bring an Unbrella\n");
        }

        // Example 2
        System.out.println("---------Example 2---------\n");
        if( 20 > 18 ){
            System.out.println("20 is greatger than 18\n");
        }


        // Example 3
        System.out.println("---------Example 3---------\n");
        int x = 10;
        int y = 20;
        if( x < y){
            System.out.println("x is less than y\n");
        }

        // Example 4
        System.out.println("---------Example 4---------\n");
        int a = 20;
        int b = 20;
        if( a == b){
            System.out.println("A is equal to B\n");
        }

        // Example 5 (Using Boolean Variable)
        System.out.println("---------Example 5---------\n");
        boolean IsLightOn = true;
        if(IsLightOn){
            System.out.println("The light is On\n");
        }


        // Example 6
        System.out.println("---------Example 6---------\n");
        boolean DoorIsOpen = false;
        if(DoorIsOpen){
            System.out.println("The door is Open\n");
        }
        System.out.println("This line runs no matter what\nBecause it is outside the if statement\n");





        
    }
}
