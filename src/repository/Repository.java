package repository;

import entity.Post;
import entity.User;
import util.Utils;

import java.util.Arrays;
import java.util.Objects;

public class Repository {

    User[] usersArray = new User[20];
    private int userIndex = 0;

    Post[] postsArray = new Post[30];
    private int postIndex = 0;

    Post[] currentPostArray = new Post[10];
    private int currentPostIndex = 0;



    public void seveUser( User user ){

        if ( usersArray.length == userIndex ){
            usersArray = Arrays.copyOf( usersArray, usersArray.length + 10 );
        }

        usersArray[userIndex++] = user;
    }


    public User getUserByUsername( String username ){

        for ( User user1 : usersArray ){

            if (Objects.nonNull(user1) && Objects.equals(user1.getUsername(), username)){
                return user1;
            }
        }
        return null;
    }

    public void savePost( Post post ){

        if ( postsArray.length == postIndex ){
            postsArray = Arrays.copyOf( postsArray, postsArray.length +10 );
        }

        postsArray[postIndex++] = post;
    }


    public Post getPostByTitle( String title ){

        for ( Post post: postsArray ){

            if ( post != null && Objects.equals( post.getTitle(), title )){
                return post;
            }
        }
        return null;
    }


    public void currentPostsSave(){

        User user = getUserByUsername( Utils.currentUsername );

        for ( Post post : postsArray ){
            if ( Objects.nonNull( post ) && Objects.equals( post.getUserId(), user.getId() ) ){

                if ( postsArray.length == currentPostIndex ){
                    currentPostArray = Arrays.copyOf( currentPostArray, currentPostArray.length + 10 );
                }

                currentPostArray[currentPostIndex++] = post;
            }
        }
    }



    public User getUserById( int id ){
        for ( User user : usersArray ){
            if ( Objects.nonNull( user ) && Objects.equals( user.getId(), id ) ){
                return user;
            }
        }
        return null;
    }



    public boolean deleteUserId( int id ){

        User user = getUserByUsername( Utils.currentUsername );

        for (int i = 0; i < userIndex; i++) {

            if ( Objects.nonNull( usersArray[i] ) && Objects.equals( id, usersArray[i].getId() ) ){

                for (int j = i; j < userIndex - 1; j++) {
                    usersArray[j] = usersArray[j + 1];
                }

                usersArray[ --userIndex ] = null;
                return true;

            }
        }

        return false;

    }





    public Post[] AllPost(){
        return this.currentPostArray;
    }

    public User[] AllUser(){
        return this.usersArray;
    }



    public void addAdmin(){
        User admin = new User(Utils.userId++, "Zuhriddin", "@zuhriddin", "Cat", "ADMIN", false);
        usersArray[userIndex++] = admin;
    }
}
