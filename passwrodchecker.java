package dowhile;
import java.util.*;

public class passwrodchecker {
    public static void main(String[] args){
        Scanner sc =new Scanner (System.in);
        int passwrod;
        while(true){
            passwrod=sc.nextInt();

            if(passwrod ==1234){
                System.out.println("passwrod successfu;l");
            }
            break;

        }
        System.out.println("not succeessfuil");
    }
    
}
