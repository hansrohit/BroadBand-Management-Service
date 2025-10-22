package resources;

public class PrepaidPlan extends Plan{
    private int validity;
    private int data_limit;
    public PrepaidPlan(int plan_id, String plan_type, int price, int speed,int validity,int data_limit,boolean status) {
        super(plan_id, plan_type, price, speed,status);
        this.validity=validity;
        this.data_limit=data_limit;
    }

    public void setValidity(int validity){
        this.validity=validity;
    }

    public void setData_limit(int limit){
        this.data_limit=limit;
    }

    public int getData_limit(){
        return data_limit;
    }

    public int getValidity(){
        return validity;
    }

    @Override
    public String toString() {
        return super.toString() + " | Data Limit: " + data_limit + "MB/day | Validity: " + validity + " days";
    }
}
