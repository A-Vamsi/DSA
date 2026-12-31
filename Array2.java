import java.util.*;
class Array2{
    public int[] concatArray(int[] num){

        int[] ans = new int[2*num.length];
        for(int i=0; i<num.length; i++){
            ans[i]=num[i];
            ans[i+num.length]=num[i];
        }
        return ans;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Size Of Input Array : ");
        int n = sc.nextInt();

        System.out.println("Enter "+n+"Elements");
        int[] num = new int[n];
        for(int i=0; i<n; i++){
            num[i] = sc.nextInt();
        }

        Array2 a = new Array2();
        int[] ans = a.concatArray(num);

        System.out.println("Input Array Is : "+Arrays.toString(num));
        System.out.println("Input Array Is : "+Arrays.toString(ans));
    }
}