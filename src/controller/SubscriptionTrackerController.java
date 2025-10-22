package controller;

import model.AdminDao;
import model.BroadBandDao;
import resources.SubTracker;

import java.util.List;

public class SubscriptionTrackerController {
    AdminDao ado=new AdminDao();
    BroadBandDao broadDao=new BroadBandDao();

    public List<SubTracker> displaySubTracker(int userid){
        return broadDao.getListSubTracker(userid);
    }

    public List<SubTracker> displaySubTracker(){
        return ado.getListSubTracker();
    }
}