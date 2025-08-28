package instagram.Service;

import instagram.Suggestion;
import instagram.Repository.UserSuggestionRepositoryImpl;
import instagram.User;

import java.util.List;

public class SuggestionServiceImpl implements SuggestionService{

    UserSuggestionRepositoryImpl saveDataUser = new UserSuggestionRepositoryImpl();
    @Override
    public String createSuggestion(String adminUserName , String suggestuserName ,String userUrl, UserServiceImpl user) {
        User returnUserValue = user.fetchUsername(adminUserName);
        if(returnUserValue != null) {
            boolean returnRolevalue = user.fetchUserRole(returnUserValue);
            if (returnRolevalue == true) {
                createUSerOrCheckUSer(user,suggestuserName,userUrl);
                     return "Suggestions are created";
            }
            else {
                System.out.println("You cannot make suggestion");
            }
            }
            return null;
        }

    @Override
    public String createUSerOrCheckUSer(UserServiceImpl user ,String suggestuserName,String userUrl) {
        User returnUserValue = user.fetchUsername(suggestuserName);
        Suggestion returnSuggestUserValue = saveDataUser.findUser(suggestuserName);
        if(returnUserValue == null){
          if(returnSuggestUserValue == null){
              user.signup(suggestuserName,"098","992890", suggestuserName + "@gmail.com");
              Suggestion suugestionUser = new Suggestion(suggestuserName,userUrl);
              saveDataUser.saveSuggestion(suugestionUser);
              return "Suggestion added";
          }
        }
        else{
            if(returnSuggestUserValue == null){
                Suggestion suugestionUser = new Suggestion(suggestuserName,userUrl);
                saveDataUser.saveSuggestion(suugestionUser);
                return "Suggestion added";
            }
        }
         return null;
    }

    @Override
    public void showAllSuggestions() {
        List<Suggestion> printSuggestions = saveDataUser.fetchSuggestions();
        for(Suggestion i : printSuggestions){
            System.out.println(i.getUsername());
            System.out.println(i.getProfilephotourl());
        }
    }
}
