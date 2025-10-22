package model;

import resources.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BroadBandDao implements BroadBandInterface{
    DbConnection db=new DbConnection();
    public int chkBillStatus(int userid){
        String query="select * from billings where user_id=? AND status=false";
        try(Connection con=db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userid);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return rs.getInt("subscription_id");
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public Subscription getSubscription(int userid) {
        String query="select * from subscription where user_id=? AND status=true";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userid);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                System.out.println(rs.getInt(1));
                return new Subscription(
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getInt(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getBoolean(6)
                );
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int updateSubscription(Subscription sub) {
        String query="update subscription set status=?, end_date=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setBoolean(1, sub.getStatus());
            ps.setString(2,sub.getEnd_date());
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<Plan> displayPlans() {
        List<Plan> pl=new ArrayList<>();
        String query="select * from plans where status=true";
        try(Connection con= db.getConnection();
            Statement st= con.createStatement()) {
            ResultSet rs=st.executeQuery(query);
            while(rs.next()){
                int id=rs.getInt(1);
                String type=rs.getString(2);
                int price=rs.getInt(3);
                int speed=rs.getInt(4);
                int data_limit=rs.getInt(5);
                    int validity = rs.getInt(6);
                if(type.equals("prepaid")) {
                    pl.add(new PrepaidPlan(id,type,price,speed,data_limit,validity,true));
                }
                else{
                    pl.add(new PostpaidPlan(id,type,price,speed,data_limit,true));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return pl;
    }

    @Override
    public User viewProfile(int userId) {
        String query="select * from users where user_id=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new User(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int generateBill(Billings bill) {
        String query="insert into billings(user_id,subscription_id,price,status) values(?,?,?,?)";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,bill.getUser_id());
            ps.setInt(2,bill.getSub_id());
            ps.setInt(3,bill.getPrice());
            ps.setBoolean(4,bill.getStatus());
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<DataAddOns> viewDataBoosters() {
        List<DataAddOns>dataAddOns=new ArrayList<>();
        String query="select * from add_ons where status=true";
        try(Connection con=db.getConnection();
        Statement stmt= con.createStatement()){
            ResultSet rs=stmt.executeQuery(query);
            while(rs.next()){
                dataAddOns.add(new DataAddOns(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getBoolean(4)));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return dataAddOns;
    }

    @Override
    public Plan getSpecificPlan(int planid) {
        String query="select * from plans where plan_id=?";
        try(Connection con= db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)) {
            ps.setInt(1,planid);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int id=rs.getInt(1);
                String type=rs.getString(2);
                int price=rs.getInt(3);
                int speed=rs.getInt(4);
                int data_limit=rs.getInt(5);
                int validity = rs.getInt(6);
                if(type.equals("prepaid")) {
                    return (new PrepaidPlan(id,type,price,speed,data_limit,validity,true));
                }
                else{
                     return (new PostpaidPlan(id,type,price,speed,data_limit,true));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public DataAddOns getSpecificBooster(int addId) {
        String query="select * from add_ons where addOns_id=?";
        try(Connection con=db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,addId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new DataAddOns(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getBoolean(4));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public SubTracker getSpecificSubTracker(int subId) {
        String query="select * from subscription_Tracker where subscription_id=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,subId);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                return (new SubTracker(rs.getInt(1),rs.getInt(2),
                        rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getBoolean(6)));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<SubTracker> getListSubTracker(int UserId) {
        String query="select * from subscription_tracker where user_id=?";
        List<SubTracker> subTrackers=new ArrayList<>();
        try(Connection con= db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,UserId);
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                subTrackers.add(new SubTracker(rs.getInt(1),rs.getInt(2),
                        rs.getInt(3),rs.getInt(5),rs.getInt(4),rs.getBoolean(6)));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return subTrackers;
    }

    @Override
    public Billings getSpecificBill(int subId) {
        String query="select * from billings where subscription_id=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps= con.prepareStatement(query)) {
            ps.setInt(1,subId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return new Billings(rs.getInt("bill_id"),rs.getInt("user_id"),rs.getInt("subscription_id"),rs.getInt("price"),rs.getBoolean("status"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public int createSubTracker(SubTracker subTracker) {
        String query="insert into subscription_Tracker(user_id,subscription_id,data_addons,data_usage,status) values(?,?,?,?,?)";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,subTracker.getUser_id());
            ps.setInt(2,subTracker.getSub_id());
            ps.setInt(3,subTracker.getData_addons());
            ps.setInt(4,subTracker.getData_usage());
            ps.setBoolean(5,subTracker.getStatus());
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int updateSubTracker(SubTracker subTracker) {
        String query="update subscription_Tracker set user_id=?,subscription_id=?,data_addons=?,data_usage=?,status=? where subTracker_Id=?";
        try(Connection con= db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,subTracker.getUser_id());
            ps.setInt(2,subTracker.getSub_id());
            ps.setInt(3,subTracker.getData_addons());
            ps.setInt(4,subTracker.getData_usage());
            ps.setBoolean(5,subTracker.getStatus());
            ps.setInt(6,subTracker.getSubTracker_id());
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    public List<Addons_tracker> viewBoosterTracker(int userId){
        List<Addons_tracker> addonsTrackers=new ArrayList<>();
        String query="select * from addOns_Tracker where user_id=?";
        try(Connection con=db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                addonsTrackers.add(new Addons_tracker(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getBoolean(4)));
            }
        }
        catch (SQLException  e){
            e.printStackTrace();
        }
        return addonsTrackers;
    }

    public List<User> viewUsers(String role) {
        List<User> userList=new ArrayList<>();
        String query="select * from users where role=?";
        try(Connection con= db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setString(1,role);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                 userList.add(new User(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6)));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return userList;
    }

    public List<Billings> viewBills(int userId){
        List<Billings> billingsList=new ArrayList<>();
        String query="select * from  billings where user_id=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userId);
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                billingsList.add(new Billings(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getInt(4),rs.getBoolean(5)));
            }
        } catch (SQLException  e) {
            throw new RuntimeException(e);
        }
        return billingsList;
    }
    public List<Billings> viewBills(){
        List<Billings> billingsList=new ArrayList<>();
        String query="select * from  billings";
        try(Connection con= db.getConnection();
            Statement ps=con.createStatement()){
            ResultSet rs= ps.executeQuery(query);
            while(rs.next()){
                billingsList.add(new Billings(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getInt(4),rs.getBoolean(5)));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return billingsList;
    }
}