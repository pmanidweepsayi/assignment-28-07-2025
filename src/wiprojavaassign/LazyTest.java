package wiprojavaassign;

//Abstract base class
abstract class Person {
 String name;

 Person(String name) {
     this.name = name;
 }

 // Abstract methods
 abstract void eat();
 abstract void exercise();
}

//Subclass: Athlete
class Athlete extends Person {
 Athlete(String name) {
     super(name);
 }

 @Override
 void eat() {
     System.out.println(name + " eats a high-protein diet with lots of fruits and vegetables.");
 }

 @Override
 void exercise() {
     System.out.println(name + " exercises every day with running and weight training.");
 }
}

//Subclass: LazyPerson
class LazyPerson extends Person {
 LazyPerson(String name) {
     super(name);
 }

 @Override
 void eat() {
     System.out.println(name + " eats fast food and snacks most of the time.");
 }

 @Override
 void exercise() {
     System.out.println(name + " rarely exercises and prefers to watch TV.");
 }
}

//Main class to test
public class LazyTest {
 public static void main(String[] args) {
     Person athlete = new Athlete("John");
     Person lazyPerson = new LazyPerson("Bob");

     System.out.println("Athlete:");
     athlete.eat();
     athlete.exercise();

     System.out.println("\nLazy Person:");
     lazyPerson.eat();
     lazyPerson.exercise();
 }
}
