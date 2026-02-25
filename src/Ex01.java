import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args){
      // cho người dùng nhập vào một chuỗi kí tự, sau đó in ra chuỗi đó
        Scanner sc = new Scanner(System.in);
        System.out.println("mời bạn nhập một chuỗi chỉ chứa kí tự chữ cái: ");
        String input = sc.nextLine();

        // thực hiện nén chuỗi và đếm số lượng kí tự liên tiếp giống nhau
        // nếu chuỗi sau khi nén có độ dài bằng độ dài chuỗi gốc thì in ra chuỗi ban đầu
        StringBuffer compressed = new StringBuffer();
        int count = 1;
        for (int i = 1; i < input.length(); i++) {
            // sử dụng charAt để lấy vị trí kí tự tại i
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(input.charAt(i - 1));
                if (count > 1) {
                    compressed.append(count); //
                }
                count = 1; // lặp lại đến khi gặp kí tự khác nhau
            }
        }
        // thực hiện in ra kí tự cuối cùng và số lượng của nó nếu có
        compressed.append(input.charAt(input.length() - 1));
        if (count > 1) {
            compressed.append(count);
        }
        String compressedString = compressed.toString(); //
        if (compressedString.length() == input.length()) {
            System.out.println("chuỗi sau khi nén có độ dài bằng độ dài chuỗi gốc, chuỗi ban đầu là: " + input);
        } else {
            System.out.println("chuỗi sau khi nén là: " + compressedString);
        }




        sc.close();
    }
}
