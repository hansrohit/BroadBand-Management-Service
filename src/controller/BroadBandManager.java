package controller;

import model.BroadBandDao;
import model.UserDaoImplementation;
import model.UserDaoInterface;
import resources.User;
import view.*;

import java.util.List;

public class BroadBandManager {
    UserDaoInterface userdb=new UserDaoImplementation();
    CusView cusview=new CusView();
    AdminView adview=new AdminView();
    MainMenu mv=new MainMenu();
    BroadBandDao broadD= new BroadBandDao();
    public void login(String email,String password){
         int count = userdb.login(email,password);
         if(count==0){
             mv.displayMsg("User Not Found!");
             return;
         }
         User usr=userdb.getUser(email);
         if((usr.getRole()).equals("customer")) cusview.cusMenu(usr.getUser_id());
         else adview.adminMenu(usr.getUser_id());
    }

    public void register(String name,String email,String phone,String password){
        User user=new User(0,name,phone,email,password,"");
        int chk=userdb.checkUser(user);
        if(chk==1){
            mv.displayMsg("User Already Exists!");
            return;
        }
        int count= userdb.register(user);
        if(count==1){
            mv.displayMsg("Registered Successfully");
            User usr=userdb.getUser(email);
            if((usr.getRole()).equals("customer")) cusview.cusMenu(usr.getUser_id());
            else adview.adminMenu(usr.getUser_id());
        }else{
            mv.displayMsg("Registration failed");
        }
    }

    public List<User> getUserList(String role){
         return broadD.viewUsers(role);

    }

    public User viewProfile(int userId) {
        return broadD.viewProfile(userId);
    }
}