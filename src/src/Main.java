package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        RecordStore store = new RecordStore();
        int nextId = 1;
    
        while (true){
            System.out.println("\n--- Student Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense by ID");
            System.out.println("4. Search by Category");
            System.out.println("5. View Total Expense");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Category (Food/Travel/Study/Other): ");
                String category = sc.nextLine();
                System.out.print("Amount: ");
                double amount = sc.nextDouble();
                store.addRecord(new Record(nextId++, title, category, amount));
            }else if (choice == 2){
                store.viewAll();
            }else if (choice == 3){
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                store.deleteById(id);
            }else if (choice == 4){
                System.out.println("Enter category to Search: ");
                String searchCat = sc.nextLine();
                store.searchByCategory(searchCat);
                
                
            }else if (choice == 5){
                System.out.println("Total Expense: Rs." + store.getTotalExpense());
            }else if (choice == 6){
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
    
}
