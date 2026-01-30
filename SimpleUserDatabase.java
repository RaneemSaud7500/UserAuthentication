/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ranee
 */
import java.util.HashMap;
import java.util.Scanner;

public class SimpleUserDatabase {

    private HashMap<String, String> users = new HashMap<>();

    // دالة لإضافة مستخدم جديد
    public void addUser(String username, String password) {
        if (users.containsKey(username)) {
            System.out.println("هذا المستخدم موجود بالفعل!");
        } else {
            users.put(username, password);
            System.out.println("تمت إضافة المستخدم بنجاح.");
        }
    }

    // دالة للتحقق من صحة بيانات المستخدم
    public boolean authenticateUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public static void main(String[] args) {
        SimpleUserDatabase db = new SimpleUserDatabase();
        Scanner scanner = new Scanner(System.in);

        // إضافة بعض المستخدمين للاختبار
        db.addUser("user1", "password1");
        db.addUser("user2", "password2");

        // التحقق من تسجيل الدخول
        System.out.print("أدخل اسم المستخدم: ");
        String username = scanner.nextLine();
        
        System.out.print("أدخل كلمة المرور: ");
        String password = scanner.nextLine();

        if (db.authenticateUser(username, password)) {
            System.out.println("تم تسجيل الدخول بنجاح!");
        } else {
            System.out.println("اسم المستخدم أو كلمة المرور غير صحيحة.");
        }
        
        scanner.close();
    }
}