package model;

import resources.Addons_tracker;
import resources.Feedback;
import resources.Subscription;

import java.sql.*;

public class CustomerDao implements CustomerDaoInterface{
    DbConnection db=new DbConnection();
    @Override
    public int subscribe(Subscription sub) {
        String query="insert into subscription(user_id,plan_id,end_date,status) values(?,?,?,?)";
        try(Connection con=db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,sub.getUser_id());
            ps.setInt(2,sub.getPlan_id());
            ps.setNull(3, Types.VARCHAR);
            ps.setBoolean(4,true);
            if(!sub.getEnd_date().isEmpty()){
                ps.setString(3, sub.getEnd_date());
            }
            int n=ps.executeUpdate();
            if(n==1){
                return 1;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }
    @Override
    public int addBooster(Addons_tracker tracker){
        String query="insert into Addons_tracker(user_id,addOns_id) values(?,?)";
        try(Connection con=db.getConnection();
            PreparedStatement ps= con.prepareStatement(query)){
            ps.setInt(1,tracker.getUser_id());
            ps.setInt(2,tracker.getAddons_id());
            return ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int addFeedback(Feedback fd) {
        String query="insert into feedback(user_id,msg) values(?,?)";
        try(Connection con= db.getConnection();
        PreparedStatement ps=con.prepareStatement(query)) {
            ps.setInt(1,fd.getUser_id());
            ps.setString(2,fd.getMsg());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
