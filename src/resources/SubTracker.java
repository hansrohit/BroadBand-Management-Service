package resources;

public class SubTracker {
    private int subTracker_id;
    private int sub_id;
    private int user_id;
    private int data_usage;
    private int data_addons;
    private boolean status;

    public SubTracker(int subTracker_id,int sub_id,int user_id,int data_addons,int data_usage,boolean status){
        this.subTracker_id=subTracker_id;
        this.sub_id=sub_id;
        this.user_id=user_id;
        this.data_usage=data_usage;
        this.data_addons=data_addons;
        this.status=status;
    }

    public void setData_usage(int data_usage){
        this.data_usage=data_usage;
    }

    public void setData_addons(int data){this.data_addons+=data;}

    public void setStatus(boolean b){
        this.status=b;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public void setSub_id(int sub_id) {
        this.sub_id = sub_id;
    }

    public void setSubTracker_id(int subTracker_id) {
        this.subTracker_id = subTracker_id;
    }

    public int getSub_id(){
        return sub_id;
    }

    public int getUser_id(){
        return user_id;
    }

    public int getSubTracker_id(){
        return subTracker_id;
    }

    public int getData_usage(){
        return data_usage;
    }

    public int getData_addons(){
        return data_addons;
    }

    public boolean getStatus(){
        return status;
    }


    @Override
    public String toString(){
        return "Tracker ID: "+subTracker_id+" | Subscription ID:  "+sub_id+" | Data Usage: "+data_usage+" | Data AddOns: "+data_addons+"MB's | Status: "+((status)?"Current":"Over");
    }
}
