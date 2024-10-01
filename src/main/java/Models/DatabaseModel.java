package Models;

import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseModel {
    private DBWrapper db;
    public DatabaseModel(DBWrapper db) {
        this.db = db;
    }
        public int getTotalEmissionPerType (String username, String type)
        {
            Integer emission = 0;
            Connection conn = db.connection();
            String query = "SELECT username,estimation FROM EstimationHistory WHERE username = ? AND  type = ? GROUP BY (username, estimation)";
            try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, type);
                ResultSet rs = preparedStatement.executeQuery();
                while(rs.next())
                {
                    emission += Integer.parseInt(rs.getString("estimation"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        return emission;
    }
    public int getTotalEmissionAllTypes (String username)
    {
        Integer emission = 0;
        Connection conn = db.connection();
        String query = "SELECT username,estimation FROM EstimationHistory WHERE username = ? GROUP BY (username, estimation)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            ResultSet rs = preparedStatement.executeQuery();
            while(rs.next())
            {
                emission += Integer.parseInt(rs.getString("estimation"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emission;
    }

}
