package model;

import resources.Feedback;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDao implements FeedbackInterface{
    DbConnection db=new DbConnection();
    @Override
    public List<Feedback> displayFeedback(int userId){
        List<Feedback> l=new ArrayList<>();
        String query="select * from feedback where user_id=?";
        try(Connection con=db.getConnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,userId);
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                l.add(new Feedback(rs.getInt(1),rs.getInt(2),rs.getString(3)));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return l;
    }

    @Override
    public List<Feedback> displayFeedback() {
        List<Feedback> l=new ArrayList<>();
        String query="select * from feedback";
        try(Connection con=db.getConnection();
            Statement st=con.createStatement()){
            ResultSet rs= st.executeQuery(query);
            while(rs.next()){
                l.add(new Feedback(rs.getInt(1),rs.getInt(2),rs.getString(3)));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return l;
    }
}
