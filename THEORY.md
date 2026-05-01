## Method References (::): references to methods.

### 1. Introduction

**Method reference** (or in Russian, a method reference) is a special syntax in Java that allows you to pass an existing method (or constructor) as an implementation of a functional interface. A method can be "passed" to where a lambda expression is expected if the signatures match.

**Syntax:**

```java
    Class::method
    Object::method
    Class::new
```

If a lambda is an on-the-fly mini-function, then a method reference is simply "pass an existing method." It's like providing a link to the recipe page instead of rewriting it.

#### A simple example

Instead:

```java
list.forEach(s -> System.out.println(s));
```

You could do it like this:

```java
list.forEach(System.out::println);
```

Looks concise, doesn't it?

- **What does forEach do?**

**forEach** is a terminal stream operation that performs a specified action on each element of the stream. Typically used for displaying data, writing to a log, calculating statistics, and other **side effects**.

**Method signature:**

```java
void forEach(Consumer<? super T> action)
```

Consumer<T> is a functional interface that takes one argument and returns nothing (e.g., System.out::println).

**Example: Print all elements of a list**

Let's say we have a list of usernames:

```java
List<String> users = List.of("Anna", "Boris", "Alex", "Alina", "Dmitry");
```

Printing all users on the screen using the Stream API is very simple:

```java
    users.stream().forEach(System.out::println);
```

- Why does `System.out::println` work?
- `println` is a method of the `PrintStream` object
- `System.out` is an **object of the `PrintStream` class**
- method reference (`::`) simply says:
  👉 "Call this method for each element"

#### Reminder:

`forEach` expects:

```java
void forEach(Consumer<?superT> action)
```

- **What does `? super T` mean?**

👉 **any type that is `T` or its parent**

And `Consumer<T>` is:

```java
void accept(T t);
```

---

#### Now the magic:

```java
System.out::println
```

👉 this is a **method reference**

👉 the compiler is trying to figure out: *"what can this be turned into?"*

---

#### Compare signatures

`Consumer<String>` has a method:

```java
void accept(String t);
```

`println` has a matching method:

```java
void println(String x);
```

👉 The signatures match!

---

#### So the compiler does this:

```java
    Consumer<String> c = s->System.out.println(s);
```

and replaces with:

```java
    Consumer<String> c = System.out::println;
```

---

#### Important to understand:

👉 `System.out::println` is **not a Consumer itself**

👉 it **turns into a Consumer** because:

- it's passed to something that expects a `Consumer`
- the method signature matches

---

#### This is called:

👉 **target typing**

The type is determined by the **use location**.

---

#### When this WON'T work

If the signatures don't match, an error will occur.

For example, if the method took two parameters, `Consumer` would no longer be a match.

**Result:**

```
Anna
Boris
Alex
Alina
Dmitry
```

- **stream()**

`stream()` is a method that turns a collection (e.g., `List`) into a **stream** for convenient data processing.

Simply put:

👉 It allows you to work with a list **as a pipeline**, rather than using loops (`for`).

Imagine a factory 🏭 with a conveyor belt and objects moving along it.

At each stage, something is done with them:

1. First, they select the desired elements
2. Then they transform them
3. Then they sort them
4. Finally, they collect the result

---

#### In `stream`, it looks like this:

```java
    names.stream()
    .filter(name ->name.startsWith("A"))
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
```

This is literally a chain:

- `stream()` → starts the "stream"
- `filter()` → selects the desired elements
- `map()` → modifies the elements
- `sorted()` → sorts
- `collect()` → collects the result

You can also use a lambda expression:

```java
    users.stream().forEach(name -> System.out.println("User: " + name));
```

**Result:**

```
User: Anna
User: Boris
User: Alex
User: Alina
User: Dmitry
```

### 2. Types of Method References

Method references have four main forms. These are simply different ways to replace a lambda when there's an existing method. Here they are—that's all you need.

#### Static Method Reference

**Syntax: Class :: staticMethod**

**Example:**

```java
Function<Integer, String> intToString = String::valueOf;
    System.out.println(intToString.apply(123)); // "123"
```

Same as a lambda:

```java
Function<Integer, String> intToString = i -> String.valueOf(i);
```

