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
}

