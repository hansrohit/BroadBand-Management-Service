package controller;

import model.AdminDao;
import model.BroadBandDao;
import resources.Plan;

import java.util.List;

public class PlanController {
    BroadBandDao broadD=new BroadBandDao();
    AdminDao admindb=new AdminDao();
    public List<Plan> viewPlans(){
        return broadD.displayPlans();
    }

    public List<Plan> viewAllPlans(){
        return admindb.getAllPlan();
    }
}
