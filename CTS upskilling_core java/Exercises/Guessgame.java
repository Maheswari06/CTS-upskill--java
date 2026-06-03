import java.util.*;
public class Guessgame {
    public static void main(String []args){
    Scanner sc= new Scanner(System.in);
    Random rand = new Random();
    int n = rand.nextInt(100)+1;
    System.out.println("enter the number");
    int guess = 0;
    while(guess!=n)
    {
         guess = sc.nextInt();
        if(n<guess)
        {
            System.out.println("High");
        }
        else if(n>guess)
        {
            System.out.println("low");
        }
        else
        {
            System.out.println("correct");
        }
    }
}
}
