package P500;
import java.util.Scanner;

import java.util.Scanner;

public class Labmidproject {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== LINEAR DATA STRUCTURES MENU ===");
            System.out.println("1. Array");
            System.out.println("2. Linked List");
            System.out.println("3. Stack");
            System.out.println("4. Queue");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> arrayMenu();
                case 2 -> linkedListMenu();
                case 3 -> stackMenu();
                case 4 -> queueMenu();
                case 5 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // ========================= ARRAY =========================
    static void arrayMenu() {
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int count = 0;

        // Take array elements from user
        System.out.println("Enter " + size + " elements for the array:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
            count++;
        }
        System.out.println("Array initialized with " + size + " elements!");

        int choice;
        do {
            System.out.println("\n--- ARRAY MENU ---");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Display/Traversal");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    if (count == size) {
                        System.out.println("Array full!");
                        break;
                    }
                    System.out.println("1. Insert at Start\n2. Insert at End\n3. Insert at Any Position");
                    int ch = sc.nextInt();
                    System.out.print("Enter element: ");
                    int val = sc.nextInt();

                    if (ch == 1) {
                        for (int i = count; i > 0; i--) arr[i] = arr[i - 1];
                        arr[0] = val;
                        count++;
                    } else if (ch == 2) {
                        arr[count++] = val;
                    } else if (ch == 3) {
                        System.out.print("Enter position (0 to " + count + "): ");
                        int pos = sc.nextInt();
                        if (pos < 0 || pos > count) System.out.println("Invalid position!");
                        else {
                            for (int i = count; i > pos; i--) arr[i] = arr[i - 1];
                            arr[pos] = val;
                            count++;
                        }
                    }
                    System.out.println("Element inserted!");
                }
                case 2 -> {
                    if (count == 0) {
                        System.out.println("Array empty!");
                        break;
                    }
                    System.out.println("1. Delete from Start\n2. Delete from End\n3. Delete from Any Position");
                    int ch = sc.nextInt();
                    if (ch == 1) {
                        for (int i = 0; i < count - 1; i++) arr[i] = arr[i + 1];
                        count--;
                    } else if (ch == 2) count--;
                    else if (ch == 3) {
                        System.out.print("Enter position (0 to " + (count - 1) + "): ");
                        int pos = sc.nextInt();
                        if (pos < 0 || pos >= count) System.out.println("Invalid position!");
                        else {
                            for (int i = pos; i < count - 1; i++) arr[i] = arr[i + 1];
                            count--;
                        }
                    }
                    System.out.println("Element deleted!");
                }
                case 3 -> {
                    System.out.print("Enter element to search: ");
                    int val = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (arr[i] == val) {
                            System.out.println("Element found at index " + i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Element not found!");
                }
                case 4 -> {
                    System.out.print("Array elements: ");
                    for (int i = 0; i < count; i++) System.out.print(arr[i] + " ");
                    System.out.println();
                }
            }
        } while (choice != 5);
    }

    // ========================= LINKED LIST =========================
    static void linkedListMenu() {
        int choice;
        do {
            System.out.println("\n--- LINKED LIST MENU ---");
            System.out.println("1. Singly Linked List");
            System.out.println("2. Doubly Linked List");
            System.out.println("3. Circular Linked List");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> singlyLinkedListMenu();
                case 2 -> doublyLinkedListMenu();
                case 3 -> circularLinkedListMenu();
            }
        } while (choice != 4);
    }

    // --------- Singly Linked List ---------
    static class Node { int data; Node next; Node(int d){data=d;} }
    static Node shead = null;
    static int sllSize = 0;

    static void singlyLinkedListMenu() {
        System.out.print("Enter number of nodes for Singly Linked List: ");
        sllSize = sc.nextInt();
        
        // Take linked list elements from user
        if (sllSize > 0) {
            System.out.println("Enter " + sllSize + " elements for the Singly Linked List:");
            for (int i = 0; i < sllSize; i++) {
                System.out.print("Element " + (i + 1) + ": ");
                int val = sc.nextInt();
                Node newNode = new Node(val);
                
                if (shead == null) {
                    shead = newNode;
                } else {
                    Node temp = shead;
                    while (temp.next != null) temp = temp.next;
                    temp.next = newNode;
                }
            }
            System.out.println("Singly Linked List initialized with " + sllSize + " nodes!");
        }

        int choice;
        do {
            System.out.println("\n--- SINGLY LINKED LIST ---");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Display/Traversal");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> insertSingly();
                case 2 -> deleteSingly();
                case 3 -> searchSingly();
                case 4 -> displaySingly();
            }
        } while (choice != 5);
    }

    static void insertSingly() {
        System.out.println("1. At Start\n2. At End\n3. At Any Position");
        int ch = sc.nextInt();
        System.out.print("Enter value: ");
        int val = sc.nextInt();
        Node newNode = new Node(val);

        if (ch == 1) {
            newNode.next = shead;
            shead = newNode;
        } else if (ch == 2) {
            if (shead == null) shead = newNode;
            else {
                Node temp = shead;
                while(temp.next != null) temp = temp.next;
                temp.next = newNode;
            }
        } else if (ch == 3) {
            System.out.print("Enter position: ");
            int pos = sc.nextInt();
            if (pos == 0) {
                newNode.next = shead;
                shead = newNode;
            } else {
                Node temp = shead;
                for (int i=0; temp!=null && i<pos-1; i++) temp = temp.next;
                if(temp==null) System.out.println("Invalid position!");
                else { newNode.next = temp.next; temp.next=newNode; }
            }
        }
        sllSize++;
        System.out.println("Node inserted!");
    }

    static void deleteSingly() {
        if (shead==null) { System.out.println("List empty!"); return; }
        System.out.println("1. From Start\n2. From End\n3. From Any Position");
        int ch = sc.nextInt();
        if (ch==1) shead = shead.next;
        else if (ch==2) {
            if (shead.next==null) shead=null;
            else {
                Node temp=shead;
                while(temp.next.next!=null) temp=temp.next;
                temp.next=null;
            }
        } else if (ch==3) {
            System.out.print("Enter position: "); int pos=sc.nextInt();
            if(pos==0) shead=shead.next;
            else {
                Node temp=shead;
                for(int i=0; temp!=null && i<pos-1; i++) temp=temp.next;
                if(temp==null || temp.next==null) System.out.println("Invalid position!");
                else temp.next=temp.next.next;
            }
        }
        sllSize--;
        System.out.println("Node deleted!");
    }

    static void searchSingly() {
        System.out.print("Enter value to search: "); int val=sc.nextInt();
        Node temp=shead; int idx=0;
        while(temp!=null) {
            if(temp.data==val){ System.out.println("Found at position "+idx); return;}
            temp=temp.next; idx++;
        }
        System.out.println("Not found!");
    }

    static void displaySingly() {
        Node temp=shead;
        System.out.print("Singly Linked List: ");
        while(temp!=null){ System.out.print(temp.data+" -> "); temp=temp.next; }
        System.out.println("NULL");
    }

    // --------- Doubly Linked List ---------
    static class DNode { int data; DNode prev,next; DNode(int d){data=d;} }
    static DNode dhead=null;
    static int dllSize = 0;

    static void doublyLinkedListMenu() {
        System.out.print("Enter number of nodes for Doubly Linked List: ");
        dllSize = sc.nextInt();
        
        // Take doubly linked list elements from user
        if (dllSize > 0) {
            System.out.println("Enter " + dllSize + " elements for the Doubly Linked List:");
            for (int i = 0; i < dllSize; i++) {
                System.out.print("Element " + (i + 1) + ": ");
                int val = sc.nextInt();
                DNode newNode = new DNode(val);
                
                if (dhead == null) {
                    dhead = newNode;
                } else {
                    DNode temp = dhead;
                    while (temp.next != null) temp = temp.next;
                    temp.next = newNode;
                    newNode.prev = temp;
                }
            }
            System.out.println("Doubly Linked List initialized with " + dllSize + " nodes!");
        }

        int choice;
        do {
            System.out.println("\n--- DOUBLY LINKED LIST ---");
            System.out.println("1. Insert\n2. Delete\n3. Search\n4. Display/Traversal\n5. Back");
            choice=sc.nextInt();
            switch(choice){
                case 1->insertDoubly();
                case 2->deleteDoubly();
                case 3->searchDoubly();
                case 4->displayDoubly();
            }
        } while(choice!=5);
    }

    static void insertDoubly() {
        System.out.println("1. At Start\n2. At End\n3. At Any Position");
        int ch=sc.nextInt();
        System.out.print("Enter value: "); int val=sc.nextInt();
        DNode newNode=new DNode(val);
        if(ch==1){
            newNode.next=dhead;
            if(dhead!=null) dhead.prev=newNode;
            dhead=newNode;
        } else if(ch==2){
            if(dhead==null)dhead=newNode;
            else{
                DNode temp=dhead;
                while(temp.next!=null) temp=temp.next;
                temp.next=newNode;
                newNode.prev=temp;
            }
        } else{
            System.out.print("Enter position: "); int pos=sc.nextInt();
            if(pos==0){
                newNode.next=dhead;
                if(dhead!=null)dhead.prev=newNode;
                dhead=newNode;
            } else{
                DNode temp=dhead;
                for(int i=0; temp!=null && i<pos-1; i++) temp=temp.next;
                if(temp==null) System.out.println("Invalid position!");
                else{
                    newNode.next=temp.next;
                    if(temp.next!=null) temp.next.prev=newNode;
                    temp.next=newNode;
                    newNode.prev=temp;
                }
            }
        }
        dllSize++;
        System.out.println("Node inserted!");
    }

    static void deleteDoubly() {
        if(dhead==null){System.out.println("List empty!"); return;}
        System.out.println("1. From Start\n2. From End\n3. From Any Position"); int ch=sc.nextInt();
        if(ch==1) dhead=dhead.next;
        else if(ch==2){
            DNode temp=dhead;
            while(temp.next!=null) temp=temp.next;
            if(temp.prev!=null) temp.prev.next=null; else dhead=null;
        } else{
            System.out.print("Enter position: "); int pos=sc.nextInt();
            DNode temp=dhead;
            for(int i=0; temp!=null && i<pos; i++) temp=temp.next;
            if(temp==null) System.out.println("Invalid position!");
            else{
                if(temp.prev!=null) temp.prev.next=temp.next;
                if(temp.next!=null) temp.next.prev=temp.prev;
            }
        }
        dllSize--;
        System.out.println("Node deleted!");
    }

    static void searchDoubly() {
        System.out.print("Enter value to search: "); int val=sc.nextInt();
        DNode temp=dhead; int idx=0;
        while(temp!=null){
            if(temp.data==val){ System.out.println("Found at position "+idx); return; }
            temp=temp.next; idx++;
        }
        System.out.println("Not found!");
    }

    static void displayDoubly() {
        DNode temp=dhead;
        System.out.print("Doubly Linked List: ");
        while(temp!=null){ System.out.print(temp.data+" <-> "); temp=temp.next; }
        System.out.println("NULL");
    }

    // --------- Circular Linked List ---------
    static Node chead=null;
    static int cllSize = 0;

    static void circularLinkedListMenu(){
        System.out.print("Enter number of nodes for Circular Linked List: ");
        cllSize = sc.nextInt();
        
        // Take circular linked list elements from user
        if (cllSize > 0) {
            System.out.println("Enter " + cllSize + " elements for the Circular Linked List:");
            for (int i = 0; i < cllSize; i++) {
                System.out.print("Element " + (i + 1) + ": ");
                int val = sc.nextInt();
                Node newNode = new Node(val);
                
                if (chead == null) {
                    chead = newNode;
                    chead.next = chead;
                } else {
                    Node temp = chead;
                    while (temp.next != chead) temp = temp.next;
                    temp.next = newNode;
                    newNode.next = chead;
                }
            }
            System.out.println("Circular Linked List initialized with " + cllSize + " nodes!");
        }

        int choice;
        do{
            System.out.println("\n--- CIRCULAR LINKED LIST ---");
            System.out.println("1. Insert\n2. Delete\n3. Search\n4. Display/Traversal\n5. Back");
            choice=sc.nextInt();
            switch(choice){
                case 1->insertCircular();
                case 2->deleteCircular();
                case 3->searchCircular();
                case 4->displayCircular();
            }
        }while(choice!=5);
    }

    static void insertCircular(){
        System.out.println("1. At Start\n2. At End\n3. At Any Position");
        int ch=sc.nextInt();
        System.out.print("Enter value: "); int val=sc.nextInt();
        Node newNode=new Node(val);
        if(chead==null){ chead=newNode; chead.next=chead; }
        else if(ch==1){
            Node temp=chead;
            while(temp.next!=chead) temp=temp.next;
            newNode.next=chead;
            temp.next=newNode;
            chead=newNode;
        } else if(ch==2){
            Node temp=chead;
            while(temp.next!=chead) temp=temp.next;
            temp.next=newNode;
            newNode.next=chead;
        } else{
            System.out.print("Enter position: "); int pos=sc.nextInt();
            Node temp=chead;
            for(int i=0; i<pos-1 && temp.next!=chead;i++) temp=temp.next;
            newNode.next=temp.next;
            temp.next=newNode;
        }
        cllSize++;
        System.out.println("Node inserted!");
    }

    static void deleteCircular(){
        if(chead==null){System.out.println("List empty!"); return;}
        System.out.println("1. From Start\n2. From End\n3. From Any Position"); int ch=sc.nextInt();
        if(ch==1){
            Node temp=chead;
            while(temp.next!=chead) temp=temp.next;
            temp.next=chead.next;
            chead=chead.next;
        } else if(ch==2){
            Node temp=chead;
            while(temp.next.next!=chead) temp=temp.next;
            temp.next=chead;
        } else{
            System.out.print("Enter position: "); int pos=sc.nextInt();
            Node temp=chead;
            for(int i=0; i<pos-1 && temp.next!=chead;i++) temp=temp.next;
            temp.next=temp.next.next;
        }
        cllSize--;
        System.out.println("Node deleted!");
    }

    static void searchCircular(){
        if(chead==null){System.out.println("List empty!"); return;}
        System.out.print("Enter value to search: "); int val=sc.nextInt();
        Node temp=chead; int idx=0;
        do{
            if(temp.data==val){ System.out.println("Found at position "+idx); return;}
            temp=temp.next; idx++;
        } while(temp!=chead);
        System.out.println("Not found!");
    }

    static void displayCircular(){
        if(chead==null){System.out.println("List empty!"); return;}
        Node temp=chead;
        System.out.print("Circular Linked List: ");
        do{ System.out.print(temp.data+" -> "); temp=temp.next; } while(temp!=chead);
        System.out.println("(back to head)");
    }

    // ========================= STACK =========================
    static int stack[]; static int top=-1; static int stackSize;
    static void stackMenu(){
        System.out.print("Enter stack size: "); stackSize=sc.nextInt();
        stack=new int[stackSize];
        
        // Take stack elements from user
        System.out.println("Enter " + stackSize + " elements for the stack:");
        for (int i = 0; i < stackSize; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            int val = sc.nextInt();
            stack[++top] = val;
        }
        System.out.println("Stack initialized with " + stackSize + " elements!");

        int choice;
        do{
            System.out.println("\n--- STACK MENU ---");
            System.out.println("1. Push\n2. Pop\n3. Peek\n4. Display/Traversal\n5. Back");
            choice=sc.nextInt();
            switch(choice){
                case 1-> pushStack();
                case 2-> popStack();
                case 3-> peekStack();
                case 4-> displayStack();
            }
        }while(choice!=5);
    }
    
    static void pushStack(){
        if(top==stackSize-1){System.out.println("Stack Overflow!"); return;}
        System.out.print("Enter element: "); int val=sc.nextInt();
        stack[++top]=val; System.out.println("Pushed!");
    }
    
    static void popStack(){
        if(top==-1){System.out.println("Stack Underflow!"); return;}
        System.out.println("Popped: "+stack[top--]);
    }
    
    static void peekStack(){
        if(top==-1){System.out.println("Stack empty!"); return;}
        System.out.println("Top element: "+stack[top]);
    }
    
    static void displayStack(){
        if(top==-1){System.out.println("Stack empty!"); return;}
        System.out.print("Stack elements: ");
        for(int i=0;i<=top;i++) System.out.print(stack[i]+" ");
        System.out.println();
    }

    // ========================= QUEUE =========================
    static int queue[]; static int front=-1,rear=-1,queueSize;
    static void queueMenu(){
        System.out.print("Enter queue size: "); queueSize=sc.nextInt();
        queue=new int[queueSize];
        
        // Take queue elements from user
        System.out.println("Enter " + queueSize + " elements for the queue:");
        for (int i = 0; i < queueSize; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            int val = sc.nextInt();
            if (front == -1) front = 0;
            queue[++rear] = val;
        }
        System.out.println("Queue initialized with " + queueSize + " elements!");

        int choice;
        do{
            System.out.println("\n--- QUEUE MENU ---");
            System.out.println("1. Enqueue\n2. Dequeue\n3. Peek\n4. Display/Traversal\n5. Back");
            choice=sc.nextInt();
            switch(choice){
                case 1-> enqueue();
                case 2-> dequeue();
                case 3-> peekQueue();
                case 4-> displayQueue();
            }
        }while(choice!=5);
    }
    
    static void enqueue(){
        if(rear==queueSize-1){System.out.println("Queue Overflow!"); return;}
        System.out.print("Enter element: "); int val=sc.nextInt();
        if(front==-1) front=0;
        queue[++rear]=val; System.out.println("Enqueued!");
    }
    
    static void dequeue(){
        if(front==-1 || front>rear){System.out.println("Queue Underflow!"); return;}
        System.out.println("Dequeued: "+queue[front++]);
        if(front>rear) front=rear=-1;
    }
    
    static void peekQueue(){
        if(front==-1 || front>rear){System.out.println("Queue empty!"); return;}
        System.out.println("Front element: "+queue[front]);
    }
    
    static void displayQueue(){
        if(front==-1 || front>rear){System.out.println("Queue empty!"); return;}
        System.out.print("Queue elements: ");
        for(int i=front;i<=rear;i++) System.out.print(queue[i]+" ");
        System.out.println();
    }
}