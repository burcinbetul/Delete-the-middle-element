public class MyStack {
    public Node head;
    public Node middle;
    public int size;

    public MyStack(){
        head = null;
        middle = null;
        size = 0;
    }
    public void push(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
        if(size == 1){
            middle = newNode;
        }
        else if (size % 2 != 0) {
            middle = middle.prev;
        }
    }
    public int pop(){
        if(size == 0) return -1;
        int value = head.data;
        head = head.next;
        if(head != null){
            head.prev = null;
            size--;
        }
        if(size % 2 == 0 && middle != null){
            middle = middle.next;
        }
        return value;
    }
    public int deleteMiddle(){
        if(size == 0){
            System.out.println("ERROR: STACK EMPTY.");
            return -1;
        }
        int value = middle.data;
        if(middle.prev != null){
            middle.prev.next = middle.next;
        }
        if(middle.next != null){
            middle.next.prev = middle.prev;
        }
        size--;
        if(size % 2 == 0){
            middle = middle.next;
        }
        else{
            middle = middle.prev;
        }
        return value;
    }
    public void printList(){
        Node temp = head;
        System.out.println("Stack, Size: " + size + "): ");
        if(temp == null){
            System.out.println("[EMPTY]");
            return;
        }
        while(temp != null){
            System.out.println(temp.data);
            if(temp == middle){
                System.out.println("(Middle)");
                return;
            }
            temp = temp.next;
        }
        System.out.println();
    }
}
