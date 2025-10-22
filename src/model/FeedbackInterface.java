package model;

import resources.Feedback;

import java.sql.SQLException;
import java.util.List;

public interface FeedbackInterface {
    public List<Feedback> displayFeedback(int userId) throws SQLException;
    public List<Feedback> displayFeedback();
}
