public class User extends Person{
    public int userAssets;

    public User() {
        name = " ";
        userAssets = 0;
    }

    public User(int userAssets)
    {
        this.userAssets = userAssets;
    }

    public int getUserAssets()
    {
        return userAssets;
    }

    public void receiveAssets(int digitalAssets)
    {
         userAssets += digitalAssets;
    }

    public void requestAssets(Admin admin, int pay)
    {
        int payAssets = admin.paymentCheck(this,pay);
        if(payAssets > 0)
        {
            receiveAssets(payAssets);
        }
        else
        {
            return;
        }
    }

    public void payAssets(int pay)
    {

    }
}
