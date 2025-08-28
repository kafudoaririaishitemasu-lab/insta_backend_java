package instagram.Service;

public interface SuggestionService {
   String createSuggestion(String adminuserName ,String suggestionUserName,String userUrl, UserServiceImpl user);
    String createUSerOrCheckUSer(UserServiceImpl user , String userName ,String userUrl);

    void showAllSuggestions();
}
