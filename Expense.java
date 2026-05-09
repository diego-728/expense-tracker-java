public class Expense{
    private String category;
    private String description;
    private double amount;

    public Expense(String category, String description, double amount){
        this.category = category;
        this.description = description;
        this.amount = amount;
    }
    public String getcategory(){
        return category;
    }
    public String getdescription(){
        return description;
    }
    public double getamount(){
        return amount;
    }

    @Override
    public String toString(){
        return category + ", " + description + ", $" + amount;
    }
}