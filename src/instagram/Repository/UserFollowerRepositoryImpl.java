package instagram.Repository;
import instagram.User;
import instagram.UserFollower;

import java.util.ArrayList;
import java.util.List;

public class UserFollowerRepositoryImpl implements UserFollowerRepository {
    private List<UserFollower> followerRepo = new ArrayList<>();


    @Override
    public UserFollower addData(UserFollower user) {
        followerRepo.add(user);
        return user;
    }

    @Override
    public List<UserFollower> fetchFollowerData(String username) {

        for(UserFollower i : followerRepo){
            if(i.getFollowingUsername().equals(username)){
                return followerRepo;
            }
        }
        return null;
    }
}
