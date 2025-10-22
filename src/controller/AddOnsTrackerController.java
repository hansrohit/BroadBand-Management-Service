package controller;

import model.BroadBandDao;
import resources.Addons_tracker;

import java.util.List;

public class AddOnsTrackerController {
    BroadBandDao broadDao= new BroadBandDao();
    public List<Addons_tracker> viewBoosterTracker(int userId){
        return broadDao.viewBoosterTracker(userId);
    }
}
