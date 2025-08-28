package instagram;

import instagram.Controller.InstagramController;

import java.util.Scanner;

public class Uiclient {
    public static void main(String[] args) {

        InstagramController instagramController = new InstagramController();
//        sign up
        instagramController.signup("anshal","anshal123@gmail.com","9932","90309");
        instagramController.signup("kriti","kriti123@gmail.com","932","9030");
        instagramController.signup("rahul","rahul123@gmail.com","930990","87630");
        System.out.println();

//        populate data
        instagramController.populateData();
        System.out.println();

//        signin
       String signinMessage = instagramController.signin("ayush","#123");
        System.out.println(signinMessage);
        System.out.println();


//        update bio
    instagramController.updateBio("ayush","hokage");
        System.out.println();


//    suggestion Create
       instagramController.suggestionCreate("ayush" , "tejjaswi_prakash","https://www.instagram.com/tejasswiprakash/");
        instagramController.suggestionCreate("anshal" , "tejjaswi","sswiprakash/");

        instagramController.showAllSuggestions();
        System.out.println();


//     Following
        instagramController.following("rahul" , "ayush");
        instagramController.following("kriti" , "ayush");
        instagramController.following("anshal" , "ayush");
        System.out.println();

//        Print Follower
        instagramController.followerPrint("ayush");

        System.out.println();

//        Following
        System.out.println(instagramController.following("ayush" , "anshal"));
        System.out.println(instagramController.following("kriti" , "anshal"));
        System.out.println(instagramController.following("rahul" , "anshal"));
        System.out.println();

//        Print Follower
       instagramController.followerPrint("anshal");



    }
}
