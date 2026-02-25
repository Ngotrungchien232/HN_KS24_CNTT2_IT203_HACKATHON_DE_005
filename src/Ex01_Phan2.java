import java.util.Scanner;

public class Ex01_Phan2 {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
// nhap một chuỗi bất kì
        System.out.println("mời bạn nhập một chuỗi bất kì cách nhau bởi khoảng trằng: ");
        String input = sc.nextLine();
        // tách từ dựa vào khoảng trống dấu cách
        String [] words  = input.split(" ");
        StringBuilder reversed = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            StringBuilder reversedWord = new StringBuilder(words[i]);
            reversedWord.reverse(); // phương thức reverse dảo ngược chuỗi
            reversed.append(reversedWord).append(" "); // append thêm vào stringbuler chính là thêm lại dấu cách
        }


        // in ra chuỗi sau khi đã đảo ngược
        System.out.println("chuỗi sau khi đã đảo ngược là: " + reversed.toString().trim());







        sc.close();
    }
}
