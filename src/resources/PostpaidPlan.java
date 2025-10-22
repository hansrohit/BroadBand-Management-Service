package resources;

public class PostpaidPlan extends Plan{
    private int data_limit;
    public PostpaidPlan(int plan_id, String plan_type, int price, int speed,int data_limit,boolean status) {
        super(plan_id, plan_type, price, speed,status);
        this.data_limit=data_limit;
    }

    public void setData_limit(int limit){
        this.data_limit=limit;
    }

    public int getData_limit(){
        return data_limit;
    }

    @Override
    public String toString() {
        return super.toString() + " | Data Limit: " + data_limit + "MB/Day";
    }
}
