class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class DoublyLinkedList {

    Node head;

    void deleteAll(){
        head = null;
    }

    void insertFirst(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    void insertLast(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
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
        newNode.prev = temp;

        if(temp.next != null){
            temp.next.prev = newNode;
        }

        temp.next = newNode;
    }

    void insertBefore(int target, int data){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(head.data == target){
            insertFirst(data);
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

        newNode.prev = temp.prev;
        newNode.next = temp;

        temp.prev.next = newNode;
        temp.prev = newNode;
    }

    void insertAtPosition(int data, int pos){

        if(pos == 0){
            insertFirst(data);
            return;
        }

        Node temp = head;

        for(int i = 0 ; i < pos-1 && temp != null ; i++){
            temp = temp.next;
        }

        if(temp == null){
            System.out.println("Position out of bounds");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        newNode.prev = temp;

        if(temp.next != null){
            temp.next.prev = newNode;
        }

        temp.next = newNode;
    }

    void deleteFirst(){

        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(head.next == null){
            head = null;
            return;
        }

        head = head.next;
        head.prev = null;
    }

    void deleteLast(){

        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(head.next == null){
            head = null;
            return;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.prev.next = null;
    }

    void deleteVal(int val){

        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;

        while(temp != null && temp.data != val){
            temp = temp.next;
        }

        if(temp == null){
            System.out.println("Value not found");
            return;
        }

        if(temp == head){
            deleteFirst();
            return;
        }

        if(temp.next == null){
            deleteLast();
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }

    void deleteAtPos(int pos){

        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        if(pos == 0){
            deleteFirst();
            return;
        }

        Node temp = head;

        for(int i = 0 ; i < pos && temp != null ; i++){
            temp = temp.next;
        }

        if(temp == null){
            System.out.println("Position out of bounds");
            return;
        }

        if(temp.next == null){
            deleteLast();
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }

    void search(int val){

        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;
        int pos = 1;
        boolean found = false;

        while(temp != null){
            if(temp.data == val){
                found = true;
                break;
            }
            temp = temp.next;
            pos++;
        }

        if(found){
            System.out.println("Node Found at Position " + pos);
        }
        else{
            System.out.println("Node not Found");
        }
    }

    void length(){

        int count = 0;
        Node temp = head;

        while(temp != null){
            count++;
            temp = temp.next;
        }

        System.out.println(count);
    }

    void display(){

        if(head == null){
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;

        while(temp != null){
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}

public class DoublyLL {

    public static void main(String[] args) {

        DoublyLinkedList list = new DoublyLinkedList();

        list.insertLast(10);
        list.insertLast(20);
        list.insertLast(30);

        list.insertAfter(20,25);
        list.insertBefore(20,15);

        list.display();

        list.deleteVal(25);
        list.deleteAtPos(1);

        list.display();

        list.length();
        list.search(30);
    }
}