import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // cho một mảng số nguyên arr và số nguyên dương k. hãy dịch xoay toàn bộ phần tử của mảng sang bên phải k bước
        System.out.println("nhập một mảng số nguyên : ");
        String input = sc.nextLine();
        String[] strArr = input.split(" ");
        int [] arr = new int[strArr.length];
        for ( int i = 0 ; i < strArr.length; i++) {
            arr[i] = Integer.parseInt(strArr[i]);

        }
        // cho người dùng nhập số nguyên dương k
        System.out.println("mời bạn nhập một số nguyên dương k: ");
        int k = sc.nextInt();

        // thực hiện dịch chuyển toàn bộ phần tử ra bên ngoài k bước
        int n = arr.length;
        // xử lý yêu cầu thuật toán
        k = k % n;
        int [] rotatedArr = new int[n];
        for (int i = 0; i <n; i++) {
            rotatedArr[(i + k) % n] = arr[i];
        }
        // in ra mảng sau khi được dịch chuyển thành công
        System.out.println("mảng sau khi được dịch chuyển thành công là: ");
        for (int i  = 0; i < n; i++) {
            System.out.print(rotatedArr[i] + " ");
        }




        sc.close();
    }
}
