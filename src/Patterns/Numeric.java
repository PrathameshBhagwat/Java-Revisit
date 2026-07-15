package Patterns;

public class Numeric {
//    public void pattern1(int N){
//        for(int i=1; i<=N; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print(j+" ");
//            }
//            System.out.println();
//        }
//    }

//    public void pattern2(int N){
//        for(int i=1; i<=N; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print(i+" ");
//            }
//            System.out.println();
//        }
//    }
public void pattern3(int N){
    for(int i=N; i>=1; i--){
        for(int j=1; j<=i;j++){
            System.out.print(j);
        }
        System.out.println();
    }
}

    public static void main(String[] args){
        int N = 6;
        Numeric sol=new Numeric();
//        sol.pattern1(N);
//        sol.pattern2(N);
        sol.pattern3(N);

    }
}
