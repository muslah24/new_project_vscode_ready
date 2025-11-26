package util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Evaluation;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class EvaluationStorage {
    private static final String FILE_PATH = "evaluations.json";

    public static List<Evaluation> loadEvaluations() {
        try (FileReader reader = new FileReader(FILE_PATH)) {
            List<Evaluation> evaluations = new Gson().fromJson(reader, new TypeToken<List<Evaluation>>() {}.getType());
            return evaluations != null ? evaluations : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static void saveEvaluations(List<Evaluation> evaluations) {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            new Gson().toJson(evaluations, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Add this method to add a single evaluation and save
    public static void addEvaluation(Evaluation newEvaluation) {
        List<Evaluation> evaluations = loadEvaluations();
        evaluations.add(newEvaluation);
        saveEvaluations(evaluations);
    }
}
