package view;

import controller.*;
import resources.*;

import java.util.List;
import java.util.Scanner;

public class AdminView {

    public void adminMenu(int userId){
     Scanner sc=new Scanner(System.in);
     Plan plan;
     DataAddOnsController dac=new DataAddOnsController();
     AdminController adc=new AdminController();
     SubscriptionController subc=new SubscriptionController();
     PlanController plnc=new PlanController();
     BillController billc=new BillController();
     SubscriptionTrackerController subTc=new SubscriptionTrackerController();
     BroadBandManager bb=new BroadBandManager();
     FeedbackController fdc=new FeedbackController();
        System.out.println("Admin's Menu:");
        while(true) {
            System.out.println("1 Create New Plan | 2 Manage Plan | 3 Delete plan | 4 View Plans | 5 Create Data Boosters |6 View Profile | 7 View User List | 8 View Specific User | 9 View Data Boosters | 10 View Subscriptions | 11 Subscription Tracking | 12 Update Bill Status | 13 View Bills | 14 Update Bill Price | 15 View User Feedback | 16 Display All feedback | 17 Back");
            System.out.print("Enter Option: ");
            int n = sc.nextInt();
            sc.nextLine();

            switch (n){
                case 1: {
                    System.out.println("1 Prepaid Plan | 2 Postpaid Plan");
                    int k=sc.nextInt();
                    switch (k){
                        case 1:{
                            System.out.print("Enter Plan Speed: ");
                            int speed=sc.nextInt();
                            System.out.print("Enter Plan Data Limit: ");
                            int limit=sc.nextInt();
                            System.out.print("Enter Plan Validity: ");
                            int validity=sc.nextInt();
                            System.out.print("Enter Plan Price:₹ ");
                            int price=sc.nextInt();
                            plan=new PrepaidPlan(0,"prepaid",price,speed,validity,limit,true);
                            System.out.println(adc.createPlan(plan));
                            break;
                        }
                        case 2:{
                            System.out.print("Enter Plan Speed: ");
                            int speed=sc.nextInt();
                            System.out.print("Enter Plan Data Limit: ");
                            int limit=sc.nextInt();
                            System.out.print("Enter Plan Price:₹ ");
                            int price=sc.nextInt();
                            plan=new PostpaidPlan(0,"postpaid",price,speed,limit,true);
                            System.out.println(adc.createPlan(plan));
                            break;
                        }
                        default:{
                            System.out.println("Enter Valid Option");
                        }

                    }
                    break;
                }

                case 2: {
                    System.out.println("Enter Plan Id to edit: ");
                    int id=sc.nextInt();
                    int response= adc.managePlan(id);
                    if(response==1) System.out.println("Enter a valid Plan ID");
                    else{
                        if(response==2) {
                            while(true){
                            System.out.println("Updates: 1 Price | 2 Speed | 3 Data Limit | 4 Validity | 5 Status | 6 Back");
                            int cv = sc.nextInt();
                            switch (cv) {
                                case 1:
                                    System.out.print("Enter Price: $");
                                    int newPrice = sc.nextInt();
                                    adc.updatePlansPrice(id,newPrice);
                                    break;
                                case 2:
                                    System.out.print("Enter Speed: ");
                                    int newSpeed = sc.nextInt();
                                    adc.updatePlansSpeed(id,newSpeed);
                                    break;
                                case 3:
                                    System.out.print("Data Limit: ");
                                    int newDataLimit = sc.nextInt();
                                    adc.updatePlansLimit(id,newDataLimit);
                                    break;
                                case 4:
                                    System.out.print("Validity: ");
                                    int newValidity = sc.nextInt();
                                    adc.updatePlansValidity(id,newValidity);
                                    break;
                                case 5:
                                    System.out.print("Update Status: 1 Activate | 2 DeActivate");
                                    boolean status = false;
                                    int stat=sc.nextInt();
                                    if(stat==1)status=true;
                                    adc.updateStatus(id,status);
                                    break;
                                case 6:
                                    return;
                                default:
                                    System.out.println("Enter Valid Option");
                            }
                        }
                        }
                        else{
                            while(true) {
                                System.out.println("Updates: 1 Price | 2 Speed | 3 Data Limit | 4 Status | 5 Back");
                                int cv = sc.nextInt();
                                switch (cv) {
                                    case 1:
                                        System.out.print("Enter Price: $");
                                        int newPrice = sc.nextInt();
                                        adc.updatePlansPrice(id,newPrice);
                                        break;
                                    case 2:
                                        System.out.print("Enter Speed: ");
                                        int newSpeed = sc.nextInt();
                                        adc.updatePlansSpeed(id,newSpeed);
                                        break;
                                    case 3:
                                        System.out.print("Data Limit: ");
                                        int newDataLimit = sc.nextInt();
                                        adc.updatePlansLimit(id,newDataLimit);
                                        break;
                                    case 4:
                                        System.out.print("Update Status - 1 Activate | 2 DeActivate: ");
                                        boolean status = false;
                                        int stat=sc.nextInt();
                                        if(stat==1)status=true;
                                        adc.updateStatus(id,status);
                                        break;
                                    case 5:
                                        return;
                                    default:
                                        System.out.println("Enter Valid Option");
                                }
                            }
                        }
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter Plan ID to Delete: ");
                    int plan_id=sc.nextInt();
                    System.out.println(adc.deletePlan(plan_id));
                    break;
                }
                case 4: {
                    List<Plan> plns=plnc.viewAllPlans();
                    if(plns.isEmpty()){
                        System.out.println("No Plans Available");
                    }
                    else {
                        for (Plan x : plns) {
                            System.out.println(x);
                        }
                    }
                    break;
                }
                case 5:{
                    System.out.println("Enter Booster's Data Limit: ");
                    int data=sc.nextInt();
                    System.out.println("Enter Booster's Price: ");
                    int prices=sc.nextInt();
                    System.out.println(adc.addDataBoosters(data,prices));
                    break;
                }
                case 6:{
                    System.out.println(bb.viewProfile(userId));
                    break;
                }
                case 7:{
                    boolean flag=true;
                    while(flag){
                    System.out.println("1 Customers | 2 Admins | 3 back");
                    System.out.println("Enter Option: ");
                    int roleOption=sc.nextInt();
                        switch (roleOption) {
                            case 1 : {
                                List<User> ul= bb.getUserList("customer");
                                if(ul.isEmpty()){
                                    System.out.println("No Customers Yet");
                                }
                                else{
                                    for(User x:ul) System.out.println(x);
                                }
                                break;
                            }
                            case 2 : {
                                List<User> ul= bb.getUserList("admin");
                                if(ul.isEmpty()){
                                    System.out.println("No Customers Yet");
                                }
                                else{
                                    for(User x:ul) System.out.println(x);
                                }
                                break;
                            }
                            case 3 : {
                                flag=false;
                                break;
                            }
                            default : {
                                System.out.println("Enter Valid Option!");
                            }
                        }
                    }
                    break;
                }
                case 8:{
                    System.out.println("Enter User ID: ");
                    int specificUser=sc.nextInt();
                    User spus=bb.viewProfile(specificUser);
                    if(spus==null) System.out.println("No User Found!");
                    else{
                        System.out.println(spus);
                    }
                    break;
                }
                case 9:{
                    List<DataAddOns> dataAddOns=dac.viewDataBoosters();
                    if(dataAddOns.isEmpty()) System.out.println("Empty!");
                    else{
                        for(DataAddOns x:dataAddOns) System.out.println(x);
                    }
                    break;
                }
                case 10:{
                    List<Subscription>subs=subc.viewSubscription();
                    if (subs.isEmpty()){
                        System.out.println("No Subscriptions Yet...");
                    }
                    else {
                        for (Subscription s : subs) {
                            System.out.println(s);
                        }
                    }
                    break;
                }
                case 11:{
                    List<SubTracker>subs=subTc.displaySubTracker();
                    if (subs.isEmpty()){
                        System.out.println("No Subscriptions Yet...");
                    }
                    else {
                        for (SubTracker s : subs) {
                            System.out.println(s);
                        }
                    }
                    break;
                }
                case 12:{
                    System.out.print("Enter Subscription Id to update bill: ");
                    int subBill=sc.nextInt();
                    System.out.print("Enter: 1 Paid | 2 Unpaid: ");
                    int status=sc.nextInt();
                    System.out.println(adc.billUpdate(subBill,status));
                    break;
                }
                case 13:{
                    List<Billings> bll=billc.viewBill();
                    if(bll.isEmpty()){
                        System.out.println("No Bills Yet!");
                    }
                    else{
                        for(Billings x:bll){
                            System.out.println(x);
                        }
                    }
                    break;
                }
                case 14:{
                    System.out.print("Enter Subscription ID to Update Bill: ");
                    int subBill=sc.nextInt();
                    System.out.print("Enter New Price to Update: ");
                    int newPrice=sc.nextInt();
                    System.out.println(adc.billPriceUpdate(subBill,newPrice));
                    break;
                }
                case 15:{
                    System.out.print("Enter userId: ");
                    int idd=sc.nextInt();
                    List<Feedback> lf =fdc.displayFeedback(idd);
                    if(lf.isEmpty()) System.out.println("Feedback is empty!");
                    else{
                        for(Feedback x:lf) System.out.println(x);
                    }
                    break;
                }
                case 16:{
                    List<Feedback> lf=fdc.displayFeedback();
                    if(lf.isEmpty()){
                        System.out.println("Feedback is Empty!");
                    }
                    else {
                        for (Feedback f : lf) {
                            System.out.println(f);
                        }
                    }
                    break;
                }
                case 17: {
                    System.out.println("Back...");
                    return;
                }
                default:{
                    System.out.println("Enter Valid Option!");
                }
            }
        }
    }

    public void displayMsg(String msg){
        System.out.println(msg);
    }
}

