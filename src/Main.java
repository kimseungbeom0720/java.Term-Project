public class Main {
    public static void main()
    {
        Admin admin = new Admin(100,100);

        User user = new User(0);
        user.requestAssets(admin, 100);
        user.returnAssets(admin, 100);
        System.out.println("관리자의 최종 자산은 " + admin.getDigitalAssets() + "개 입니다.");
        System.out.println("사용자의 최종 자산은 " + user.getUserAssets() + "개 입니다.");
        System.out.println("전체 자산은 " + admin.assets + "개 입니다.");
    }
}