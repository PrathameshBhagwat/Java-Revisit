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


//      public void pattern3(int N){
//          for(int i=N; i>=1; i--){
//              for(int j=1; j<=i;j++){
//                  System.out.print("* ");
//              }
//              System.out.println();
//          }
//      }


//public void pattern4(int N){
//    for(int i=0; i<N; i++){
//        for(int j=0;j<N-i-1;j++){
//            System.out.print(" ");
//        }
//        for(int j=0;j<2*i+1;j++){
//            System.out.print("*");
//        }
//        for(int j=0;j<N-i-1;j++){
//            System.out.print(" ");
//        }
//        System.out.println();
//    }
//}


//    public void pattern5(int N){
//
//            for(int i=0; i<N; i++){
//                for(int j=0;j<i;j++){
//                    System.out.print(" ");
//                }
//                for(int j=0;j< 2*N-(2*i+1);j++){
//                    System.out.print("*");
//                }
//                for(int j=0;j<i;j++){
//                    System.out.print(" ");
//                }
//                System.out.println();
//            }
//    }

//    public void pattern6(int N){
//        for(int i=0; i<2*N;i++){
//            int stars = i;
//
//            if(i>N) stars = 2*N-i;
//
//            for(int j=1;j<=stars;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }

    public void pattern7(int N){
        for(int i=0; i<N; i++){
            for(int j=0; j<N; j++){
                if(i==0 || j==0 || i==N-1 || j==N-1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Pattern1 sol = new Pattern1();
        int N = 5;
//        sol.pattern1(N);
//        sol.pattern2(N);
//        sol.pattern3(N);
//        sol.pattern4(N);
//        sol.pattern5(N);
//        sol.pattern6(N);
        sol.pattern7(N);
    }
}

