package instagram.Repository;

import instagram.User;
import instagram.UserFollower;

import java.util.List;

public interface UserFollowerRepository {
    UserFollower addData(UserFollower user);
    List<UserFollower> fetchFollowerData(String username);
}
