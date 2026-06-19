
package src ;
import java.util.*;

import src.NoteManager;

public class Main
{
  public static void main(String a[])
  {
    System.out.println("Welcome to Personal Knowledge Vault ");

    Scanner sc = new Scanner(System.in);

    //Create note manager obj

    NoteManager user = new NoteManager();

    //MENU CREATION

    while(true)
    {
      System.out.println("\n===== PERSONAL KNOWLEDGE VAULT =====");
      System.out.println("1. Add Note");
      System.out.println("2. View Notes");
      System.out.println("3. Delete Notes");
      System.out.println("4. Search Notes");
      System.out.println("5. Update Notes");
      System.out.println("6. Exit");
       

       //READ USER CHOICE

    int choice = sc.nextInt();
    sc.nextLine();

    switch(choice)
    {
      case 1:
        System.out.println("Enter ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Title : ");
          String title = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        Note note = new Note(id, title, category, description);

        user.addNote(note);

        System.out.println("Note Added Successfully!");

        break;

    case 2:
      user.displayNote();

      System.out.println("----------------------------------------");
      break;

    case 3:
      System.out.println("Enter note Id to delete : ");
      int deleteId = sc.nextInt();
      sc.nextLine();

      user.deleteNote(deleteId);
      break;

    case 4:
      System.out.println("Enter Title to Search : ");
      String searchTitle = sc.nextLine();

      user.searchNote(searchTitle);
      break;

    case 5:
      

    System.out.print("Enter Note ID to Update : ");
    int updateId = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter New Title : ");
    String newTitle = sc.nextLine();

    System.out.print("Enter New Category : ");
    String newCategory = sc.nextLine();

    System.out.print("Enter New Description : ");
    String newDescription = sc.nextLine();

    user.updateNote(updateId,newTitle,newCategory,newDescription);

    break;
      

    case 6:
      System.out.println("Thank you for using Personal Knowledge Vault");
        System.exit(0);

        break;

    default:

        System.out.println("Invalid Choice");

        

    
        
    }
    }

  
  }
}