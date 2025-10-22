package model;

import resources.*;

import java.util.List;

public interface BroadBandInterface {
    int chkBillStatus(int userid);
    Subscription getSubscription(int userid);
    int updateSubscription(Subscription sub);
    List<Plan> displayPlans();
    User viewProfile(int userId);
    int generateBill(Billings bill);
    List<DataAddOns> viewDataBoosters();
    List<Addons_tracker> viewBoosterTracker(int userId);
    Plan getSpecificPlan(int planid);
    DataAddOns getSpecificBooster(int id);
    SubTracker getSpecificSubTracker(int subId);
    int createSubTracker(SubTracker subTracker);
    int updateSubTracker(SubTracker subTracker);
    List<SubTracker> getListSubTracker(int subId);
    Billings getSpecificBill(int subId);
}
