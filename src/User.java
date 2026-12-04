public class User extends Person{
    public int userAssets;

    public User() {
        name = " ";
        userAssets = 0;
    }

    public User(int userAssets) {
        this.userAssets = userAssets;
    }

    public void print() {
        System.out.println(userAssets);
    }
}
