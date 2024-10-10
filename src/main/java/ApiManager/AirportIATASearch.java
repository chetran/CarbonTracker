package ApiManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AirportIATASearch {

    public static class AirportMatch {
        private String airportName;
        private String iataCode;

        public AirportMatch(String airportName, String iataCode) {
            this.airportName = airportName;
            this.iataCode = iataCode;
        }

        public String getAirportName() {
            return airportName;
        }

        public String getIataCode() {
            return iataCode;
        }

        @Override
        public String toString() {
            return airportName + " (" + iataCode + ")";
        }
    }

    public static List<AirportMatch> getIATACodes(String searchQuery) {
        String csvFile = "assets/airport-codes.csv";
        String line;
        String splitBy = ",";
        List<AirportMatch> matches = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(splitBy);
        
                if (fields.length >= 10) {
                    String airportType = fields[1].toLowerCase();
                    String airportName = fields[2].toLowerCase();
                    String iataCode = fields[9];
        
                    if (iataCode.length() == 3 && (airportType.equals("large_airport") || airportType.equals("medium_airport"))) {
                        double jaccardSimilarity = calculateJaccardSimilarity(searchQuery.toLowerCase(), airportName);
                        double levenshteinDistance = calculateLevenshteinDistance(searchQuery.toLowerCase(), airportName);
                        double combinedScore = (0.7 * jaccardSimilarity + 0.3 * (1.0 / (1.0 + levenshteinDistance)));
        
                        if (airportName.contains(searchQuery.toLowerCase())) {
                            combinedScore = 1.0;
                        }
        
                        if (combinedScore >= 0.6) { 
                            matches.add(new AirportMatch(fields[2], iataCode.toLowerCase()));
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return matches;
    }

    private static double calculateJaccardSimilarity(String a, String b) {
        Set<Character> setA = new HashSet<>();
        Set<Character> setB = new HashSet<>();

        for (char c : a.toCharArray()) {
            setA.add(c);
        }

        for (char c : b.toCharArray()) {
            setB.add(c);
        }

        Set<Character> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);

        Set<Character> union = new HashSet<>(setA);
        union.addAll(setB);

        return (double) intersection.size() / union.size();
    }

    private static int calculateLevenshteinDistance(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];

        for (int i = 0; i <= a.length(); i++) {
            for (int j = 0; j <= b.length(); j++) {
                if (i == 0) {
                    dp[i][j] = j;
                } else if (j == 0) {
                    dp[i][j] = i;
                } else {
                    dp[i][j] = Math.min(dp[i - 1][j - 1] + (a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1),
                            Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1));
                }
            }
        }

        return dp[a.length()][b.length()];
    }

    public static void main(String[] args) {
        //
        String searchQuery = "Baghdad";
        List<AirportMatch> matches = getIATACodes(searchQuery);

        if (!matches.isEmpty()) {
            System.out.println("Potential matches for " + searchQuery + ":");
            for (AirportMatch match : matches) {
                System.out.println(match);
            }
        } else {
            System.out.println("No matching airports found for: " + searchQuery);
        }
    }
}