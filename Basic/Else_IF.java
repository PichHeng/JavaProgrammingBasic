package Basic;

public class Else_IF {
    public static void main(String[] args){


        // Example 1        
        int weather = 1;
        if(weather == 1){
            System.out.println("Bring an Unrella\n");
        }else if(weather == 2){
            System.out.println("Wear Sun Glasses\n");
        }else{
            System.out.println("Go outside normally\n");
        }


        // Example 2
        int time = 22;
        if(time < 10){
            System.out.println("Good Morning\n");
        }else if(time <10){
            System.out.println("Good Day\n");
        }else{
            System.out.println("Good Evening\n");
        }



    }
}
