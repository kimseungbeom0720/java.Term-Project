public class Admin {
    private int digitalAssets;
    public int assets;
    public int userAssets;


    public Admin() {
        digitalAssets = 0;
        assets = 0;
        userAssets = 0;
    }

    public Admin(int digitalAssets, int assets, int userAssets) {
        this.digitalAssets = digitalAssets;
        this.assets = assets;
        this.userAssets = userAssets;
    }

    public void print() {
        System.out.println(digitalAssets);
        System.out.println(assets);
        System.out.println(userAssets);
    }


}
