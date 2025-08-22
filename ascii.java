import java.util.*;

public class ascii {

    static String[][] s = {
        { " XX  XXX  XXXX XXX  XXXX XXXX XXXX X  X XXXX XXXX X  X X    X  X X  X  XX  XXXX  XX  XXXX XXXX XXXX X  X X  X X  X X  X X  X XXXX XXXX   X  XXXX XXXX X  X XXXX XXXX XXXX XXXX XXXX "},
        { "X  X X  X X  X X  X X    X    X  X X  X  X     X  X X  X    X XX XX X X  X X  X X  X X  X X      X  X  X X  X X  X X  X X  X   X  X  X  XX  X  X    X X  X X    X       X X  X X  X "},
        { "XXXX XXXX X    X  X XXXX XXXX X    XXXX  X     X  XX   X    X  X X XX X  X XXXX X  X XXXX XXXX   X  X  X X  X X  X  XX   XXX  X   X  X   X    X   XXX XXXX XXXX XXXX   X  XXXX XXXX "},
        { "X  X X  X X  X X  X X    X    X XX X  X  X   X X  X X  X    X  X X XX X  X X    X XX X X     X   X  X  X X  X X XX X  X   X  X    X  X   X   X      X    X    X X  X  X   X  X    X "}, 
        { "X  X XXX  XXXX XXX  XXXX X    XX X X  X XXXX  XX  X  X XXXX X  X X  X  XX  X     XXX X  X XXXX   X  XXXX  XX  X  X X  X   X  XXXX XXXX XXXX XXXX XXXX    X XXXX XXXX  X   XXXX XXXX "},
    };

    public static void main(String[] args){
        showASCIIMenu();
    }

    static void showASCIIMenu(){
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true){
            System.out.println("<---ASCII PATTERN PROJECT--->");
            System.out.println("1. Generate ASCII pattern from a single character");
            System.out.println("2. Generate ASCII pattern from a word");
            System.out.println("3. Generate ASCII pattern from a sentence");
            System.out.println("4. Generate ASCII pattern within a range");
            System.out.print("Enter your choice -->");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    Charac();
                    break;
                case 2:
                    Word();
                    break;
                case 3:
                    Sentance();
                    break;
                case 4:
                    Range();
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 4");
            }

            System.out.print("\nDo you want to continue? (Press 1 for Yes, any other number to exit): ");
            int repeat = sc.nextInt();
            if (repeat != 1) {
                System.out.println("Thank you! Program ended.");
                break;
            }
        }
        sc.close();
    }

    static void Charac() {
        System.out.println("<---Character ASCII--->");
        char c [];
        Scanner sn = new Scanner(System.in);
        System.out.print("Enter a Character or Number: ");
        String input = sn.nextLine();
        
        for(int i=0; i<5; i++) { 
            for(int k=0; k<input.length(); k++) {
                char ch = input.charAt(k);
                int p;
                if (ch >= '0' && ch <= '9') {
                    p = (ch - '0') + 27;
                } else {
                    p = Character.toUpperCase(ch) - 64;
                }
                int cnt = 5 * (p - 1);
                c = String.valueOf(s[i][0]).toCharArray();
                for(int j = cnt; j < cnt + 5; j++) {
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

    static void Word() {
        System.out.println("<---Word ASCII--->");
        char c[];
        Scanner sn = new Scanner(System.in);
        System.out.print("Enter a Word: ");
        String s1 = sn.nextLine();
        int i,j,cnt;
        for(i=0;i<5;i++){
            for(int k=0; k<s1.length();k++){
                char ch = s1.charAt(k);
                int p;
                if (ch >= '0' && ch <= '9') {
                    p = (ch - '0') + 27;
                } else {
                    p = Character.toUpperCase(ch) - 64;
                }
                cnt=5*(p-1);
                c=String.valueOf(s[i][0]).toCharArray();
                for(j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

    static void Sentance() {
        System.out.println("<---Sentance ASCII--->");
        char c[];
        Scanner sn = new Scanner(System.in);
        System.out.print("Enter a Sentance: ");
        String s1 = sn.nextLine();
        int i,j,cnt;
        for(i=0;i<5;i++){
            for(int k=0; k<s1.length();k++){
                char ch = s1.charAt(k);
                if(ch == ' '){
                    System.out.print("     ");
                    continue; 

                }
                int p = Character.toUpperCase(s1.charAt(k));
                p = (p >= 'A' && p <= 'Z') ? (p - 64) : (p - '0' + 27);
                cnt=5*(p-1);
                c=String.valueOf(s[i][0]).toCharArray();
                for(j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

      static void Range() {
        System.out.println("<---Range ASCII--->");
        char c[];
        Scanner sn = new Scanner(System.in);

        System.out.print("Enter the first element: ");
        char first = sn.next().charAt(0);

        System.out.print("Enter the last element: ");
        char last = sn.next().charAt(0);

        
        int start = Character.toUpperCase(first);
        start = (start >= 'A' && start <= 'Z') ? (start - 64) : (start - '0' + 27);
        int end = Character.toUpperCase(last);
        end = (end >= 'A' && end <= 'Z') ? (end - 64) : (end - '0' + 27);

        for(int i=0;i<5;i++){
            c=String .valueOf(s[i][0]).toCharArray();
            for(int j=(5*(start-1));j<(5*(end-1)+5);j++){
                System.out.print(c[j]);
            }
            System.out.println();
        }
    }
}
