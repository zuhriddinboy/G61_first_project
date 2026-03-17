package controller;

import entity.Post;
import entity.User;
import service.Service;
import util.Utils;

import java.sql.SQLOutput;
import java.util.Objects;

import static util.Utils.*;

public class MainController {

    public static final Service service = new Service();

    public void start(){
        service.CallAdmin();

        while (true) {

            System.out.println("""
                1. Sign in
                2. Sign up
                0. Exit
                """);

            System.out.print("Choose one: "); int tanlov = scannerNum.nextInt();

            switch (tanlov) {
                case 1 -> { logIn(); }
                case 2 -> { regstration(); }
                case 0 -> { return; }
            }

        }


    }

    private void regstration() {

        System.out.print("Enter your name: "); String name = scannerStr.nextLine();
        System.out.print("Create username: "); String username = scannerStr.nextLine();
        System.out.print("Create password: "); String password = scannerStr.nextLine();

        boolean result = service.regstration(name, username, password);

        if ( result ){
            System.out.println("✅ Secessfully regstrated");
        }else {
            System.out.println("User already exist");
        }

    }

    private void logIn() {

        System.out.print("Enter your username: "); String username = scannerStr.nextLine();
        System.out.print("Enter your password: "); String password = scannerStr.nextLine();
        String result = service.login(username, password);

        if ( Objects.equals( result, "Blocked" ) ){
            System.out.println("sorry, you are blocked");
        }else if (Objects.equals( result, "USER" )){
            System.out.println("🫠 Welcome USER");
            currentUsername = username;
            userMenu();
        }else if ( Objects.equals( result, "ADMIN" ) ){
            System.out.println("😎 Welcome ADMIN");
            adminMenu();
        }else {
            System.out.println("Username or password id wrong, try again");
        }

    }

    private void adminMenu() {

        while (true){
            System.out.println("""
                1. Show Users
                2. User block
                3. User unblock
                4. User delete
                5. View profile
                0. Log out""");

            System.out.print("Choose one: "); int tanlov = scannerNum.nextInt();

            switch ( tanlov ) {
                case 1 -> { showUser(); }
                case 2 -> { userBlock(); }
                case 3 -> { userBlock(); }
                case 4 -> { deleteUser(); }
                case 5 -> { viewProfile(); }
                case 0 -> { return; }
            }
        }
    }

    private void deleteUser() {

        while (true) {

            showUser();

            System.out.println("""
                    1. Delete USER
                    0. Back""");

            System.out.print("Choose one: "); int tanlov = scannerNum.nextInt();

            switch (tanlov){
                case 1 -> {delete();}
                case 0 -> {return;}
            }
        }
    }

    public void delete(){
        System.out.print("Enter delet userId: "); int id = scannerNum.nextInt();

        String result = service.deleteUser(id);

        if ( Objects.equals( result, "Deleted" ) ){
            System.out.println("USER deleted");
        }else {
            System.out.println("USER not deleted");
        }

    }




    private void userBlock() {

        System.out.print("Enter userBlock id: "); int id = scannerNum.nextInt();

        String result = service.BlockUser(id);

        if ( Objects.equals( result, "Blocked" ) ){
            System.out.println("😞 USER blocked");
        }else {
            System.out.println("😊 USER unblocked");
        }
    }

    private void showUser() {

        User cerrentUser = service.infoUser();

        int index = 1;

        User[] users = service.AllUser();

        for (User user : users ){

            if ( Objects.nonNull( user ) && Objects.equals( user.getUserRole(), "USER" ) ){
                System.out.println( index + ". " + user );
                index++;
            }
        }
    }

    private void userMenu() {

        while (true) {

            System.out.println("""
                    1. Add Post
                    2. Show Posts
                    3. View Profile
                    0. Log out""");

            System.out.print("Choose one: "); int tanlov = scannerNum.nextInt();

            switch ( tanlov ) {
                case 1 -> { addPost(); }
                case 2 -> { showPost(); }
                case 3 -> { viewProfile(); }
                case 0 -> { return; }
            }


        }

    }

    private void viewProfile() {

        while (true) {

            User user = service.infoUser();
            System.out.println( user.toString() );

            System.out.println("""
                    1. Edit Profile
                    0. Back""");

            System.out.print("Choose one: "); int tanlov = scannerNum.nextInt();

            switch ( tanlov ) {
                case 1 -> { editProfil(); }
                case 0 -> { return; }
            }

        }

    }


    private void editProfil() {

        System.out.print("Enter edit name: "); String name = scannerStr.nextLine();
        System.out.print("Enter edit username: "); String username = scannerStr.nextLine();
        System.out.print("Enter edit password: "); String password = scannerStr.nextLine();


        boolean result = service.editUserProfil(name, username, password);

        if ( result ){
            System.out.println("✅ Sucessfully profil edit");
        }else {
            System.out.println("❌ this username already exist");
        }


    }



    private void showPost() {

        Post[] posts = service.findAllPost();

        for ( int i = 0; i < posts.length; i++ ){
            if ( Objects.nonNull( posts[i] ) ){
                System.out.println( (i+1) + ". " + posts[i].toString() );
            }
        }

    }

    private void addPost() {

        System.out.print("Post title: "); String title = scannerStr.nextLine();
        System.out.print("Post description: "); String description = scannerStr.nextLine();

        boolean result = service.addPost(title, description);

        if ( result ){
            System.out.println("Post added");
        }else {
            System.out.println("Post already exist");
        }
    }




}
