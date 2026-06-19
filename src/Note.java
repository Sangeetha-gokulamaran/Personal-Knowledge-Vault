package src;

public class Note
{
  
  
    private int id;
    private String title;
    private String category;
    private String description;

    //Adding constructor

    public Note(int id,String title, String category , String description)
    {
      this.id = id;
      this.title = title;
      this.category = category;
      this.description = description;
    }

    //creating getters

    public int get_Id()
    { 
      return id;

    }

    public String get_Title()
    {
      return title;
    }

    public String get_Category()
    {
      return category;
    }

    public String get_Description()
    {
      return description;
    }

    //CREATING SETTERS

    public void set_Title(String title)
{
    this.title = title;
}

public void set_Category(String category)
{
    this.category = category;
}

public void set_Description(String description)
{
    this.description = description;
}
  
}
