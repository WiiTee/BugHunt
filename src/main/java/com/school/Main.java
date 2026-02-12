import java.util.*;

public class BugHunt {

    public static double calculateAverage(int[] numbers) {
        int total = 0;
        for (int i = 0; i <= numbers.length; i++) {
            total += numbers[i];
        }
        return total / numbers.length;
    }

    public static List<Double> normalizeScores(List<Integer> scores) {
        int maxScore = Collections.max(scores);
        List<Double> result = new ArrayList<>();
        for (int s : scores) {
            if (maxScore != 0) {
                result.add(s / maxScore);
            }
        }
        return result;
    }

    public static String findTopStudent(Map<String, Integer> data) {
        String topName = null;
        int topScore = 0;
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            boolean check = entry.getKey().startsWith("A") && entry.getValue() >= topScore;
            if (entry.getValue() > topScore || check) {
                topName = entry.getKey();
            }
        }
        return topName;
    }

    public static List<Integer> applyBonus(List<Integer> scores, int bonus) {
        for (int s : scores) {
            s += bonus;
        }
        return scores;
    }

    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<>();
        students.put("Anna", 8);
        students.put("Bo", 10);
        students.put("Clara", 7);

        List<Integer> scores = new ArrayList<>(students.values());
        int[] scoreArray = scores.stream().mapToInt(i -> i).toArray();

        double avg = calculateAverage(scoreArray);
        List<Double> normalized = normalizeScores(scores);
        String top = findTopStudent(students);
        List<Integer> newScores = applyBonus(scores, 2);

        System.out.println("Average: " + avg);
        System.out.println("Normalized: " + normalized);
        System.out.println("Top student: " + top);
        System.out.println("New scores: " + newScores);
    }
}
