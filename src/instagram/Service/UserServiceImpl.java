package instagram.Service;

import instagram.Repository.Repository;
import instagram.User;

public class UserServiceImpl implements UserService {
    Repository userobj = new Repository();
    @Override
    public User signup(String username , String email , String phone , String password) {
       User user = new User(username,password,phone,email,"User");
       userobj.saveUser(user);
        System.out.println("you successfully registered " + username);
       return user;
    }

    @Override
    public String signin(String username , String password) {
     boolean value = userobj.fetchData(username,password);
      if(value)
      {
          return username + " You logged in Succesfully";
      }
      return "Wrong Username or Password";
    }

    @Override
    public User updatebio(String username , String bio) {
      User value = userobj.findUser(username);
      if(value != null){
        value.setBio(bio);
          System.out.println("Bio Successfully Updated");
      }
      else
      {
          System.out.println("User name is not valid");
      }
      return null;
    }


    @Override
    public User fetchUsername(String userName) {
        User returnValue = userobj.findUser(userName);
        if(returnValue != null){
            return returnValue;
        }
        else {
            return null;
        }
    }

    @Override
    public boolean fetchUserRole(User user) {
        User returnValue = userobj.findRole(user);
        if(returnValue != null) {
            return true;
        }
        else{
            return false;
        }
    }


    @Override
    public void populateData() {
        User ayush = new User("ayush" ,"#123","9939180672" ,"ayush123@gmail.com","ADMIN");
        userobj.saveUser(ayush);

    }
}
