package src;
import java.util.*;


public class NoteManager
{
  private ArrayList<Note> notes = new ArrayList<>();

  //method to add notes

  public void addNote(Note note)
{
    notes.add(note);
     System.out.println("Note Added Successfully!");
    System.out.println("Current Notes Count = " + notes.size());

}

// method to display notes

public void displayNote()
{
  for(Note n : notes)
  {
        //System.out.println("Display Method Called");

    System.out.println("Id : " + n.get_Id());
    System.out.println("Title : " + n.get_Title());
    System.out.println("Category : " + n.get_Category());
    System.out.println("Description : " + n.get_Description());
    

  }
}

//method to delete notes

public void deleteNote(int id)
{
    Iterator<Note> itr = notes.iterator();

    while(itr.hasNext())
    {
        Note n = itr.next();

        if(n.get_Id() == id)
        {
            itr.remove();
            System.out.println("Note Deleted Successfully!");
            return;
        }
    }

    System.out.println("Note Not Found!");
}





}