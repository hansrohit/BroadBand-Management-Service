package view;

import controller.BroadBandManager;
import controller.PlanController;
import resources.Plan;

import java.util.*;

public class MainMenu {
    public void mainmenu(){
     BroadBandManager bb=new BroadBandManager();
        PlanController plnc=new PlanController();
     Scanner sc=new Scanner(System.in);
        while(true) {
            System.out.println("1 Login | 2 Register | 3 Plans | 4 Exit");
            System.out.print("Enter Option: ");
            int n=sc.nextInt();
            sc.nextLine();
            switch (n){
                case 1: {
                    System.out.print("Enter email: ");
                    String email=sc.next();
                    System.out.print("Enter password: ");
                    String password=sc.next();
                    bb.login(email,password);
                    break;
                }
                case 2: {
                    System.out.print("Enter Name: ");
                    String name=sc.nextLine();
                    System.out.print("Enter email: ");
                    String email=sc.next();
                    System.out.print("Phone Number: ");
                    String phone=sc.next();
                    System.out.print("password: ");
                    String password=sc.next();
                    bb.register(name,email,phone,password);
                    break;
                }
                case 3: {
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
                case 4: {
                    System.out.println("Exiting...");
                    return;
                }
                default: {
                    System.out.println("Enter a valid option");
                }
            }
        }
    }

    public void displayMsg(String msg){
        System.out.println(msg);
    }
}
