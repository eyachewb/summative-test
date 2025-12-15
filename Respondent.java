import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/*

יש רשימת משיבים, כלומר אנשים שהשיבו על הסקר.
את השמות שלהם תצרו באמצעות הספרייה FAKER

מצביע שענה רק על שאלות דמוגרפיות, ולא על שאלות מהותיות, הוא מצביע שניתן לוותר עליו
 */
public class Respondent {
    private String name;
    private Map<Integer, Object> answers;
    private Set<Integer> answeredDemographic;
    private Set<Integer> answeredSubstantive;

    public Respondent(String name) {
        this.name = name;
        this.answers = new HashMap<>();
        this.answeredDemographic = new HashSet<>();
        this.answeredSubstantive = new HashSet<>();
    }

    public Map<Integer, Object> getAnswers() {
        return answers;
    }

    public String getName() {
        return name;
    }

    public void addAnswer(int questionId, Object answer, boolean isDemographic) {
        answers.put(questionId, answer);
        if(isDemographic)
            answeredDemographic.add(questionId);
        else
            answeredSubstantive.add(questionId);
    }

    public boolean hasAnswered(int questionId) {
        return answers.containsKey(questionId);  // מקוצר
    }

    public boolean answeredOnlyDemographic() {
        return answeredSubstantive.isEmpty() && !answeredDemographic.isEmpty();  // מקוצר
    }

    public int getAnswerCount() {
        return answers.size();
    }

    @Override
    public String toString() {
        return "Respondent{" +
                "name='" + name + '\'' +
                '}' + answers.size() + " amount of questions";
    }
}