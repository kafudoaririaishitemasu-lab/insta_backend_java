package instagram;

public class Suggestion  {
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProfilephotourl() {
        return profilephotourl;
    }

    public void setProfilephotourl(String profilephotourl) {
        this.profilephotourl = profilephotourl;
    }

    private String username;
    private String profilephotourl;

    public Suggestion(String username, String profilephotourl) {
        this.username = username;
        this.profilephotourl = profilephotourl;
    }
}

