package resources;

public class Billings {
    private int bill_id;
    private int user_id;
    private int sub_id;
    private int price;
    private boolean status;

    public Billings(int bill_id,int user_id,int sub_id,int price,boolean status){
        this.bill_id=bill_id;
        this.sub_id=sub_id;
        this.user_id=user_id;
        this.price=price;
        this.status=status;
    }

    public boolean getStatus(){
        return status;
    }

    public void setStatus(boolean b){
        this.status=b;
    }

    public void setPrice(int n){
        this.price=n;
    }

    public int getUser_id(){
        return user_id;
    }

    public int getSub_id(){
        return sub_id;
    }

    public int getPrice(){
        return price;
    }

    public int getBill_id(){
        return bill_id;
    }

    @Override
    public String toString(){
        return "User ID: "+user_id+" | Bill ID: "+bill_id+" | SubScription ID: "+sub_id+" | Price: ₹"+price+" | Status: "+((status)?"paid":"unpaid");
    }
}
