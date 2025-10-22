package controller;

import model.BroadBandDao;
import resources.Billings;

import java.util.List;

public class BillController {
    BroadBandDao broadD=new BroadBandDao();
    public List<Billings> viewBill(int userId){
        return broadD.viewBills(userId);
    }

    public List<Billings> viewBill(){
        return broadD.viewBills();
    }
}
