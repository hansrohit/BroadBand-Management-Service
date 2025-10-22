package resources;

public class DataAddOns {
    private int addOns_id;
    private int data;
    private int price;
    private boolean status;

    public DataAddOns(int addOns_id,int data,int price,boolean status){
        this.addOns_id=addOns_id;
        this.data=data;
        this.price=price;
        this.status=status;
    }

    public int getPrice(){
        return price;
    }

    public int getData(){
        return data;
    }

    public boolean getStatus(){
        return status;
    }

    public int getAddOns_id(){
        return addOns_id;
    }

    public void setAddOns_id(int addOns_id) {
        this.addOns_id = addOns_id;
    }

    public void setData(int data) {
        this.data = data;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString(){
        return "Booster ID: "+addOns_id+" | Data: "+data+" | Price: ₹"+price;
    }
}
