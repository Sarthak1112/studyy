import java.util.*;

// GET BIT
// public class bits {
//    public static void main(String args[]) {
//       int n = 5; //0101
//       int pos = 2;
//       int bitMask = 1<<pos;
      


//       if((bitMask & n) == 0) {
//           System.out.println("bit was zero");
//       } else {
//           System.out.println("bit was one");
//       }
//    }
// }


// SET BIT
// public class bits {
//     public static void main(String[] args) {
//         int n = 5;
//         int pos = 1;
//         int bitMask = 1<<pos;
        
//         int setBit = n|bitMask;
//         System.out.println(setBit);

//     }
    
// }    



// CLEAR BIT
// public class bits {
//     public static void main(String[] args) {
//         int n=5;
//         int pos =2;
//         int bitMask = 1<<pos;
//         int newbitMask = ~bitMask;

//         int clearBit = newbitMask&n;
//         System.out.println(clearBit);        

         
//     }
    
// } 



// UPDATE BIT
public class bits {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int operation = sc.nextInt();
        int n=5;
        int pos = 1;
        int bitMask = 1<<pos;
        // for operation = 1
        
        if (operation == 1){
            int setBit = n|bitMask;
            System.out.println(setBit);
        }else{
            // for operation = 0
            if(operation ==0){
                int newbitMask = ~bitMask;
                int clearBit = newbitMask&n;
                System.out.println(clearBit);
            }
            
        }
        
        
        
        
        


   }
}

