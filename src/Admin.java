public class Admin extends Person{
    private int digitalAssets;
    public int assets;

    public Admin() {
        digitalAssets = 0;
        assets = 0;
    }

    public Admin(int digitalAssets, int assets) {
        this.digitalAssets = digitalAssets;
        this.assets = assets;
    }

    public void print() {
        System.out.println(digitalAssets);
        System.out.println(assets);
    }

    public int pay(int digitalAssets) {

    }


}
