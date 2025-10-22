package resources;

abstract public class Plan {
    private int plan_id;
    private String plan_type;
    private int price;
    private int speed;
    private boolean status;

    public Plan(int plan_id,String plan_type,int price,int speed,boolean status){
        this.plan_id=plan_id;
        this.plan_type=plan_type;
        this.price=price;
        this.speed=speed;
        this.status=status;
    }

    public void setPrice(int price){
        this.price=price;
    }

    public void setSpeed(int speed){
        this.speed=speed;
    }

    public void setStatus(boolean b){
        this.status=b;
    }

    public boolean getStatus(){
        return status;
    }

    public int getPlan_id(){
        return plan_id;
    }

    public int getPrice(){
        return price;
    }

    public int getSpeed(){
        return speed;
    }

    public String getPlan_type(){
        return plan_type;
    }

    @Override
    public String toString(){
        return "Plan ID: " + plan_id + " | Type: " + plan_type + " | Price: ₹" + price +
                " | Speed: " + speed + " Mbps";
    }
}
