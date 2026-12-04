package Bab11_MultiForm.praktikum1;

public class DemoHash {
    static void main(String[] args) {
        String kataSandi = args.length == 0 ? "admin123" : String.join(" ", args);
        System.out.println(PasswordUtil.sha256(kataSandi));
    }
}
