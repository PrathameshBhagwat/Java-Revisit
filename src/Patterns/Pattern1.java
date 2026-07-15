package Patterns;

public class Pattern1 {
//    public void pattern1(int N){
//        //Outer loop for the rows
//        for(int i=0; i<N; i++){
//            //Inner loop for the columns
//            for(int j=0; j<N; j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//    public void pattern2(int N) {
//        //Outer loop for the rows
//        for (int i = 0; i < N; i++) {
//            //Inner loop for the columns
//            for (int j = 0; j < i; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
      public void pattern3(int N){
          for(int i=N; i>=1; i--){
              for(int j=1; j<=i;j++){
                  System.out.print("* ");
              }
              System.out.println();
          }
      }


    public static void main(String[] args) {
        Pattern1 sol = new Pattern1();
        int N = 5;
//        sol.pattern1(N);
//        sol.pattern2(N);
          sol.pattern3(N);
    }
}

