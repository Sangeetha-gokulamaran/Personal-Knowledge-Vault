
package src ;

public class Main
{
  public static void main(String a[])
  {
    System.out.println("Welcome to Personal Knowledge ");

    System.out.println("Start creating notes");

    Note note1 = new Note(
      1, "Java","Java collections","Learning basics in it"
     );

     System.out.println(note1.get_Title());
  }
}