#### Reference to a non-static object method

**Syntax: object :: method**

**Example:**

```java
    PrintStream printer = System.out;
    Consumer<String> consumer = printer::println;
    consumer.accept("Hello, world!");
```

Equivalent to a lambda:

```java
    Consumer<String> consumer = s -> printer.println(s);
```

#### Reference to a non-static class method

**Syntax: Class :: method**

Here, the first parameter of the functional interface becomes the object on which the method is called.

**Example:**

```java
Function<String, Integer> stringLength = String::length;
    System.out.println(stringLength.apply("Java")); // 4
```

Here, **String::length** is converted to a function: **(String s) -> s.length()**

### Reference to a constructor

**Syntax:** **Class::new**

**Example:**

```java
    Supplier<ArrayList<String>> listSupplier = ArrayList::new;
    ArrayList<String> list = listSupplier.get();
```

Equivalent to lambda:

```java
    Supplier<ArrayList<String>> listSupplier = () -> new ArrayList<>();
```

### 3. When to use a method reference?

A method reference is convenient when a lambda simply calls an existing method without any additional logic—this makes the code shorter and more readable.

#### Example: Sorting a List

Instead of this:

```java
    List<String> names = Arrays.asList("Ivan", "Peter", "Anna");
    names.sort((a, b) -> a.compareToIgnoreCase(b));
```

You can also use this:

```java
    names.sort(String::compareToIgnoreCase);
```

- 🧠 **logical thinking**

#### Step 1

👉 `sort` requires a Comparator

#### Step 2

👉 Comparator = function (String, String) → int

#### Step 3

👉 Looking for a method that:

- accepts a String
- returns an int
- logically compares strings

#### Step 4

👉 String has:

```java
    compareToIgnoreCase(String other)
```

✔ ok

#### Or your own method

```java
public static int myCompare(String a, String b) {
    return a.length() - b.length();
}

    names.sort(MyClass::myCompare);
```

#### Example: Collection Processing

Instead of:

```java
list.forEach(s -> System.out.println(s));
```

You can use a shorter version:

```java
list.forEach(System.out::println);
```

#### Example: Element Transformation

Instead of:

```java
List<String> numbers = Arrays.asList("1", "2", "3");
    List<Integer> ints = numbers.stream()
    .map(s -> Integer.parseInt(s))
    .collect(Collectors.toList());
```

You can:

```java
List<Integer> ints = numbers.stream()
    .map(Integer::parseInt)
    .collect(Collectors.toList());
```

You'll learn more about the **Stream API** and the **Collectors** utility class a little later.

- **What does map** do?

**map** is a transformation operation. It takes each element of the stream, applies a function to it, and returns a new element.

#### Signature

```java
<R> Stream<R> map(Function<? super T, ? extends R> mapper)
```

Function is an interface that takes an element and returns something (possibly of a different type).

#### Example: get string lengths

```java
List<String> names = List.of("Anna", "Boris", "Alex");

    List<Integer> nameLengths = names.stream()
        .map(name -> name.length())
        .collect(Collectors.toList());

    System.out.println(nameLengths); // [4, 5, 4]
```

**What's going on?**

- map converts a string to its length (name -> name.length()).
- The result is a stream of numbers.

#### Example: Convert strings to uppercase

```java
List<String> names = List.of("Anna", "Boris", "Alex");

    List<String> upperNames = names.stream()
        .map(name -> name.toUpperCase())
        .collect(Collectors.toList());
    
    System.out.println(upperNames); // [ANNA, BORIS, ALEX]
```

**collect** is a terminal operation, meaning it terminates the stream and collects the result into a collection or other container.

---

- 🧠 **Thinking Logic**

**🔹 Step 1. Open `map`**

```java
<R> Stream<R> map(Function<? super T, ? extends R> mapper)
```

- **Line Explanation**

`<R> Stream<R>` :
👉 “The `map` method creates a new type `R` and returns `Stream<R>`”

`? super T:`

👉 “any type that is T or its parent”

`? extends R`

👉 “any type that is R or its descendant”

👉 Conclusion:

`map` accepts the functional interface **Function<T, R>**

---

**🔹 Step 2. Understand the Function form**

```java
R apply(T t);
```

👉 then we need a function:

