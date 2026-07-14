package Arrays;
import java.util.Arrays;

public class intro {
    public static void main(String []args){
        int[] arr={1,2,3,4,5,6,7,8,0};
        int sum =0;
        int min=Integer.MAX_VALUE;
        for(int num: arr){
            if(min>num){
                min = num;
            }
        }
        System.out.println(min);

        //Calculate the average
        for(int num : arr){
            sum= sum + num;
        }
        System.out.println("Average is"+(sum/arr.length));

        //Calculate the even and odd
        int even=0;
        int odd=0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Even and odd are : "+ even + odd);

        //Reverse an array
        int left =0;
        int right = arr.length-1;
        while(left<right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;


        }
        System.out.print("Reversed array" + Arrays.toString(arr));
    }
}
