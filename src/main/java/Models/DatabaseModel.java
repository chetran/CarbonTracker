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
                emission += (rs.getInt("estimation"));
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
                emission += rs.getInt("estimation");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emission;
    }
    public HashMap<Integer, Double> getYearlyEmissions(String username, String type) {
        HashMap<Integer, Double> yearlyEmissions = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT year, emissions FROM yearlyEmission WHERE username = ? AND type = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, type);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                yearlyEmissions.put(rs.getInt("year"),rs.getDouble("emissions"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return yearlyEmissions;
    }
    public HashMap<Integer, Double> getMonthlyEmissionByType(String username, String type, int year) {

        HashMap<Integer, Double> monthlyEmission = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT month, emissions FROM monthlyEmissions WHERE username = ? AND year = ? AND type = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, year);
            preparedStatement.setString(3, type);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {

                monthlyEmission.put(rs.getInt("month"),rs.getDouble("emissions"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyEmission;
    }
    public HashMap<Integer, Double> getMonthlyEmission(String username, int year) {

        HashMap<Integer, Double> monthlyEmission = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT month, emissions FROM monthlyEmissions WHERE username = ? AND year = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, year);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {

                monthlyEmission.put(rs.getInt("month"),rs.getDouble("emissions"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyEmission;
    }
    public HashMap<Integer, Double> getDailyEmissionByType(String username, String type, int year, int month) {

        HashMap<Integer, Double> monthlyEmission = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT day, emissions FROM dailyEmissions WHERE username = ? AND year = ? AND type = ? AND month = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, year);
            preparedStatement.setString(3, type);
            preparedStatement.setInt(4, month);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {

                monthlyEmission.put(rs.getInt("day"),rs.getDouble("emissions"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyEmission;
    }
    public HashMap<Integer, Double> getDailyEmission(String username, int year, int month) {

        HashMap<Integer, Double> monthlyEmission = new HashMap<>();
        Connection conn = db.connection();
        String query = "SELECT day, emissions FROM dailyEmissions WHERE username = ? AND year = ? AND month = ?";
        try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setInt(2, year);
            preparedStatement.setInt(4, month);
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {

                monthlyEmission.put(rs.getInt("day"),rs.getDouble("emissions"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyEmission;
    }
}
