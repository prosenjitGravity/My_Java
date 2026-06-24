package Exception_Handling;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class TryWithResources {
    public static void main(String[] args)throws IOException {
        int num =0 ;
        try(BufferedReader predator = new BufferedReader(new InputStreamReader(System.in))){
            num = Integer.parseInt(predator.readLine());
            System.out.println("Entered number is  : "+num);
        }
    }
}
