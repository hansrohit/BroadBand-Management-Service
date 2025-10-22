package controller;

import java.time.*;
import java.time.format.DateTimeFormatter;

import model.AdminDao;
import model.BroadBandDao;
import model.CustomerDao;
import resources.*;
import view.AdminView;
import view.CusView;
import view.MainMenu;

public class UserController {

    Billings bill;
    Subscription sub;
    BroadBandDao broadDao = new BroadBandDao();
    AdminDao adminDao = new AdminDao();
    CustomerDao cusDao = new CustomerDao();
    SubscriptionController subc = new SubscriptionController();
    CusView cv=new CusView();
    MainMenu mv=new MainMenu();
    AdminView av=new AdminView();

    public void subscribePlan(int planid, int userId) {
        Plan pl = adminDao.getSpecificPlan(planid);
        if (pl == null) {
            cv.displayMsg("Enter Valid Plan!");
            return;
        }
        int billchk = broadDao.chkBillStatus(userId);
        if (billchk > 0) {
            av.displayMsg("You have subscribed to the planID: " + billchk + " and the payment is still pending\nClear payments and proceed to new plan");
            return;
        }
        String type = pl.getPlan_type();
        String endDate = "";
        if (type.equals("prepaid")) {
            int validity = ((PrepaidPlan) pl).getValidity();
            LocalDate curDate = LocalDate.now();
            LocalDate Ed = curDate.plusDays(validity);
            endDate = Ed.toString();
        }
        sub = broadDao.getSubscription(userId);
        System.out.println(sub);
        if (sub != null) {
            SubTracker subT = broadDao.getSpecificSubTracker(sub.getSub_id());
            LocalDate currentDate = LocalDate.now();
            String formattedDate = currentDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            sub.setStatus(false);
            sub.setEnd_date(formattedDate);
            broadDao.updateSubscription(sub);
            if (subT != null) {
                subT.setStatus(false);
                int res = broadDao.updateSubTracker(subT);
                if (res == 1) mv.displayMsg("subT success");
                else mv.displayMsg("subT failed");
            }
        }
        sub = new Subscription(0, userId, planid, "", endDate, true);
        int chk = cusDao.subscribe(sub);
        if (chk == 1) {
            sub = broadDao.getSubscription(userId);
            if (type.equals("prepaid")) {
                bill = new Billings(0, userId, sub.getSub_id(), pl.getPrice(), true);
            } else {
                bill = new Billings(0, userId, sub.getSub_id(), pl.getPrice(), false);
            }
            subc.createSubTracker(userId);
            subc.generateBill(bill);
            cv.displayMsg("Plan " + planid + " Subscribed Successfully!");
        } else {
            mv.displayMsg("Subscription Failed");
        }
    }

    public String unSubscribePlan(int userId) {
        sub = broadDao.getSubscription(userId);
        if (sub == null) {
            return("No Plan Subscribed!");
        }
        int billchk = broadDao.chkBillStatus(userId);
        if (billchk > 0) {
            return("You have subscribed to the planID: " + billchk + " and the payment is still pending\nClear payments and proceed to Unsubscribe");
        }
        sub.setStatus(false);
        int n = broadDao.updateSubscription(sub);
        if (n > 0) {
            SubTracker subT = broadDao.getSpecificSubTracker(sub.getSub_id());
            if (subT != null) {
                subT.setStatus(false);
                int res = broadDao.updateSubTracker(subT);
                if (res == 1) return("Unsubscribed Successfully!");
                else return("subT failed in Unsubscription");
            }
        }
        return("Issue in Unsubscription!");
    }

    public void addBooster(int userId, int booster) {
        sub = broadDao.getSubscription(userId);
        if (!sub.getStatus()) {
            System.out.println("Subscribe to Plan to add Data Boosters");
            return;
        }
        Addons_tracker addonsTracker = new Addons_tracker(0, booster, userId, true);
        int addCheck = cusDao.addBooster(addonsTracker);
        if (addCheck > 0) {
            DataAddOns dataAddOns1 = broadDao.getSpecificBooster(booster);
            SubTracker subTracker1 = broadDao.getSpecificSubTracker(sub.getSub_id());
            subTracker1.setData_addons(dataAddOns1.getData());
            int subchk2 = broadDao.updateSubTracker(subTracker1);

            if (subchk2 > 0) {
                cv.displayMsg("SubTracker Updated Successfully");
            } else {
                cv.displayMsg("Error updating sub tracker");
            }
            cv.displayMsg("Data Booster Added Successfully!");
        } else {
            cv.displayMsg("Issue in adding data booster");
        }
    }

    public String writeFeedback(int userId,String msg){
        Feedback fd=new Feedback(0,userId,msg);
        int n=cusDao.addFeedback(fd);
        if(n==0){
            return("Error in writing feedback!");
        }
        return("Feedback sent successfully!");
    }
}