```
T -> R
```

---

**🔹 Step 3. Define `T`**

Look at the stream:

```java
numbers.stream()
```

If `numbers` is `List<String>`

👉 then:

```
T = String
```

---

**🔹 Step 4. Define `R`**

Look at the result:

```java
List<Integer> ints = ...
```

👉 then:

```
R = Integer
```

---

**🔹 Step 5. Formulate the problem**

👉 then we need a function:

```
String -> Integer
```

---

**🔹 Step 6. Write a lambda**

```java
s ->Integer.parseInt(s)
```

---

**🔹 Step 7. Check: can it be replaced with a method reference**

Look at the form:

```java
s ->Integer.parseInt(s)
```

👉 This is a template:

```java
x -> Class.method(x)
```

---

**🔹 Step 8. Apply the replacement rule**

```java
x -> Class.method(x)
⇅
Class::method
```

---

**🔹 Step 9. Get**

```java
Integer::parseInt
```

---

**✅ Final result**

```java
numbers.stream()
    .map(Integer::parseInt)
    .collect(Collectors.toList());
```

---

### 4. Comparing Method References and Lambda Expressions

#### Equivalence

Method references and lambda expressions are often interchangeable. Both implement the functional interface if their signatures match.

**Example:**

```java
    Consumer<String> c1 = s -> System.out.println(s);
    Consumer<String> c2 = System.out::println;
```

#### When is it best to use a method reference?

- When the lambda simply calls an existing method without additional logic.
- To improve readability, especially with long call chains.
- When you want to clearly indicate: "this is just a method call."

#### When is a method reference not appropriate?

- When additional logic is needed (validation, conditions, error handling).
- When parameters need to be converted before the method call.

**Example:**

```java
    list.forEach(s -> {
        if (s != null) System.out.println(s);
    });
    // A method reference won't work here, only a lambda.
```

### 5. Practice: Rewriting Lambda Expressions Using Method References

#### Example 1: Printing Animal Names

```java
List<String> animals = Arrays.asList("Cat", "Dog", "Parrot");
    animals.forEach(animal -> System.out.println(animal));
```

- **Converted Version**

```java
    animals.forEach(System.out::println);
```

### Example 2: Converting strings to numbers

```java
List<String> numbers = Arrays.asList("10", "20", "30");
    List<Integer> ints = numbers.stream()
        .map(s -> Integer.parseInt(s))
        .collect(Collectors.toList());
```

- **Converted version**

```java
    List<Integer> ints = numbers.stream()
        .map(Integer::parseInt)
        .collect(Collectors.toList());
```

### Example 3: Sorting objects by name

```java
    List<Animal> animalList = ...;
        animalList.sort((a, b) -> a.getName().compareTo(b.getName()));
```

**Becomes:**

- **Converted version**

```java
    animalList.sort(Comparator.comparing(Animal::getName));
```

Here **Animal::getName** is a reference to a non-static class method.

- 🧠 **Thinking Logic**

**📌 Step 1. Understanding the Form**

`sort` expects:

```java
Comparator<Animal> = (a,b)->int
```

---

**📌 Step 2. Seeing What the Lambda Does**

```java
(a,b)->a.getName().compareTo(b.getName())
```

👉 Translation:

1. Taking `a.getName()`
2. Taking `b.getName()`
3. Comparing Strings

---

**📌 Step 3. Seeing the Pattern**

👉 We're NOT comparing `Animal` itself

👉 We're comparing **a field within it**

---

**📌 Step 4. Let's get to the ready-made solution**

`Comparator` has a method:

```java
Comparator.comparing(Function<T,U>)
```

👉 translation:

> “give me a way to get a field, and I'll make a Comparator myself”

---

**📌 Step 5. What `comparing` requires**

```java
Function<Animal,U>
```

👉 needed:

```
Animal -> something
```

---

**📌 Step 6. What we have**

```
Animal->String(getName)
```

---

**📌 Step 7. Substitute**

```java
Comparator.comparing(Animal::getName)
```

---

**📌 What What's going on underneath (magic revealed)**

```java
Comparator.comparing(Animal::getName)
```

≈ becomes:

```java
(a,b)->a.getName().compareTo(b.getName())
```

