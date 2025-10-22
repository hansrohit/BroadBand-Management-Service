package resources;

public class Addons_tracker {
    private int addonsTracker_id;
    private int addons_id;
    private int user_id;
    private boolean status;

    public Addons_tracker(int addonsTracker_id,int addons_id,int user_id,boolean status){
        this.addons_id=addons_id;
        this.addonsTracker_id=addonsTracker_id;
        this.user_id=user_id;
        this.status=status;
    }

    public boolean getStatus(){
        return status;
    }

    public int getUser_id(){
        return user_id;
    }

    public int getAddonsTracker_id(){
        return addonsTracker_id;
    }

    public int getAddons_id(){
        return addons_id;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public void setAddons_id(int addons_id) {
        this.addons_id = addons_id;
    }

    public void setAddonsTracker_id(int addonsTracker_id) {
        this.addonsTracker_id = addonsTracker_id;
    }

    @Override
    public String toString(){
        return "Tracker ID: "+addonsTracker_id+" | User ID: "+user_id+" | Booster ID: "+addons_id+" | Status: "+((status)?"using":"over");
    }
}
