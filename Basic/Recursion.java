package Basic;

public class Recursion {

    public static int sum(int k){
        if(k > 0){
            return k + sum(k - 1);
        }else{
            return 0;
        }
    }

    // Halting Condition
    public static int sum2(int start, int end){
        if(end > start){
            return end + sum2(start, end - 1);
        }else{
            return end;
        }
    }

    // Coundown with Recursion
    static void countdown(int n){
        if(n > 0){
            System.out.println(n + " ");
            countdown(n - 1);
        }
    }



    public static void main(String[] args) {

        int result = sum(10);
        System.out.println(result);


        int result2 = sum2(5, 10);
        System.out.println(result2);


        countdown(5);
        
    }
}
