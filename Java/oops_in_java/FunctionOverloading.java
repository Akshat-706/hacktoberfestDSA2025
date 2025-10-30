import java.util.*;
public class FunctionOverloading{ //using same function name with different parameters

    public static int sum(int num1, int num2){ 
      return num1 + num2;
    }
        public static int sum(int num1, int num2, int num3){ 
      return num1 + num2 + num3;
    }
    public static void main(String[] args) {

        System.out.println(sum(3,5)); 
        System.out.println(sum(3,4,1)); 
    }
}
