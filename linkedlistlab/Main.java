/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedlistlab;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== Singly Linked List Test =====");
        SinglyLinkedList sll = new SinglyLinkedList();

        sll.insertAtHead(10);
        sll.insertAtTail(20);
        sll.insertAtTail(30);
        sll.insertAtTail(40);

        System.out.print("Singly Linked List (Forward): ");
        sll.traverseForward();

        sll.deleteByValue(30);
        System.out.print("After deleting 30: ");
        sll.traverseForward();

        System.out.println("\n===== Doubly Linked List Test =====");
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insertAtTail(100);
        dll.insertAtTail(200);
        dll.insertAtTail(300);
        dll.insertAtTail(400);

        System.out.print("Doubly Linked List (Forward): ");
        dll.traverseForward();

        System.out.print("Doubly Linked List (Backward): ");
        dll.traverseBackward();
    }
}
