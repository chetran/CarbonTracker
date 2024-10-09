import ApiManager.CarbonFileManager;
import ApiManager.DBWrapper;

import java.io.File;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) throws Exception {
        DBWrapper db = new DBWrapper();
        Connection conn = db.connection();

        DatabaseMetaData metaData = conn.getMetaData();
        ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});
        if (tables.next()) {
            String query = "SELECT * FROM Cars";
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            ResultSet res = preparedStatement.executeQuery();
            if (res.next()) {
                new CTController(CarbonFileManager.getApi(), db);
            } else {
                System.out.println("Need to retrieve all data. Please wait...");
                DBWrapper.loadVehicles();
                System.out.println("All cars loaded, re-run main");
                File theDir = new File("assets/images/profilePictures");
                if (!theDir.exists()){
                    theDir.mkdirs();
                }
            }
        } else {
            System.out.println("You need to run: ../sql/run.sql, make sure username/password is correct in DBWrapper");
        }

    }
}
