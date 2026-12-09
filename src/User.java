public class User extends Person{
    private int userAssets;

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

    public boolean checkUserAssets(int reserve)
    {
        if( reserve > 0 && userAssets >= reserve)
            return true;
        else
            return false;
    }

    public void decreaseUserAssets(int reserve)
    {
        userAssets -= reserve;
        System.out.println("[사용자] 현재 보유 자산은 " + userAssets + "입니다");
    }

    public void returnAssets(Admin admin, int assets)
    {
        if(checkUserAssets(assets) == true)
        {
            admin.getAssetsBack(assets);
            decreaseUserAssets(assets);
            System.out.println("반환이 완료되었습니다.");
        }
        else
            {
                System.out.println("반환이 거부되었습니다.");
            }
        }
    }
