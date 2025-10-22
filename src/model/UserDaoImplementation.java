package model;

import resources.Subscription;
import resources.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImplementation implements UserDaoInterface{
    static DbConnection db=new DbConnection();
    @Override
    public int login(String email,String password) {
        String query="select email,password from users where email=? AND password=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setString(1,email);
            ps.setString(2,password);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return 1;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int register(User us){
        String query="insert into users(name,phone,email,password) values(?,?,?,?)";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setString(1,us.getName());
            ps.setString(2,us.getPhone());
            ps.setString(3,us.getEmail());
            ps.setString(4,us.getPassword());
            int count =ps.executeUpdate();
            if(count>0) return 1;
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int checkUser(User user) {
        String query="select email from users where email=?";
        try(Connection con=db.getConnection();
            PreparedStatement ps= con.prepareStatement(query)){
            ps.setString(1,user.getEmail());
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return 1;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public User getUser(String email){
        String query="select * from users where email=?";
        try(Connection con=db.getConnection();
            PreparedStatement ps= con.prepareStatement(query)){
            ps.setString(1,email);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int user_id=rs.getInt("user_id");
                String name=rs.getString("name");
                String phone=rs.getString("phone");
                String mail=rs.getString("email");
                String pass=rs.getString("password");
                String role=rs.getString("role");
                return new User(user_id,name,phone,email,pass,role);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }


    @Override
    public List<Subscription> viewSubscription(int userId) {
        List<Subscription> subscriptions=new ArrayList<>();
        String query="select * from subscription where user_id=?";
        try(Connection con= db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int user_id=rs.getInt(1);
                int sub_id=rs.getInt(2);
                int plan_id=rs.getInt(3);
                String stDate=rs.getString(4);
                String endDate=rs.getString(5);
                boolean status=rs.getBoolean(6);
                subscriptions.add(new Subscription(sub_id,user_id,plan_id,stDate,endDate,status));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return subscriptions;
    }


}
