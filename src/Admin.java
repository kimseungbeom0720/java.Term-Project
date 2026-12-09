public class Admin extends Person{
    private int digitalAssets;
    public int assets;

    public Admin()
    {
        digitalAssets = 0;
        assets = 0;
    }

    public Admin(int digitalAssets, int assets)
    {
        this.digitalAssets = digitalAssets;
        this.assets = assets;
    }

    public void print()
    {
        System.out.println(digitalAssets);
        System.out.println(assets);
    }


    public int getDigitalAssets()
    {
        return digitalAssets;
    }

    public void getAssetsBack(int userAssets)
    {
        digitalAssets += userAssets;
    }

    public boolean checkdigitalAssets(int userAssets)
    {
        if( userAssets > 0  && digitalAssets >= userAssets)
            return true;
        else
            return false;
    }

    public void paymentAssets(int assets)
    {
        digitalAssets -= assets;
        System.out.println("[관리자] 현재 보유 자산은 " + digitalAssets + "입니다");
    }

    public int paymentCheck(User user, int assets)
    {
        if ( checkdigitalAssets(assets) == false)
        {
            System.out.println("지급이 거절되었습니다.");
            return 0;
        }

        paymentAssets(assets);
        return assets;
    }

}
