package instagram.Service;
import instagram.Repository.UserFollowerRepositoryImpl;
import instagram.User;
import instagram.UserFollower;

import java.util.List;

public class UserFollowerServiceImpl {
    UserFollowerRepositoryImpl followRepoUser = new UserFollowerRepositoryImpl();
    public String following(UserServiceImpl obj, String followerUsername, String followingUsername) {
        User returnfollowerUser = obj.fetchUsername(followingUsername);
        if(returnfollowerUser != null){
          User  returnfollowingUser = obj.fetchUsername(followerUsername);
            if(returnfollowingUser != null){
                UserFollower folloUser = new UserFollower(followingUsername,followerUsername);
                followRepoUser.addData(folloUser);
                return "";
            }
            else {
                return followerUsername + " follower are not exists\n";
            }
        }
        else {
            return followingUsername + " not found ";
        }
    }

    public String followerData(String username) {
        List<UserFollower> userFollo = followRepoUser.fetchFollowerData(username);

        try{
            System.out.println("You Followers ");
            for(UserFollower i : userFollo){
                if(i.getFollowingUsername().equals(username)){
                    System.out.println(i.getFolowerUserName());
                }
            }
        }
        catch (NullPointerException exception)
        {
            System.out.println("You have no follower");
        }
        return null;
    }
}
