package src;

import java.util.ArrayList;

public class RecordStore {
    private ArrayList<Record> records = new ArrayList<>();

    public void addRecord(Record r) {
        records.add(r);
        System.out.println("Added sucessfully.");
    }

    public void viewAll(){
        if (records.isEmpty()){
            System.out.println("No records found.");
            return;
        }
        for (Record r : records){
            System.out.println(r);
        }
    }

    public void deleteById(int id){
        boolean removed = records.removeIf(r -> r.id == id);
        System.out.println(removed ? "Deleted record ID " + id : "Record not found.");
    }
    public double getTotalExpense(){
        double total = 0;
        for (Record r : records){
            total += r.amount;
        }
        return total;
    }
    public void searchByCategory(String category) {
        boolean found = false;
        for (Record r : records){
            if (r.category.equalsIgnoreCase(category)){
                System.out.println(r);
                found = true;
            }
        }

        if (!found){
            System.out.println("Is category me koi expense nhi mila.");
        }
    }
}

