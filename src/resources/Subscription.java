package resources;
public class Subscription {
    private int sub_id;
    private int user_id;
    private int plan_id;
    private String start_date;
    private String end_date;
    private boolean status;

    public Subscription(int sub_id,int user_id,int plan_id,String start_date,String end_date,boolean status){
        this.sub_id=sub_id;
        this.user_id=user_id;
        this.plan_id=plan_id;
        this.start_date=start_date;
        this.end_date=end_date;
        this.status=status;
    }

    public void setStatus(boolean status){
        this.status=status;
    }

    public void setEnd_date(String date){
        this.end_date=date;
    }

    public void setSub_id(int sub_id) {
        this.sub_id = sub_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public void setPlan_id(int plan_id) {
        this.plan_id = plan_id;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public int getSub_id(){
        return sub_id;
    }

    public int getUser_id(){
        return user_id;
    }

    public int getPlan_id(){
        return plan_id;
    }

    public String getStart_date(){
        return start_date;
    }

    public String getEnd_date(){
        return end_date;
    }

    public boolean getStatus(){
        return status;
    }

    @Override
    public String toString(){
        return "User ID: "+user_id+" | Subscription ID: "+sub_id+" | Plan ID: "+plan_id+" | Start Date: "
                +start_date+" | End Date: "+(end_date!=null ?end_date:"on going")+" | Status: "+(status ?"Current":"Over");
    }
}
