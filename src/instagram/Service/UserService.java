package instagram.Service;

import instagram.User;

import java.util.List;

public interface UserService {
    User signup(String username , String email , String phone , String password);
    String signin(String username , String password );
    User updatebio(String username ,String bio );
     User fetchUsername(String userName);

     boolean fetchUserRole(User user);


    void populateData();

}

