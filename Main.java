package DSA;

import java.util.*;

// ============================================================
// DISASTER MANAGEMENT & SOS RESPONSE SYSTEM
// ============================================================

class SOS {
    int id;
    String name;
    String contact;
    String familyContact;
    String emergencyContact;
    String disasterType;
    String location;
    int priority;

    SOS(int id, String name, String contact,
        String familyContact, String emergencyContact,
        String disasterType, String location, int priority) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.familyContact = familyContact;
        this.emergencyContact = emergencyContact;
        this.disasterType = disasterType;
        this.location = location;
        this.priority = priority;
    }

    public String toString() {
        return "[ID:" + id + " | " + name + " | " + disasterType + " | Priority:" + priority + "]";
    }
}

// CO1 - Searching and Sorting
class CO1_SearchingAndSorting {

    static int linearSearch(SOS[] arr, int targetId) {
        for (int i = 0; i < arr.length; i++)
            if (arr[i].id == targetId) return i;
        return -1;
    }

    static int binarySearch(SOS[] arr, int targetId) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid].id == targetId)      return mid;
            else if (arr[mid].id < targetId)  low = mid + 1;
            else                              high = mid - 1;
        }
        return -1;
    }

    static void bubbleSort(SOS[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j].priority > arr[j + 1].priority) {
                    SOS temp = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = temp;
                }
    }

    static void insertionSort(SOS[] arr) {
        for (int i = 1; i < arr.length; i++) {
            SOS key = arr[i]; int j = i - 1;
            while (j >= 0 && arr[j].id > key.id) { arr[j + 1] = arr[j]; j--; }
            arr[j + 1] = key;
        }
    }

    static void selectionSort(SOS[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j].name.compareTo(arr[minIdx].name) < 0) minIdx = j;
            SOS temp = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = temp;
        }
    }

    static void mergeSort(SOS[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(SOS[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        SOS[] L = new SOS[n1], R = new SOS[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2)
            arr[k++] = (L[i].priority <= R[j].priority) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void quickSort(SOS[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(SOS[] arr, int low, int high) {
        int pivot = arr[high].priority; int i = low - 1;
        for (int j = low; j < high; j++)
            if (arr[j].priority <= pivot) {
                i++;
                SOS temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        SOS temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
}

// CO2 - Lists
class Node {
    SOS data; Node next; Node prev;
    Node(SOS data) { this.data = data; }
}

class SinglyLinkedList {
    Node head;
    void add(SOS sos) {
        Node newNode = new Node(sos);
        if (head == null) { head = newNode; return; }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
}

class DoublyLinkedList {
    Node head, tail;
    void add(SOS sos) {
        Node newNode = new Node(sos);
        if (head == null) { head = tail = newNode; return; }
        tail.next = newNode; newNode.prev = tail; tail = newNode;
    }
}

class CircularLinkedList {
    Node head;
    void add(SOS sos) {
        Node newNode = new Node(sos);
        if (head == null) { head = newNode; newNode.next = head; return; }
        Node temp = head;
        while (temp.next != head) temp = temp.next;
        temp.next = newNode; newNode.next = head;
    }
}

class PolyNode {
    int coeff, exp; PolyNode next;
    PolyNode(int c, int e) { coeff = c; exp = e; }
}

class PolynomialADT {
    PolyNode head;
    void addTerm(int coeff, int exp) {
        PolyNode newNode = new PolyNode(coeff, exp);
        if (head == null) { head = newNode; return; }
        PolyNode temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
    double evaluate(double x) {
        double result = 0;
        PolyNode temp = head;
        while (temp != null) { result += temp.coeff * Math.pow(x, temp.exp); temp = temp.next; }
        return result;
    }
}

// CO3 - Stacks and Queues
class StackLL {
    Node top;
    void push(SOS sos) { Node n = new Node(sos); n.next = top; top = n; }
    SOS pop() { if (top == null) return null; SOS s = top.data; top = top.next; return s; }
    SOS peek() { return (top != null) ? top.data : null; }
}

class QueueLL {
    Node front, rear;
    void enqueue(SOS sos) {
        Node n = new Node(sos);
        if (rear != null) rear.next = n;
        rear = n;
        if (front == null) front = rear;
    }
    SOS dequeue() {
        if (front == null) return null;
        SOS s = front.data; front = front.next;
        if (front == null) rear = null;
        return s;
    }
}

class CircularQueue {
    SOS[] arr; int front, rear, size, capacity;
    CircularQueue(int cap) { capacity = cap; arr = new SOS[cap]; front = rear = -1; size = 0; }
    void enqueue(SOS sos) {
        if (size == capacity) return;
        rear = (rear + 1) % capacity; arr[rear] = sos;
        if (front == -1) front = rear; size++;
    }
    SOS dequeue() {
        if (size == 0) return null;
        SOS s = arr[front]; front = (front + 1) % capacity; size--; return s;
    }
}

class Deque {
    LinkedList<SOS> deque = new LinkedList<>();
    void addFront(SOS s) { deque.addFirst(s); }
    void addRear(SOS s)  { deque.addLast(s); }
    SOS removeFront()    { return deque.pollFirst(); }
    SOS removeRear()     { return deque.pollLast(); }
}

class BalancingSymbols {
    static boolean isBalanced(String expr) {
        Stack<Character> stack = new Stack<>();
        for (char c : expr.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') stack.push(c);
            else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) return false;
            }
        }
        return stack.isEmpty();
    }
}

class InfixToPostfix {
    static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        if (op == '^') return 3;
        return 0;
    }
    static String convert(String infix) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for (char c : infix.toCharArray()) {
            if (Character.isLetterOrDigit(c)) result.append(c);
            else if (c == '(') stack.push(c);
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') result.append(stack.pop());
                if (!stack.isEmpty()) stack.pop();
            } else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) result.append(stack.pop());
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) result.append(stack.pop());
        return result.toString();
    }
}

// CO4 - Hashing and Trees (Priority Queues)
class PriorityQueueHeap {
    PriorityQueue<SOS> maxHeap = new PriorityQueue<>((a, b) -> b.priority - a.priority);
    void insert(SOS sos) { maxHeap.add(sos); }
    SOS extractMax()     { return maxHeap.poll(); }
}

class SeparateChaining {
    static final int SIZE = 10;
    LinkedList<SOS>[] table = new LinkedList[SIZE];
    SeparateChaining() { for (int i = 0; i < SIZE; i++) table[i] = new LinkedList<>(); }
    int hash(int id) { return id % SIZE; }
    void insert(SOS sos) { table[hash(sos.id)].add(sos); }
    SOS search(int id) {
        for (SOS s : table[hash(id)]) if (s.id == id) return s;
        return null;
    }
}

class OpenAddressing {
    static final int SIZE = 10;
    SOS[] table = new SOS[SIZE];
    int hash(int id) { return id % SIZE; }
    void insert(SOS sos) {
        int index = hash(sos.id), start = index;
        while (table[index] != null) { index = (index + 1) % SIZE; if (index == start) return; }
        table[index] = sos;
    }
    SOS search(int id) {
        int index = hash(id), start = index;
        while (table[index] != null) {
            if (table[index].id == id) return table[index];
            index = (index + 1) % SIZE; if (index == start) break;
        }
        return null;
    }
}

class RehashingTable {
    int capacity; SOS[] table; int count = 0;
    RehashingTable(int cap) { capacity = cap; table = new SOS[cap]; }
    int hash(int id) { return id % capacity; }
    double loadFactor() { return (double) count / capacity; }
    void insert(SOS sos) {
        if (loadFactor() > 0.7) rehash();
        int index = hash(sos.id);
        while (table[index] != null) index = (index + 1) % capacity;
        table[index] = sos; count++;
    }
    void rehash() {
        SOS[] old = table; capacity *= 2; table = new SOS[capacity]; count = 0;
        for (SOS s : old) if (s != null) insert(s);
    }
}

class ExtendibleHashing {
    static final int BUCKET_SIZE = 2;
    int globalDepth = 1;
    List<List<SOS>> directory = new ArrayList<>();
    ExtendibleHashing() { directory.add(new ArrayList<>()); directory.add(new ArrayList<>()); }
    int hash(int id) { return id & ((1 << globalDepth) - 1); }
    void insert(SOS sos) {
        int index = hash(sos.id);
        List<SOS> bucket = directory.get(index);
        if (bucket.size() < BUCKET_SIZE) bucket.add(sos);
        else split(index, sos);
    }
    void split(int index, SOS newSos) {
        globalDepth++;
        int newSize = 1 << globalDepth;
        List<List<SOS>> newDir = new ArrayList<>();
        for (int i = 0; i < newSize; i++) newDir.add(new ArrayList<>());
        for (List<SOS> bucket : directory)
            for (SOS s : bucket) newDir.get(s.id & (newSize - 1)).add(s);
        newDir.get(newSos.id & (newSize - 1)).add(newSos);
        directory = newDir;
    }
}

class HashMapLookup {
    HashMap<Integer, SOS> map = new HashMap<>();
    void insert(SOS sos) { map.put(sos.id, sos); }
    SOS lookup(int id)   { return map.getOrDefault(id, null); }
}

// ============================================================
// MAIN
// ============================================================
public class Main {

    static int idCounter = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // ── USER INPUT ──
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Family Contact Number: ");
        String familyContact = sc.nextLine();

        System.out.print("Enter Your Location: ");
        String location = sc.nextLine();

        System.out.println("Select Emergency Contact:");
        System.out.println("1. Police       - 100");
        System.out.println("2. Ambulance    - 108");
        System.out.println("3. Fire         - 101");
        System.out.println("4. Disaster Control - 112");
        int eChoice = sc.nextInt(); sc.nextLine();

        String emergency;
        if      (eChoice == 1) emergency = "100 (Police)";
        else if (eChoice == 2) emergency = "108 (Ambulance)";
        else if (eChoice == 3) emergency = "101 (Fire)";
        else                   emergency = "112 (Disaster Control)";

        System.out.println("Select Disaster Type:");
        System.out.println("1. Flood");
        System.out.println("2. Fire");
        System.out.println("3. Earthquake");
        int dChoice = sc.nextInt(); sc.nextLine();

        String disaster; int priority;
        if      (dChoice == 1) { disaster = "Flood";      priority = 2; }
        else if (dChoice == 2) { disaster = "Fire";       priority = 3; }
        else                   { disaster = "Earthquake"; priority = 5; }

        SOS sos = new SOS(idCounter++, name, contact,
                          familyContact, emergency, disaster, location, priority);

        SOS s2 = new SOS(idCounter++, "Arjun", "9111111111", "9222222222", "108 (Ambulance)", "Flood",      "Chennai",   2);
        SOS s3 = new SOS(idCounter++, "Priya", "9333333333", "9444444444", "101 (Fire)",      "Fire",       "Bangalore", 3);
        SOS[] sosArray = { sos, s2, s3 };

        // CO1 - Searching and Sorting
        CO1_SearchingAndSorting.bubbleSort(sosArray);
        CO1_SearchingAndSorting.insertionSort(sosArray);
        CO1_SearchingAndSorting.selectionSort(sosArray);
        CO1_SearchingAndSorting.mergeSort(sosArray, 0, sosArray.length - 1);
        CO1_SearchingAndSorting.quickSort(sosArray, 0, sosArray.length - 1);
        CO1_SearchingAndSorting.linearSearch(sosArray, 1);
        CO1_SearchingAndSorting.insertionSort(sosArray);
        CO1_SearchingAndSorting.binarySearch(sosArray, 2);

        // CO2 - Lists
        SinglyLinkedList sll = new SinglyLinkedList();
        DoublyLinkedList dll = new DoublyLinkedList();
        CircularLinkedList cll = new CircularLinkedList();
        for (SOS s : sosArray) { sll.add(s); dll.add(s); cll.add(s); }
        PolynomialADT poly = new PolynomialADT();
        poly.addTerm(5, 2); poly.addTerm(3, 1); poly.addTerm(2, 0);
        poly.evaluate(3);

        // CO3 - Stacks and Queues
        StackLL stack = new StackLL();
        QueueLL queue = new QueueLL();
        CircularQueue cq = new CircularQueue(5);
        Deque dq = new Deque();
        for (SOS s : sosArray) { stack.push(s); queue.enqueue(s); cq.enqueue(s); dq.addRear(s); }
        stack.pop(); queue.dequeue(); cq.dequeue();
        BalancingSymbols.isBalanced("{SOS[Alert(OK)]}");
        InfixToPostfix.convert("A+B*C");

        // CO4 - Hashing and Trees
        PriorityQueueHeap heap = new PriorityQueueHeap();
        SeparateChaining sc1 = new SeparateChaining();
        OpenAddressing oa = new OpenAddressing();
        RehashingTable rht = new RehashingTable(3);
        ExtendibleHashing eh = new ExtendibleHashing();
        HashMapLookup hml = new HashMapLookup();
        for (SOS s : sosArray) {
            heap.insert(s); sc1.insert(s); oa.insert(s);
            rht.insert(s);  eh.insert(s);  hml.insert(s);
        }
        heap.extractMax();
        sc1.search(1);
        oa.search(2);
        hml.lookup(2);

        // ── FINAL SOS ALERT OUTPUT ──
        System.out.println("\n========== 🚨 SOS ALERT 🚨 ==========");
        System.out.println("Name             : " + sos.name);
        System.out.println("Contact          : " + sos.contact);
        System.out.println("Family Contact   : " + sos.familyContact);
        System.out.println("Location         : " + sos.location);
        System.out.println("Disaster Type    : " + sos.disasterType);
        System.out.println("Emergency Contact: " + sos.emergencyContact);
        System.out.println("======================================");
        System.out.println("Alert Sent Successfully to ALL Contacts.");
    }
}