---

**📌 Why this works**

Because:

- `getName()` returns `String`
- `String` already knows how to compare (`compareTo`)

👉 Comparator does it for you

---

**📌 Very important rule**

If we see:

```java
(a,b) ->a.getX().compareTo(b.getX())
```

👉 Can almost always be replaced with:

```java
Comparator.comparing(Class::getX)
```

---

**📌 Examples**

```java
Comparator.comparing(Animal::getAge)
Comparator.comparing(User::getEmail)
Comparator.comparing(Product::getPrice)
```

**📌 Bonus (Reverse Order)**

```java
Comparator.comparing(Animal::getName).reversed()
```

#### Example 4: Creating Objects via a Constructor

```java
Supplier<Dog> dogFactory = () -> new Dog();
    Dog dog = dogFactory.get();
```

- **Converted Version**

```java
animals.forEach(System.out::println);
```

**Becomes:**

```java
Supplier<Dog> dogFactory = Dog::new;
    Dog dog = dogFactory.get();
```

### 6. How Signature Matching Works

A method reference can only be used when the method signature matches an abstract method of a functional interface.

```java
    @FunctionalInterface
    interface IntToString {
        String convert(int value);
    }

public class Demo {
    public static String intToHex(int value) {
        return Integer.toHexString(value);
    }
    
    public static void main(String[] args) {
        IntToString converter = Demo::intToHex;
        //value -> Demo.intToHex(value)
        System.out.println(converter.convert(255)); // ff(255 in hexadecimal)
    }
}
```

**Demo::intToHex** is suitable here because it accepts an **int** and returns a **String**.

- **explanation**
- the variable `converter` is created
- it stores the "behavior" (method implementation)
- this behavior is taken from the appropriate method (`intToHex`)
- then we call:

```java
converter.convert(255);
```

👉 but the actual call is:

```java
Demo.intToHex(255);
```

**This is needed for versatility:**

**🔹 1. Different implementations can be substituted**

```java
IntToString hex = Demo::intToHex;
IntToString binary = Integer::toBinaryString;
IntToString oct = Integer::toOctalString;
```

👉 and use the same way:

```java
hex.convert(10);
binary.convert(10);
oct.convert(10);
```

**🔹 2. Code becomes flexible**

We can pass behavior:

```java
public static void process(IntToString func) {
System.out.println(func.convert(100));
}
```

```java
process(Demo::intToHex);
process(Integer::toBinaryString);
```

---

**🔹 3. This is the core of the Stream API**

The same thing happens here:

```java
.map(Integer::parseInt)
.filter(String::isEmpty)
```

👉 We're passing **behavior**, not loop code

- boilerplate example

```java
public class Main {
    @FunctionalInterface
    interface TestInt {
        String process();
    }
    
    public static String test1() {
        return "test1";
    }
    public static String test2() {
        return "test2";
    }
    public static void main(String[] args) {
        TestInt t1 = ()->test1();
        TestInt t2 = ()->test2();
        TestInt t3 = Main::test1; 
        TestInt t4 = Main::test2; 
        System.out.println(t1.process()); 
        System.out.println(t2.process()); 
        System.out.println(t3.process()); 
        System.out.println(t4.process()); 
    } 
} 

```

### 7. Method reference and constructors with parameters

If a constructor takes parameters, a method reference can still be used—as long as the signatures match.

```java
    @FunctionalInterface
    interface AnimalFactory {
        Animal create(String name);
    }

class Animal {
    private String name;
    public Animal(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}

    AnimalFactory factory = Animal::new;
    Animal cat = factory.create("Barsik");
    System.out.println(cat.getName()); // Barsik
```

- **Advanced example**

```java
    @FunctionalInterface
    interface AnimalFactory {
        Animal create(String name);
    }

class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}

// another class
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
}

// another class
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
}

public class Main {
    public static void main(String[] args) {
        
        // 1️⃣ Via the Animal constructor
        AnimalFactory animalFactory = Animal::new;
        
        // 2️⃣ Via the Dog constructor
        AnimalFactory dogFactory = Dog::new;
        
        // 3️⃣ Via the Cat constructor
        AnimalFactory catFactory = Cat::new;
        
        // 4️⃣ Via lambda (custom logic)
        //“create an Animal, but change the name before creation”
        AnimalFactory loudFactory = name -> new Animal(name.toUpperCase());
        
        Animal a = animalFactory.create("Animal");
        Animal d = dogFactory.create("Bobik");
        Animal c = catFactory.create("Barsik");
        Animal l = loudFactory.create("quiet");
        
        System.out.println(a.getName());
        System.out.println(d.getName());
        System.out.println(c.getName());
        System.out.println(l.getName());
    }
}
```

