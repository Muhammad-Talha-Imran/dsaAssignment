class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

}

class linkedList {
    Node head;
    void deleteAll(){
        head = null;
    }
    void deleteVal(int val){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(head.data == val){
            head = head.next;
            return;
        }

        Node temp = head;
          while (temp.next != null && temp.next.data != val) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Value not found");
            return;
        }

        temp.next = temp.next.next;
    }

    void insertAfter(int target, int data){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;

        while(temp != null && temp.data != target){
            temp = temp.next;
        }

        if(temp == null){
            System.out.println("Target not found");
            return;
        }

        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    void insertBefore(int target, int data){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(head.data == target){
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;
        
        while(temp.next != null && temp.next.data != target){
            temp = temp.next;
        }

        if(temp.next == null){
            System.out.println("Target not found");
            return;
        }

        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    void deleteAtPos(int pos){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(pos == 0){
            head = head.next;
            return;
        }

        Node temp;
        temp = head;

        for(int i = 0 ; i < pos - 1 && temp != null ; i++){
            temp = temp.next;
        }

        if(temp == null || temp.next == null){
            System.out.println("Position out of bounds");
            return;
        }

        temp.next = temp.next.next;
    }

void search(int searchh){
    if(head == null){
        System.out.println("List is Empty");
        return;
    }

    boolean isFound = false;
    Node temp = head;
    int pos = 1;

    while (temp != null) {
        if(searchh == temp.data){
            isFound = true;
            break;
        }
        temp = temp.next;
        pos++;
    }

    if(isFound){
        System.out.println("Node Found at Position " + pos);
    }
    else{
        System.out.println("Node not Found");
    }
}

        void length(){
            if(head == null){
                System.out.println(0);
                return;
            }

            int l = 0;
               Node temp = head;
            while (temp != null) {
            l = l+1;
            temp = temp.next;
        }
        System.out.println(l);
        }

     void insertAtPosition(int data, int position) {
        Node newNode = new Node(data);

        if (position == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;

        for (int i = 0; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Position out of bounds");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    void deleteLast(){
     Node temp = head;
     if(head == null){
        System.out.println("List is Empty");
        return;
     }
     if(head.next == null){
        head = null;
        return;
     }
     while(temp.next.next != null){
        temp = temp.next;
     }
        temp.next = null;
    }

    void deleteFirst() {
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        Node temp = head;
        head = temp.next;
    }

    void insertFirst(int data) {
        Node NewNode = new Node(data);
        Node temp = head;
        head = NewNode;
        head.next = temp;
    }

    void insertLast(int data) {
        Node NewNode = new Node(data);
        if (head == null) {
            head = NewNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = NewNode;
    }

    public void display() {
        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
        System.out.println("null");

    }
}

public class SinglyLL {
    public static void main(String[] args) {
        linkedList list = new linkedList();

        list.insertLast(10);
        list.insertLast(11);
        list.insertLast(12);

        list.insertAfter(11,50);
        list.insertBefore(10,5);

        list.display();
    }
}