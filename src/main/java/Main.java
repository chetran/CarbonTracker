import ApiManager.CarbonFileManager;
public class Main {
    public static void main(String[] args) {
        try {
            new CTController(CarbonFileManager.getApi());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
