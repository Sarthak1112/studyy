// stack connected to heap
// variable name stored in stack 
// variable value stored in heap
// in string class when change made the data in added and the the previous data gets deleted

// if we use string builder class then the data gets added further in the same position in heap rather than creting new and deleting again.


// public class stringbuildd {
//     public static void main(String[] args) {
//         StringBuilder sb = new StringBuilder("Sarthak");
//         System.out.println(sb);

//         // char at index 0
//         System.out.println(sb.charAt(0));

//         // set char at index 0
//         sb.setCharAt(0, 'T');
//         System.out.println(sb);
        
//         // insert an character
//         sb.insert(7, "Sarthak");
//         System.out.println(sb);

//         // delete characters
//         sb.delete(0,6);
//         System.out.println(sb);
//         sb.deleteCharAt(0);
//         System.out.println(sb);

//         // appending

//         sb.append(" Arora");
//         System.out.println(sb);
//         System.out.println(sb.length());
//     }
// }

import java.util.Scanner;

public class stringbuildd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("hello");
        

        for(int i=0; i<sb.length()/2; i++){
            int front = i;
            int back = sb.length()-1-i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
            
        }
        System.out.println(sb);
    }
    
}
