package Models;

import ApiManager.DBWrapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

public class DatabaseModel {
    private DBWrapper db;

    public DatabaseModel(DBWrapper db) {
        this.db = db;
    }

    public int getTotalEmissionPerType(String username, String type) {
        Integer emission = 0;
        Connection conn = db.connection();
        String query = "SELECT username,estimation FROM EstimationHistory WHERE username = ? AND  type = ? GROUP BY (username, estimation)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, type);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                emission += Integer.parseInt(rs.getString("estimation"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emission;
    }

    public int getTotalEmissionAllTypes(String username) {
        Integer emission = 0;
        Connection conn = db.connection();
        String query = "SELECT username,estimation FROM EstimationHistory WHERE username = ? GROUP BY (username, estimation)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                emission += Integer.parseInt(rs.getString("estimation"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emission;
    }

    public HashMap<Integer, Integer> getMonthlyEmissionAllTypes(String username, String year) {
        Integer emission = 0;
        Integer month = 0;
        HashMap<Integer, Integer> monthlyEmission = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT month, est FROM monthlyEmissions WHERE username = ? AND year = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, year);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                month = Integer.parseInt(rs.getString("month"));
                emission = Integer.parseInt(rs.getString("estimation"));
                if (monthlyEmission.containsKey(month)) {
                    monthlyEmission.put(month, monthlyEmission.get(month) + emission);
                } else {
                    monthlyEmission.put(month, emission);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyEmission;
    }

    public HashMap<Integer, Integer> getMonthlyEmissionPerType(String username, String type, int year) {
        Integer emission = 0;
        Integer month = 0;
        HashMap<Integer, Integer> monthlyEmission = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT * monthlyEmissions;";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, year);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                month = Integer.parseInt(rs.getString("month"));
                emission = Integer.parseInt(rs.getString("estimation"));
                if (monthlyEmission.containsKey(month)) {
                    monthlyEmission.put(month, monthlyEmission.get(month) + emission);
                } else {
                    monthlyEmission.put(month, emission);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyEmission;
    }
    /*
    public HashMap<Integer, HashMap<Integer,Integer> >getDailyEmissionPerMonthAndType(String username, String type, String year) {
        Integer emission = 0;
        Integer month = 0;
        Integer day = 0;
        HashMap<Integer, HashMap<Integer, Integer> >dailyEmissionPerMonth = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT GetEmissionPerMonth AS SELECT username, EXTRACT (YEAR FROM date) AS year, EXTRACT(MONTH FROM date) AS month, estimation FROM EstimationHistory WHERE username = ? AND year = ? GROUP BY (username, month, year);";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, year);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                day = Integer.parseInt(rs.getString("day"));
                month = Integer.parseInt(rs.getString("month"));
                emission = Integer.parseInt(rs.getString("estimation"));


                if(dailyEmissionPerMonth.containsKey(month))
                {
                    HashMap<Integer, Integer> a = dailyEmissionPerMonth.get(month);

                    if(a.containsKey(day))
                    {
                        emission += a.get(day);
                    }
                    a.put(day,emission);
                    dailyEmissionPerMonth.put(month,a);
                }
                else {
                    HashMap<Integer, Integer> a = new HashMap<>();
                    a.put(day,emission);
                    dailyEmissionPerMonth.put(month,a);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dailyEmissionPerMonth;
    }
     */

}
