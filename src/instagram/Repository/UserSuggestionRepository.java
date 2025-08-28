package instagram.Repository;

import instagram.Suggestion;

import java.util.List;

public interface UserSuggestionRepository {
    String saveSuggestion(Suggestion suggestUser);

    List<Suggestion> fetchSuggestions();

    Suggestion findUser(String userName);
}
