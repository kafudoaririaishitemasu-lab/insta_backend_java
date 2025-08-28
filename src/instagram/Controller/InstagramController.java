package instagram.Controller;
import instagram.Service.UserFollowerServiceImpl;
import instagram.Suggestion;
import instagram.User;
import instagram.Service.UserServiceImpl;
import instagram.Service.SuggestionServiceImpl;

public class InstagramController {
    UserServiceImpl obj = new UserServiceImpl();
    SuggestionServiceImpl suggestionuser = new SuggestionServiceImpl();
    UserFollowerServiceImpl userFollower = new UserFollowerServiceImpl();
    public User signup(String username , String email , String phone , String password)
    {
        return obj.signup(username,email,phone,password);
    }
    public String signin(String username , String password)
    {
        return obj.signin(username,password);
    }
    public User updateBio(String username , String bio )
    {
        return obj.updatebio(username,bio);
    }
    public Suggestion suggestion(String username)
    {
        return new Suggestion(username,"profile_photo");
    }

    public String suggestionCreate(String adminuserName ,String suggestionUserName, String suggestionUserUrl) {
       return suggestionuser.createSuggestion(adminuserName,suggestionUserName,suggestionUserUrl, obj);
    }
    public void populateData() {
        obj.populateData();
    }

    public String following(String followerUsername, String followingUsername) {
        return userFollower.following(obj , followerUsername ,followingUsername);
    }
    public String followerPrint(String username){
        return userFollower.followerData(username);
    }
    public void showAllSuggestions(){
        suggestionuser.showAllSuggestions();
    }
}