//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyStack stack = new MyStack();
        System.out.println("--- Stack Exercise ---");
        stack.printList();
        System.out.println();

        // 1. Adım: Eleman Ekleme (Push) Testi (Tek ve Çift Boyutlar)
        System.out.println("--- 1. PUSH  ---");
        stack.push(10); // Boyut 1. Middle: 10
        stack.printList();
        stack.push(20); // Boyut 2. Middle: 10
        stack.printList();
        stack.push(30); // Boyut 3. Middle: 20 (middle.prev)
        stack.printList();
        stack.push(40); // Boyut 4. Middle: 20
        stack.printList();
        stack.push(50); // Boyut 5. Middle: 30 (middle.prev)
        stack.printList();
        System.out.println();

        System.out.println("--- 2. DELETE MIDDLE İşlemleri ---");
        int deleted = stack.deleteMiddle(); // Boyut 5'ten 4'e düşer. Middle 30'du, yeni Middle 20 olur (middle.prev)
        System.out.println("Silinen Orta Eleman: " + deleted);
        stack.printList();

        deleted = stack.deleteMiddle(); // Boyut 4'ten 3'e düşer. Middle 20'ydi, yeni Middle 40 olur (middle.next)
        System.out.println("Silinen Orta Eleman: " + deleted);
        stack.printList();

        deleted = stack.deleteMiddle(); // Boyut 3'ten 2'ye düşer. Middle 40'tı, yeni Middle 10 olur (middle.next)
        System.out.println("Silinen Orta Eleman: " + deleted);
        stack.printList();
        System.out.println();
        // 3. Adım: Eleman Çıkarma (Pop) Testi
        System.out.println("--- 2. POP  ---");
        int popped = stack.pop(); // Boyut 2'den 1'e düşer. Middle 10'du, boyut tek kaldığı için Middle değişmez.
        System.out.println("Deleted Node (Pop): " + popped);
        stack.printList();
                /*popped = stack.pop(); // Boyut 1'den 0'a düşer. Middle null olur.
                System.out.println("Çıkarılan Eleman (Pop): " + popped);
                stack.printList();*/

        System.out.println("--- 3. DELETE MIDDLE  ---");
        deleted = stack.deleteMiddle(); // Boyut 5'ten 4'e düşer. Middle 30'du, yeni Middle 20 olur (middle.prev)
        System.out.println("Deleted Middle Element: " + deleted);
        stack.printList();


    }
}