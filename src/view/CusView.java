package view;
import controller.*;
import resources.*;

import java.util.*;
public class CusView {
    public void cusMenu(int userId){
     Scanner sc=new Scanner(System.in);
     UserController usc=new UserController();
     SubscriptionController subc=new SubscriptionController();
     AddOnsTrackerController atc=new AddOnsTrackerController();
     BillController billc=new BillController();
     DataAddOnsController adc=new DataAddOnsController();
     PlanController plnc=new PlanController();
     SubscriptionTrackerController subTc=new SubscriptionTrackerController();
     BroadBandManager bb=new BroadBandManager();
     FeedbackController fdc=new FeedbackController();
        while(true){
        System.out.println("1 View Plan | 2 Subscribe Plan | 3 Unsubscribe Plan | 4 Add Data Boosters | 5 View Data Boosters | 6 View Bill | 7 View Profile | 8 View Subscription | 9 view Booster Tracker | 10 View Subscription Status | 11 Write Feedback | 12 View Feedback | 13 Back");
            System.out.println("Enter Option: ");
            String n=sc.next();
            switch(n){
                case "1":{
                    List<Plan> plns=plnc.viewPlans();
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
                case "2":{
                    System.out.println("Enter Plan ID to subscribe: ");
                    int id=sc.nextInt();
                    usc.subscribePlan(id,userId);
                    break;
                }
                case "3":{
                    String unsubres=usc.unSubscribePlan(userId);
                    System.out.println(unsubres);
                    break;
                }
                case "4":{
                    System.out.println("Enter Data Booster ID: ");
                    int add= sc.nextInt();
                    usc.addBooster(userId,add);
                    break;
                }
                case "5":{
                    List<DataAddOns> dataAddOns=adc.viewDataBoosters();
                    if(dataAddOns.isEmpty()) System.out.println("Empty!");
                    else{
                        for(DataAddOns x:dataAddOns) System.out.println(x);
                    }
                    break;
                }
                case "6":{
                    List<Billings> bl=billc.viewBill(userId);
                    if(bl.isEmpty()){
                        System.out.println("No Bills Yet!");
                    }
                    else{
                        for(Billings x:bl){
                            System.out.println(x);
                        }
                    }
                    break;
                }
                case "7":{
                    System.out.println(bb.viewProfile(userId));
                    break;
                }
                case "8":{
                    List<Subscription>subs=subc.viewSubscription(userId);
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
                case "9":{
                    List<Addons_tracker>adl=atc.viewBoosterTracker(userId);
                    if(adl.isEmpty()){
                        System.out.println("Booster List is Empty!");
                    }
                    else{
                        for(Addons_tracker x:adl) {
                            System.out.println(x);
                        }
                    }
                    break;
                }
                case "10":{
                    List<SubTracker>subs=subTc.displaySubTracker(userId);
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
                case "11":{
                    System.out.println("Your Feedback are always welcome!:");
                    sc.nextLine();
                    String msg=sc.nextLine();
                    System.out.println(usc.writeFeedback(userId,msg));
                    break;
                }
                case "12":{
                    List<Feedback> lf=fdc.displayFeedback(userId);
                    if(lf.isEmpty()) System.out.println("Feedback is empty!");
                    else{
                        for(Feedback x:lf) System.out.println(x);
                    }
                    break;
                }

                case "13":{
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