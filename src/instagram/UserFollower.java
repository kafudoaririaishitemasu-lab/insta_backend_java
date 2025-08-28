package instagram;

public class UserFollower {
    private String followingusername;
    private String folowerUserName;

    public UserFollower(String followingUsername, String folowerUserName) {
        this.followingusername = followingUsername;
        this.folowerUserName = folowerUserName;
    }

    public String getFollowingUsername() {
        return followingusername;
    }

    public void setfollowingUsername(String followingusername) {
        this.followingusername = followingusername;
    }

    public String getFolowerUserName() {
        return folowerUserName;
    }

    public void setFolowerUserName(String folowerUserName) {
        this.folowerUserName = folowerUserName;
    }
}

