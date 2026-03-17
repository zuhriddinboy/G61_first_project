package entity;

public class Post {

    private int id;
    private String title;
    private String description;
    private int userId;

    public Post(int id, String title, String description, int userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getUserId() {
        return userId;
    }


    @Override
    public String toString() {
        return "Id: " + getId() + " | "
                + "Title: " + getTitle() + " | "
                + "Description: " + getDescription()
                + " | " + "UserId: " + getUserId();
    }
}
