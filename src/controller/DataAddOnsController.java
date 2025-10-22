package controller;

import model.BroadBandDao;
import resources.DataAddOns;

import java.util.List;

public class DataAddOnsController {
    BroadBandDao broadD=new BroadBandDao();
    public List<DataAddOns> viewDataBoosters(){
        return broadD.viewDataBoosters();
    }
}
