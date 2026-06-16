import java.util.*;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int x=0,y=0;
        System.out.println("Enter input:");
        String str = s.nextLine();

        String[] parts = str.split(" ");

        for (String p : parts) {
            char ch = p.charAt(0);
            int val = Integer.parseInt(p.substring(1));

           // System.out.println(ch + " " + val);
           switch(ch)
           {
               case 'x':
                   x=val;
                   break;
               case 'y':
                   y=val;
                   break;
               case 'N':
                   y+=val;
                   break;
               case 'S':
                   y-=val;
                   break;
              case 'E':
                   x+=val;
                   break;
             case 'W':
                   x-=val;
                   break;
           }
        }
        System.out.println("("+x+","+y+")");
        String dir="";
        if(x>0 && y>0)
        {
            dir="NE";
        }
        else if(x>0 && y<0)
        {
            dir="SE";
        }
        else if(x<0 && y>0)
        {
            dir="NW";
        }
        else if(x<0 && y<0)
        {
            dir="SW";
        }
        else if(x>0)
        {
            dir="E";
        }
        else if(x<0 )
        {
            dir="W";
        }
        else if( y>0)
        {
            dir="N";
        }
        else if( y<0)
        {
            dir="S";
        }
        else
        {
            dir="origin";
        }
        System.out.println(dir);
    }
}
