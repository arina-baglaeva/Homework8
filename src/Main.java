import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        //task 1
        int[] arr = new int[]{1,2,3};
        double [] arr2 = {1.57, 7.654, 9.986};
        char [] strArr = new char[3];
        strArr[0] ='A';
        strArr[1]='B';
        strArr[2]='C';
        //task 2
        System.out.print(arr[0]+", "+arr[1]+", "+ arr[2]);
        System.out.println();
        System.out.print(arr2[0]+", "+arr2[1]+", "+ arr2[2]);
        System.out.println();
        System.out.print(strArr[0]+", "+strArr[1]+", "+ strArr[2]);
        System.out.println();
        //task 3
        System.out.print(arr[2]+", "+arr[1]+", "+ arr[0]);
        System.out.println();
        System.out.print(arr2[2]+", "+arr2[1]+", "+ arr2[0]);
        System.out.println();
        System.out.print(strArr[2]+", "+strArr[1]+", "+ strArr[0]);
        System.out.println();
        //4 task
        for(int i=0; i<arr.length; i++){
            if (arr[i]%2==1){
                arr[i] +=1;
            }
        }
        System.out.println(Arrays.toString(arr));




        }
    }
