package resources;

public class Feedback {
    private int feed_id;
    private int user_id;
    private String msg;

    public Feedback(int feed_id,int user_id,String msg){
        this.feed_id=feed_id;
        this.user_id=user_id;
        this.msg=msg;
    }

    public int getUser_id(){
        return user_id;
    }

    public int getFeed_id(){
        return feed_id;
    }

    public String getMsg(){
        return msg;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public void setFeed_id(int feed_id) {
        this.feed_id = feed_id;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public String toString(){
        return "Feed_id: "+feed_id+" | User_id: "+user_id+" | MSG: "+msg;
    }
}