---

👉 The same interface is used everywhere:

```java
Animal create(String name);
```

BUT:

| Implementation | What creates |
| --- | --- |
| `Animal::new` | a regular animal |
| `Dog::new` | a dog |
| `Cat::new` | a cat |
| lambda | custom logic |

---

**💡 Where versatility comes in**

We can write a method:

```java
public static Animal produce(AnimalFactory factory, String name) {
    return factory.create(name);
}
```

And use:

```java
    produce(Animal::new, "Animal");
    produce(Dog::new, "Bobik");
    produce(Cat::new, "Barsik");
    produce(name -> new Animal("!!! " + name), "WOW");
```

---

👉 The code works with an **interface**, not a concrete class

👉 You substitute **any behavior** that matches the signature

### 📌 Frequently used method references

#### 🔹 Conversions (String → Number)

```java
Integer::parseInt
Long::parseLong
Double::parseDouble
Float::parseFloat
Boolean::parseBoolean
```

---

#### 🔹 Wrappers (String → Object)

```java
Integer::valueOf
Double::valueOf
Long::valueOf
Boolean::valueOf
```

---

#### 🔹 In String

```java
String::valueOf
Object::toString
```

---

#### 🔹 Working with Strings

```java
String::toUpperCase
String::toLowerCase
String::trim
String::strip
String::length
String::isEmpty
String::isBlank
```

---

#### 🔹 Checks (often with filter)

```java
Objects::nonNull
Objects::isNull
String::isEmpty
String::isBlank
```

---

#### 🔹 Collections / Creating Objects

```java
ArrayList::new
HashMap::newjHashSet::new
```

---

#### 🔹 Streams / Output

```java
System.out::println
System.err::println
```

---

#### 🔹 Comparator

```java
String::compareTo
String::compareToIgnoreCase
Integer::compare
```

---

#### 🔹 Useful for map / flatMap

```java
Optional::get
Optional::isPresent
```

(but be careful with `get`—it might throw an exception)

---

**📌 How NOT to memorize**

👉 Think like this:

**Step 1**

What do I need?

- `T -> R` (map)
- `T -> boolean` (filter)
- `(T, T) -> int` (sort)

---

**Step 2**

Look for a method in the class with this form

---

**Thinking Examples**

**map:**

```java
String -> Integer
```

→ look for the method → `Integer.parseInt`

---

**filter:**

```java
String -> boolean
```

→ `String::isEmpty`

---

**sort:**

```java
(String,String) ->int
```

→ `String::compareTo`

---

👉 **method reference is not a list of methods**

👉 it's a way to use ANY suitable method

If there is:

```java
x -> x.method()
```

or

```java
x -> Class.method(x)
```

or

```java
(a,b) -> a.method(b)
```

👉 Can almost always be replaced with `::`

### 8. Common Errors When Using Method References

**Error №1: Signature Mismatch.**

If the method signature doesn't match the abstract method of the interface, the compiler will generate an error. For example, the interface expects two parameters, but the reference points to a method with one parameter.

**Error №2: Attempting to use a reference to a non-static class method without an object.**

When using the **Class::Method** form, the first interface parameter becomes the call object. If you mix up the number or order of parameters, you'll get a matching error.

**Error №3: Using a method reference where additional logic is needed.**

If a condition, logging, or exception handling is required, use a lambda instead of a method reference.

**Error №4: References to Overloaded Methods.**

If a class has multiple methods with the same name, the compiler may be confused about which one to use. Sometimes explicitly specifying the functional interface type helps.

Error №5: Using a non-static method reference without an object.

For example, String::toUpperCase works correctly in map because the first parameter is the String object itself. However, outside of the appropriate context where a static method is expected, this will result in an error.
