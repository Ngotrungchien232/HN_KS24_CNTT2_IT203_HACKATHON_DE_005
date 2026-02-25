import java.util.Scanner;

public class Ex2_Phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      // nhập mảng số nguyên A có cả số âm và dương
        System.out.println("mời bạn nhập một mnagr số nguyên gồm cả số âm và số dương : ");
        String input = sc.nextLine();

int i;
        String[] strArr = input.split(" ");
        int [] arr = new int[strArr.length];

        for (  i = 0 ; i < strArr.length; i++) {
            arr[i] = Integer.parseInt(strArr[i]);
        }

        // tìm phần tử lớn nhất trong mảng
        int max = arr[0];
        for ( i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        // tìm phần tử nhỏ nhất có trong mảng
        int min = arr[0];
        for (i = 1; i < arr.length; i++){
            if(arr[i] < min) {
                min = arr[i];
            }
        }
        // tìm chuỗi con liên tiếp có tổng lớn nhất trong mảng
        int maxSum = arr[0];
        int currentSum = arr[0];
        for ( i = 1; i < arr.length; i++) {
            currentSum += arr[i];
            if (currentSum > maxSum ){
                maxSum = currentSum;

            }
            if ( currentSum < min ) {
                currentSum = 0;
            }

        }


        System.out.println("chuối con liên tiếp có tổng lớn nhất trong mảng là: " + maxSum);







        sc.close();
    }
}
