Generics ; is a feature in Java

1. Code Reusability (Write Once, Use Many Times)
Instead of creating separate classes for every data type (like IntegerBox, StringBox, DoubleBox),
you write one generic class using a type parameter like <T>.


        2. Type Safety (Catch Errors at Compile Time)
Generics force you to specify what data type a collection or class works with.
If you try to pass the wrong data type, Java catches the mistake
while you code (at compile time) rather than crashing your program when it runs (at runtime).

***************************************************************************************

public class Main {

    public static void main() {

        Box<String> box = new Box<>();

        box.setThing("a");  // if you don't write that the compiler will give null

        System.out.println(box.getThing());

    }
}

//////////////
public class Box<T>{

    T thing;

    public void setThing(T thing){
        this.thing = thing;
    }

    public T getThing(){
        return this.thing;
    }

}
*********************************************************************************************

void main() {

    Car<Double , String  , Integer > car1 = new Car<>(18300.0 , "Hiluix" , 2013);
    Car<Double  , String , Integer> car2 = new Car<>(10500.0 , "Kicks" , 2022);

    System.out.println(car1.getModel() + " " +  car1.getYear() + " is costs " + car1.getPrice());
    System.out.println(car2.getModel() + " " +  car2.getYear() + " is costs " + car2.getPrice());

}

/// /////////////
public class Car<T , U  , V>{

    T price;
    U model;
    V year;

    Car(T price , U model , V year){
        this.price = price;
        this.model = model;
        this.year = year;
    }

    public T getPrice(){
        return this.price = price;
    }

    public U getModel(){
        return this.model = model;
    }

    public V getYear(){
        return this.year = year;
    }

}


================================================================================
GENERICS IN JAVA COLLECTIONS
================================================================================

1. What are Generics?
Generics (<Type>) specify what type of data a collection can store.

2. Generics in Different Collections

List<Student>        -> Stores Student objects.
Set<String>          -> Stores unique Strings.
Queue<Integer>       -> Stores Integers.
Map<String, Student> -> String keys, Student values.

Map is different because it uses two generic types: <Key, Value>.

3. Can We Use Collections Without Generics?

Yes. Java allows collections without Generics. This is called a Raw Type.

List list = new ArrayList();
Set set = new HashSet();
Queue queue = new LinkedList();
Map map = new HashMap();

Raw collections can store different data types:

list.add("Barham");
list.add(100);
list.add(new Student());

However, raw types are unsafe and can cause runtime errors.

4. Generics vs Raw Types

With Generics             Without Generics
List<String>              List
Set<Integer>              Set
Queue<Student>            Queue
Map<String, Student>      Map

Why use Generics?
- Type safety.
- Prevents adding incorrect data types.
- Reduces runtime errors.
- Avoids unnecessary type casting.

5. Important Rule: Primitives

Generics cannot use primitive types. Use wrapper classes instead.

int       -> Integer
double    -> Double
boolean   -> Boolean
char      -> Character

List<Integer> numbers = new ArrayList<>(); // Correct
List<int> numbers = new ArrayList<>();     // Incorrect

REMEMBER
- Generics are optional, but strongly recommended.
- List, Set, and Queue usually use one type: <E>.
- Map uses two types: <K, V>.
- Without Generics = Raw Type (avoid in normal projects).
- Generics work with standard Java collections, not just ArrayList.
