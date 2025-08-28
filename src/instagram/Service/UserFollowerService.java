package instagram.Service;

import instagram.UserFollower;

public interface UserFollowerService {
    String  following(UserServiceImpl obj, String followerUsername, String followingUsername);
   UserFollower followerData(String username);
}
