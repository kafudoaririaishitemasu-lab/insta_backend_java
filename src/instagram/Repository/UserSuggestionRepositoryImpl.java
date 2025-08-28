package instagram.Repository;

import instagram.Suggestion;

import java.util.ArrayList;
import java.util.List;

public class UserSuggestionRepositoryImpl implements UserSuggestionRepository{
    private List<Suggestion> sugUser = new ArrayList<>();


    @Override
    public String saveSuggestion(Suggestion suggestUser) {
        sugUser.add(suggestUser);
        return "Done";
    }

    @Override
    public List<Suggestion> fetchSuggestions() {
        return sugUser;
    }

    @Override
    public Suggestion findUser(String userName) {
       for(Suggestion i : sugUser){
           if(i.getUsername().equals(userName)){
               return i;
           }
       }
       return null;
    }

}
