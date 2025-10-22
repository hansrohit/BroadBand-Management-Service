package controller;

import model.BroadBandDao;
import model.FeedbackDao;
import resources.Feedback;
import resources.User;
import view.MainMenu;

import java.util.ArrayList;
import java.util.List;

public class FeedbackController {
    BroadBandDao broadD=new BroadBandDao();
    FeedbackDao fdb=new FeedbackDao();
    MainMenu mv=new MainMenu();
    public List<Feedback> displayFeedback(int userId){
        User user= broadD.viewProfile(userId);
        if(user==null){
            mv.displayMsg("User does not exists!");
        }
        else {
            return fdb.displayFeedback(userId);
        }
        return new ArrayList<>();
    }

    public List<Feedback> displayFeedback(){
        return fdb.displayFeedback();
    }
}
