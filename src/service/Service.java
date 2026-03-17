package service;

import entity.Post;
import entity.User;
import repository.Repository;
import util.Utils;

import java.util.Objects;

public class Service {

    private static final Repository repository = new Repository();

    public boolean regstration( String name, String username, String password ){

        User test = repository.getUserByUsername( username );

        if ( test != null ){
            return false;
        }

        User user = new User(Utils.userId++, name, username, password, "USER", false);
        repository.seveUser( user );

        return true;
    }


    public String login( String username, String password ){

        User user = repository.getUserByUsername( username );

        if ( user == null ){
            return "";
        }

        if ( user.isBlocked() ){
            return "Blocked";
        }

        if ( !Objects.equals( user.getPassword(), password ) ){
            return "";
        }


        return user.getUserRole();

    }


    public boolean addPost( String title, String description ){

        Post test = repository.getPostByTitle( title );

        if ( test != null ) {
            return false;
        }

        User user = repository.getUserByUsername( Utils.currentUsername );

        Post post = new Post(Utils.postId++, title, description, user.getId() );
        repository.savePost( post );

        return true;


    }

    public Post[] findAllPost(){
        repository.currentPostsSave();
        return repository.AllPost();
    }


    public boolean editUserProfil( String newName, String newUsername, String newPassword ) {

        User currentUser = repository.getUserByUsername( Utils.currentUsername );

        if ( currentUser == null ){
            return false;
        }

        User user = repository.getUserByUsername( newUsername );

        if ( Objects.nonNull( user ) && Objects.equals( user.getUsername(), currentUser.getUsername() ) ){
            return false;
        }

        currentUser.setName( newName );
        currentUser.setUsername( newUsername );
        currentUser.setPassword( newPassword );

        Utils.currentUsername = newUsername;

        return true;

    }


    public String BlockUser( int id ){

        User user = repository.getUserById( id );

        if ( user == null ){
            return "";
        }

        if ( Objects.equals( user.getUserRole(), "ADMIN" ) ){
            return "";
        }

        if ( Objects.equals( user.isBlocked(), false ) ){
            user.setBlocked(true);
            return "Blocked";
        }else {
            user.setBlocked(false);
            return "Unblocked";
        }
    }


    public String deleteUser(int id ){

        boolean result = repository.deleteUserId(id);

        if ( result ){
            return "Deleted";
        }else {
            return "";
        }

    }






    public User[] AllUser(){
        return repository.AllUser();
    }



    public User infoUser(){
        User user = repository.getUserByUsername( Utils.currentUsername );
        return user;
    }


    public void CallAdmin(){
        repository.addAdmin();
    }



}
