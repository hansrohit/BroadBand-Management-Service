package model;

import resources.Billings;
import resources.DataAddOns;
import resources.Plan;

import java.util.List;

public interface AdminDaoInterface {
    public int createPlan(Plan plan);
    public void managePlan(Plan plan);
    public int checkPlan(Plan plan);
    public int deletePlan(int plan_id);
    public Plan getSpecificPlan(int plan_id);
    public int addBooster(DataAddOns d);
    public int chkBooster(DataAddOns d);
    public Plan getSpecificPlan2(int plan_id);
    public List<Plan> getAllPlan();
    public int updateBill(Billings b);
}
