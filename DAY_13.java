import java.util.*;
class Main{
    public static void main (String[] args) {
        HashSet obj=new HashSet();
        obj.add(10);
        obj.add(00);
        obj.add(00);
        obj.add(11);
        System.out.println(obj);
    }
}
1. add()
Adds an element to the HashSet. Duplicate elements are not allowed.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);

2. remove()
Removes the specified element from the HashSet.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.remove(10);

3. contains()
Checks whether the specified element is present in the HashSet. Returns true or false.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.contains(20);

4. size()
Returns the total number of elements present in the HashSet.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);
hs.size();

5. isEmpty()
Checks whether the HashSet is empty. Returns true if empty, otherwise false.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.isEmpty();

6. clear()
Removes all elements from the HashSet.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);
hs.clear();

7. addAll()
Adds all elements from another collection into the HashSet. Duplicate elements are ignored.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);

HashSet<Integer> hs2 = new HashSet<>();
hs2.add(20);
hs2.add(30);

hs.addAll(hs2);

8. removeAll()
Removes all elements that are common between two collections from the HashSet.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);

HashSet<Integer> hs2 = new HashSet<>();
hs2.add(20);
hs2.add(30);

hs.removeAll(hs2);

9. retainAll()
Keeps only the common elements between two collections and removes the remaining elements.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);

HashSet<Integer> hs2 = new HashSet<>();
hs2.add(20);
hs2.add(30);

hs.retainAll(hs2);

10. iterator()
Returns an iterator to traverse the elements present in the HashSet.
HashSet<Integer> hs = new HashSet<>();
hs.add(10);
hs.add(20);
hs.add(30);

Iterator<Integer> it = hs.iterator();
import java.util.*;
class Main{
    public static void main (String[] args) {
        HashSet<Integer> obj=new HashSet();
        obj.add(10);
        obj.add(00);
        obj.add(00);
        obj.add(11);
        System.out.println(obj);
        obj.remove(10);
        System.out.println(obj);
        obj.contains(0);
        System.out.println(obj);
        System.out.println(obj.size());
        System.out.println(obj.isEmpty());
        obj.clear();
        System.out.println(obj);
    }
}
//rsemove all
import java.util.*;
class Main{
    public static void main (String[] args) {
        HashSet<Integer> obj=new HashSet();
        obj.add(10);
        obj.add(9);
        obj.add(8);
        obj.add(7);
        HashSet<Integer> obj1=new HashSet();
        obj1.add(10);
        obj1.add(91);
        obj1.add(81);
        obj1.add(71);
        obj1.removeAll(obj);
        System.out.println(obj1);
    }
}
//retainall
import java.util.*;
class Main{
    public static void main (String[] args) {
        HashSet<Integer> obj=new HashSet();
        obj.add(10);
        obj.add(9);
        obj.add(8);
        obj.add(7);
        HashSet<Integer> obj1=new HashSet();
        obj1.add(10);
        obj1.add(91);
        obj1.add(81);
        obj1.add(71);
        obj.retainAll(obj1);
        System.out.println(obj);
    }
}
import java.util.*;

class Main {
    public static void main(String[] args) {

        HashSet<Integer> hs = new HashSet<>();

        hs.add(10);
        hs.add(20);
        hs.add(30);

        Iterator<Integer> it = hs.iterator();

        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
Common Inbuilt Methods in LinkedHashSet
1. add()
Adds an element to the LinkedHashSet. Duplicate elements are not allowed.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

2. remove()
Removes the specified element from the LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);
lhs.remove(10);

3. contains()
Checks whether the specified element is present in the LinkedHashSet. Returns true or false.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.contains(20);

4. size()
Returns the total number of elements present in the LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);
lhs.size();

5. isEmpty()
Checks whether the LinkedHashSet is empty. Returns true if empty; otherwise, false.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.isEmpty();

6. clear()
Removes all elements from the LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);
lhs.clear();

7. addAll()
Adds all elements from another collection into the LinkedHashSet. Duplicate elements are ignored.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);

LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
lhs2.add(20);
lhs2.add(30);

lhs.addAll(lhs2);

8. removeAll()
Removes all elements from the first LinkedHashSet that are present in the second LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
lhs2.add(20);
lhs2.add(30);

