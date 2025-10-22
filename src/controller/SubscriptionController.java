package controller;

import model.AdminDao;
import model.BroadBandDao;
import model.UserDaoImplementation;
import resources.Billings;
import resources.SubTracker;
import resources.Subscription;
import view.MainMenu;

import java.sql.SQLException;
import java.util.List;

public class SubscriptionController {
    AdminDao ado=new AdminDao();
    BroadBandDao broadDao=new BroadBandDao();
    UserDaoImplementation usd=new UserDaoImplementation();
    MainMenu mv=new MainMenu();

    public void generateBill(Billings bill){
        broadDao.generateBill(bill);
    }

    public List<Subscription> viewSubscription(int userId){
        return usd.viewSubscription(userId);
    }

    public List<Subscription>  viewSubscription() {
        return ado.viewSubscription();
    }

    public void createSubTracker(int userId){
        Subscription subs=broadDao.getSubscription(userId);
        SubTracker subTracker=new SubTracker(0,subs.getSub_id(),subs.getUser_id(),0,0,subs.getStatus());
        int subchk1=broadDao.createSubTracker(subTracker);
        if(subchk1>0){
            mv.displayMsg("SubTracker Created!");
        }
        else{
            mv.displayMsg("Error in subTracking");
        }
    }
}
