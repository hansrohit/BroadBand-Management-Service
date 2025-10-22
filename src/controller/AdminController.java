package controller;

import model.AdminDao;
import model.BroadBandDao;
import resources.*;

public class AdminController {
    AdminDao admindb = new AdminDao();
    BroadBandDao broadD=new BroadBandDao();
    public String createPlan(Plan plan){
            int planchk=admindb.checkPlan(plan);
            if(planchk==1){
                return "Plan Already Exists";
            }
            int createStatus = admindb.createPlan(plan);
            if(createStatus==1){
                return("Plan Created Successfully");
            }

                return("Plan Creation Failed");

    }

    public int managePlan(int id){
            Plan specificplan=admindb.getSpecificPlan2(id);
            if(specificplan==null){
                return 1;
            }
            else{
                if(specificplan.getPlan_type().equals("prepaid")){
                    return 2;
                }else{
                    return 3;
                }
            }
    }

    public String deletePlan(int plan_id){
        int del= admindb.deletePlan(plan_id);
        if(del==1){
            return("Plan Deleted Successfully!");
        }

        return("Issue in Plan Deletion...");

    }

    public String addDataBoosters(int data,int price){
        DataAddOns daa=new DataAddOns(0,data,price,true);
        int chkbooster= admindb.chkBooster(daa);
        if(chkbooster>0){
            return("Data Booster Already Exists");

        }
        int n=admindb.addBooster(daa);
        if(n==1){
            return("Data Booster Created Successfully");
        }
        else{
            return("Issue in creating Data Booster");
        }
    }

    public void updatePlansPrice(int id,int price){
        Plan specificplan=admindb.getSpecificPlan2(id);
        specificplan.setPrice(price);
        admindb.managePlan(specificplan);
    }
    public void updatePlansSpeed(int id,int speed){
        Plan specificplan=admindb.getSpecificPlan2(id);
        specificplan.setSpeed(speed);
        admindb.managePlan(specificplan);
    }
    public void updatePlansLimit(int id,int limit){
        Plan specificplan=admindb.getSpecificPlan2(id);
        if(specificplan.getPlan_type().equals("prepaid")) {
            ((PrepaidPlan) specificplan).setData_limit(limit);
        }
        else{
            ((PostpaidPlan) specificplan).setData_limit(limit);
        }
        admindb.managePlan(specificplan);
    }
    public void updatePlansValidity(int id,int validity){
        Plan specificplan=admindb.getSpecificPlan2(id);
        if(specificplan.getPlan_type().equals("prepaid")) {
            ((PrepaidPlan) specificplan).setValidity(validity);
        }

        admindb.managePlan(specificplan);
    }
    public void updateStatus(int id,boolean b){
        Plan specificplan=admindb.getSpecificPlan2(id);
        specificplan.setStatus(b);
        admindb.managePlan(specificplan);
    }

    public  String billUpdate(int sub_id,int req){
        Billings bill=broadD.getSpecificBill(sub_id);
        if(bill==null){
            return("Invalid Subscription Id!");

        }
        bill.setStatus(req == 1);
        int n=admindb.updateBill(bill);
        if(n==0){
            return("Issue in updating the bill");
        }
        else{
            return("Bill updated successfully");
        }
    }

    public String billPriceUpdate(int sub_id,int price){
        Billings bill=broadD.getSpecificBill(sub_id);
        if(bill==null){
            return("Invalid Subscription Id!");

        }
        bill.setPrice(price);
        int n=admindb.updateBill(bill);
        if(n==0){
            return("Issue in updating the bill");
        }
        else{
            return("Bill updated successfully");
        }
    }

}
