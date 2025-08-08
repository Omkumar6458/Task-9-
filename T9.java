import java.util.*;

public class T9 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter T ");
        int t = scn.nextInt();
        scn.nextLine(); //
        while (t > 0) {
            System.out.println("Enter String ");
            String s = scn.nextLine();

            if (s.length() < 3) {
                System.out.println("unvalid input");
            } else if (s.contains("101") || s.contains("010")) {
                System.out.println("Good");
            } else {
                System.out.println("Bad");
            }
            t--;
        }
        scn.close();
    }
}






































  /*
    eg :  1 1 1 1 1 1 0 : BAD
       : 1 0 1 0 1 0 1 0 1 0 1 0 1 0 1 0 : GOOD   ---> FOR GOOD SUB STRING MUST :: --> 010 / 101 
   *   
   *     HERE WE HAVE TO ANALYSIS ATERNATIVE String length = 3:  at index (0)  and index(2) must be same and index(1) not 
   * 
   * 
   */


   //char[] ch = s.toCharArray();
/* 
   if( ch.length < 3)
   {
    System.out.println("unvalid /  can't analysis ");
   }

  int index = ch.length;

  /* 

  for(int i=0;i<index-2;i++)
  {
    for(int j = 1;j < index-1;j++)
    {
       for( int k = 2 ; k< index; k++){    // here wrong approch : k get in crease whole i and j still not move
      if( (ch[i] != ch[j] )&& (ch[i] == ch[k]) )
      {
        System.out.println(" Good");
        return;
      }
      else{
         continue;
      }
    }
  }
  
  }
  
  System.out.println("bad ");

}
  }

  */

  