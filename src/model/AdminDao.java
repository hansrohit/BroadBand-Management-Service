package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import resources.*;

public class AdminDao implements AdminDaoInterface{
    DbConnection db= new DbConnection();

    @Override
    public int createPlan(Plan plan) {
        String query = "insert into plans(plan_type,price,speed,data_limit,validity)" +
                "values(?,?,?,?,?)";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setString(1,plan.getPlan_type());
            ps.setInt(2,plan.getPrice());
            ps.setInt(3,plan.getSpeed());
            ps.setNull(4,Types.INTEGER);
            ps.setNull(5,Types.INTEGER);
            if(plan instanceof PrepaidPlan) {
                ps.setInt(4, ((PrepaidPlan) plan).getData_limit());
                ps.setInt(5,((PrepaidPlan) plan).getValidity());
            }
            else if(plan instanceof PostpaidPlan){
                ps.setInt(4,((PostpaidPlan) plan).getData_limit());
            }
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public void managePlan(Plan plan) {
        String query="update plans set price=?,speed=?,data_limit=?,validity=?,status=? where plan_id=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,plan.getPrice());
            ps.setInt(2,plan.getSpeed());
            ps.setNull(3,Types.INTEGER);
            ps.setNull(4,Types.INTEGER);
            ps.setBoolean(5,plan.getStatus());
            ps.setInt(6,plan.getPlan_id());
            if("prepaid".equals(plan.getPlan_type())){
                ps.setInt(3,((PrepaidPlan)plan).getData_limit());
                ps.setInt(4,((PrepaidPlan)plan).getValidity());
            }
            else if("postpaid".equals(plan.getPlan_type())){
                ps.setInt(3,((PostpaidPlan)plan).getData_limit());
            }
            int n=ps.executeUpdate();
            if(n==1){
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int checkPlan(Plan plan) {
        String query="select plan_id from plans where plan_type=? AND price=? AND speed=? AND data_limit=? AND validity=? and status=true";
        try(Connection con=db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)) {
            ps.setString(1,plan.getPlan_type());
            ps.setInt(2,plan.getPrice());
            ps.setInt(3,plan.getSpeed());
            ps.setNull(4,Types.INTEGER);
            ps.setNull(5,Types.INTEGER);
            if(plan instanceof PrepaidPlan){
                ps.setInt(4,((PrepaidPlan) plan).getData_limit());
                ps.setInt(5,((PrepaidPlan) plan).getValidity());
            }
            else if(plan instanceof PostpaidPlan){
                ps.setInt(4,((PostpaidPlan) plan).getData_limit());
            }
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                return 1;
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public int deletePlan(int plan_id) {
        String query="update plans set status=? where plan_id=?";
        try(Connection con=db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setBoolean(1,false);
            ps.setInt(2,plan_id);
            int n=ps.executeUpdate();
            if(n==1){
                return 1;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public Plan getSpecificPlan(int plan_id){
        String query="select * from plans where plan_id=? AND status=true";
        try(Connection con=db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,plan_id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                if("prepaid".equals(rs.getString("plan_type"))){
                    return new PrepaidPlan(rs.getInt(1),rs.getString(2),
                            rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getBoolean(7));
                }
                else{
                    return new PostpaidPlan(rs.getInt(1),rs.getString(2),
                            rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getBoolean(7));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public Plan getSpecificPlan2(int plan_id){
        String query="select * from plans where plan_id=?";
        try(Connection con=db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,plan_id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                if("prepaid".equals(rs.getString("plan_type"))){
                    return new PrepaidPlan(rs.getInt(1),rs.getString(2),
                            rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getBoolean(7));
                }
                else{
                    return new PostpaidPlan(rs.getInt(1),rs.getString(2),
                            rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getBoolean(7));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public List<Plan> getAllPlan(){
        String query="select * from plans";
        List<Plan> pl=new ArrayList<>();
        try(Connection con=db.getConnection();
            Statement st=con.createStatement()){
            ResultSet rs=st.executeQuery(query);
            while(rs.next()){
                if("prepaid".equals(rs.getString("plan_type"))){
                    pl.add( new PrepaidPlan(rs.getInt(1),rs.getString(2),
                            rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getInt(6),rs.getBoolean(7))
                );}
                else{
                    pl.add( new PostpaidPlan(rs.getInt(1),rs.getString(2),
                            rs.getInt(3),rs.getInt(4),rs.getInt(5),rs.getBoolean(6)));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return pl;
    }

    @Override
    public int updateBill(Billings b) {
        String query="update billings set price=?,status=? where subscription_id=?";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query);){
            ps.setInt(1,b.getPrice());
            ps.setBoolean(2,b.getStatus());
            ps.setInt(3,b.getSub_id());
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int addBooster(DataAddOns d) {
        String query="insert into add_ons(data,price) values(?,?)";
        try(Connection con=db.getConnection();
        PreparedStatement ps= con.prepareStatement(query)){
            ps.setInt(1,d.getData());
            ps.setInt(2,d.getPrice());
            return ps.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int chkBooster(DataAddOns d) {
        String query="select * from add_ons where price=? AND Data=? AND status=true";
        try(Connection con=db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,d.getPrice());
            ps.setInt(2,d.getData());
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

    public List<SubTracker> getListSubTracker() {
        String query="select * from subscription_tracker";
        List<SubTracker> subTrackers=new ArrayList<>();
        try(Connection con= db.getConnection();
            Statement st=con.createStatement()){
            ResultSet rs= st.executeQuery(query);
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
    public List<Subscription> viewSubscription(){
        List<Subscription> subscriptions=new ArrayList<>();
        String query="select * from subscription";
        try(Connection con= db.getConnection();
            Statement st= con.createStatement();
            ResultSet rs=st.executeQuery(query)){;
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
