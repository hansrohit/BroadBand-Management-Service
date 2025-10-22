package model;

import resources.Addons_tracker;
import resources.Feedback;
import resources.Plan;
import resources.Subscription;

public interface CustomerDaoInterface {
    public int subscribe(Subscription sub);
    public int addBooster(Addons_tracker tracker);
    public int addFeedback(Feedback fd);
}