lhs.removeAll(lhs2);

9. retainAll()
Keeps only the common elements between two LinkedHashSets and removes the remaining elements.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
lhs2.add(20);
lhs2.add(30);

lhs.retainAll(lhs2);

10. iterator()
Returns an Iterator object to traverse the elements in the LinkedHashSet one by one.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

Iterator<Integer> it = lhs.iterator();

import java.util.*;

class Main {
    public static void main(String[] args) {

        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();

        // 1. add()
        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        lhs.add(40);
        System.out.println("add(): " + lhs);

        // 2. remove()
        lhs.remove(20);
        System.out.println("remove(): " + lhs);

        // 3. contains()
        System.out.println("contains(): " + lhs.contains(30));

        // 4. size()
        System.out.println("size(): " + lhs.size());

        // 5. isEmpty()
        System.out.println("isEmpty(): " + lhs.isEmpty());

        // 6. clear()
        LinkedHashSet<Integer> temp = new LinkedHashSet<>(lhs);
        temp.clear();
        System.out.println("clear(): " + temp);

        // 7. addAll()
        LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
        lhs2.add(50);
        lhs2.add(60);

        lhs.addAll(lhs2);
        System.out.println("addAll(): " + lhs);

        // 8. removeAll()
        lhs.removeAll(lhs2);
        System.out.println("removeAll(): " + lhs);

        // 9. retainAll()
        LinkedHashSet<Integer> lhs3 = new LinkedHashSet<>();
        lhs3.add(10);
        lhs3.add(30);

        lhs.retainAll(lhs3);
        System.out.println("retainAll(): " + lhs);

        // 10. iterator()
        Iterator<Integer> it = lhs.iterator();

        System.out.println("iterator():");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
import java.util.*;
class Main{
    public static void main (String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(30);
        ts.add(10);
        ts.add(20);
        System.out.println(ts);
        ts.remove(10);
        System.out.println(ts);
        ts.contains(20);
        System.out.println(ts);
        System.out.println(ts.size());
        System.out.println(ts.isEmpty());
        ts.clear();
        System.out.println(ts);
        System.out.println(ts.isEmpty());
    }
}
import java.util.*;
class Main{
    public static void main (String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        TreeSet<Integer> ts1 = new TreeSet<>();
        ts.add(30);
        ts.add(10);
        ts.add(20);
        ts1.add(00);
        ts1.add(11);
        ts1.add(22);
        ts.addAll(ts1);
        System.out.println(ts);
        
    }
}
import java.util.*;
class Main{
    public static void main (String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        TreeSet<Integer> ts1 = new TreeSet<>();
        ts.add(30);
        ts.add(10);
        ts.add(20);
        ts1.add(00);
        ts1.add(11);
        ts1.add(22);
        ts1.removeAll(ts);
        System.out.println(ts1);
        
    }
}
add()	    Adds an element
remove()	Removes an element
contains()	Checks whether an element exists
size()	    Returns number of elements
isEmpty()	Checks whether the set is empty
first()	    Returns the first (smallest) element
last()      Returns the last (largest) element
pollFirst()	Removes and returns the smallest element
pollLast()	Removes and returns the largest element
higher()	Returns the next greater element
lower()	    Returns the next smaller element
ceiling()	Returns the smallest element greater than or equal to the given value
floor()	    Returns the largest element less than or equal to the given value
descendingSet()	Returns elements in descending order
clear()	    Removes all elements

import java.util.*;

class Main {
    public static void main(String[] args) {

        TreeSet<Integer> ts = new TreeSet<>();

        // add()
        ts.add(30);
        ts.add(10);
        ts.add(50);
        ts.add(20);
        ts.add(40);

        System.out.println("TreeSet: " + ts);

        // first()
        System.out.println("First: " + ts.first());

        // last()
        System.out.println("Last: " + ts.last());

        // contains()
        System.out.println("Contains 30: " + ts.contains(30));

        // size()
        System.out.println("Size: " + ts.size());

        // higher()
        System.out.println("Higher than 20: " + ts.higher(20));

        // lower()
        System.out.println("Lower than 30: " + ts.lower(30));

        // ceiling()
        System.out.println("Ceiling of 25: " + ts.ceiling(25));

        // floor()
        System.out.println("Floor of 25: " + ts.floor(25));

        // descendingSet()
        System.out.println("Descending: " + ts.descendingSet());

        // remove()
        ts.remove(30);
        System.out.println("After remove: " + ts);
    }
}
1. add()
Inserts an element into the queue.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.add(30);

2. offer()
Inserts an element into the queue. Returns true if the insertion is successful.
Queue<Integer> q = new LinkedList<>();
q.offer(10);
q.offer(20);
q.offer(30);

3. remove()
Removes and returns the first element from the queue.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.remove();

4. poll()
Removes and returns the first element. Returns null if the queue is empty.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.poll();

5. element()
Returns the first element without removing it. Throws an exception if the queue is empty.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.element();

6. peek()
Returns the first element without removing it. Returns null if the queue is empty.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.peek();

7. size()
Returns the total number of elements present in the queue.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.add(30);
q.size();

8. isEmpty()
Checks whether the queue is empty. Returns true if empty, otherwise false.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.isEmpty();

9. contains()
Checks whether the specified element is present in the queue.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.contains(20);

10. clear()
Removes all elements from the queue.
Queue<Integer> q = new LinkedList<>();
q.add(10);
q.add(20);
q.add(30);
q.clear();


Method	Purpose
add()	Adds an element
offer()	Inserts an element
peek()	Returns the first element
poll()	Removes and returns the first element
remove()	Removes an element
size()	Returns number of elements
isEmpty()	Checks whether queue is empty
contains()	Checks whether element exists
clear()	Removes all elements
toArray()	Converts queue into array

import java.util.*;

class Main {
    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // add()
        pq.add(50);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(30);

        System.out.println("PriorityQueue: " + pq);

        // peek()
        System.out.println("Peek: " + pq.peek());

        // poll()
        System.out.println("Poll: " + pq.poll());

        // offer()
        pq.offer(5);

        System.out.println("After offer: " + pq);

        // contains()
        System.out.println("Contains 20: " + pq.contains(20));

        // size()
        System.out.println("Size: " + pq.size());

        // remove()
        pq.remove(40);

        System.out.println("After remove: " + pq);

        // isEmpty()
        System.out.println("Is Empty: " + pq.isEmpty());

        // Display elements in priority order
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
Important Inbuilt Methods
Method	Purpose
addFirst()	Adds element at the beginning
addLast()	Adds element at the end
offerFirst()	Inserts element at the beginning
offerLast()	Inserts element at the end
getFirst()	Returns first element
getLast()	Returns last element
peekFirst()	Returns first element without removing
peekLast()	Returns last element without removing
removeFirst()	Removes first element
removeLast()	Removes last element
pollFirst()	Removes and returns first element
pollLast()	Removes and returns last element
size()	Returns number of elements
isEmpty()	Checks whether empty

import java.util.*;

class Main {
    public static void main(String[] args) {

        ArrayDeque<Integer> dq = new ArrayDeque<>();

        // addFirst()
        dq.addFirst(10);
        dq.addFirst(20);

        // addLast()
        dq.addLast(30);
        dq.addLast(40);

        System.out.println("ArrayDeque: " + dq);

        // offerFirst()
        dq.offerFirst(5);

        // offerLast()
        dq.offerLast(50);

        System.out.println("After Offer: " + dq);

        // getFirst()
        System.out.println("First: " + dq.getFirst());

        // getLast()
        System.out.println("Last: " + dq.getLast());

        // peekFirst()
        System.out.println("Peek First: " + dq.peekFirst());

        // peekLast()
        System.out.println("Peek Last: " + dq.peekLast());

        // removeFirst()
        dq.removeFirst();

        // removeLast()
        dq.removeLast();

        System.out.println("After Remove: " + dq);

        // pollFirst()
        System.out.println("Poll First: " + dq.pollFirst());

        // pollLast()
        System.out.println("Poll Last: " + dq.pollLast());

        // contains()
        System.out.println("Contains 30: " + dq.contains(30));

        // size()
        System.out.println("Size: " + dq.size());

        // isEmpty()
        System.out.println("Is Empty: " + dq.isEmpty());

        // clear()
        dq.clear();

        System.out.println("After Clear: " + dq);
    }
}

