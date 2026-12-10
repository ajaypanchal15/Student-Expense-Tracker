package src;

public class Record {
    public int id;
    public String title;
    public String category;
    public double amount;

    public Record(int id, String title, String category, double amount){
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
    }

    @Override
    public String toString(){
        return id + " | " + title + " | " + category + " | Rs." + amount;
    }
}