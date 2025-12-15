import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
/*

בכל סקר יכולות להיות 1-5 שאלות.
לכל סקר יש רשימת משיבים
צרו רשימה בגודל 100 מצביעים
, יש להדפיס את תוצאות הסקר
יש לייצא את תוצאות הסקר לקובץ
כתבו מתודה שמסירה את המצביעים שניתן לוותר עליהם.
כתבו מתודה המקבלת מזהה ייחודי עבור שאלה דמוגרפית ומציגה את הנתונים המפולחים עבור אותה השאלה.

קבצים
 */
public class Survey {
    private String title;
    private List<Question> questions;
    private List<Respondent> respondents;
    public static final int MAX_QUESTIONS = 5;
    public static final int MAX_RESPONDENTS = 100;

    public Survey(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
        this.respondents = new ArrayList<>();
    }

    public void addQuestion(Question q) {
        if(questions.size() >= MAX_QUESTIONS) {
            System.out.println("error cant add more than " + MAX_QUESTIONS + " questions");
            return;
        }
        questions.add(q);
        System.out.println("add questions " + q.getQuestionText());
    }

    public void addRespondents(Respondent r) {
        if(respondents.size() >= MAX_RESPONDENTS) {
            System.out.println("error cant add more than " + MAX_RESPONDENTS + " respondents");
            return;
        }
        respondents.add(r);
    }

    public String getTitle() {
        return title;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public List<Respondent> getRespondents() {
        return respondents;
    }

    public int getQuestionsCount() {
        return questions.size();
    }

    public int getRespondentsCount() {
        return respondents.size();
    }

    public List<Question> getDemographicQuestions() {
        List<Question> result = new ArrayList<>();
        for(Question q : questions) {
            if(q instanceof DemographicQuestion) {
                result.add(q);
            }
        }
        return result;
    }

    public List<Question> getSubstantiveQuestion() {
        List<Question> result = new ArrayList<>();
        for(Question q : questions) {
            if(q instanceof SubstantiveQuestion) {
                result.add(q);
            }
        }
        return result;
    }

    public void displayAllQuestions() {
        System.out.println("===survey " + title + " ====");
        System.out.println("===questions " + questions.size() + " ====");
        for(Question q : questions) {
            System.out.println(q.displayQuestion());
        }
    }

    public void displayAllResults() {
        System.out.println("===results " + title + " ====");
        System.out.println("===responds " + respondents.size() + " ====");
        for(Question q : questions) {
            System.out.println(q.displayResults());
        }
    }

    public void removeRespondentsWithOnlyDemographicQuestions() {
        int before = respondents.size();
        List<Respondent> toKeep = new ArrayList<>();
        for(Respondent r : respondents) {
            if(!r.answeredOnlyDemographic())
                toKeep.add(r);
        }
        respondents = toKeep;
        int removed = before - respondents.size();
        System.out.println("Remove " + removed + " responds only demographic queation");
    }

    public void saveResultsToFile(String filename)
    {
        try
        {
            PrintWriter writer=new PrintWriter(new FileWriter(filename));
            writer.println("===results " + title + " ====");
            writer.println("===responds " + respondents.size() + " ====");
            writer.println();
            for(Question q:questions)
            {
                writer.println(q.displayResults());
            }
            writer.close();
            System.out.println("resuls saved to "+filename);
        } catch (IOException e) {
            System.out.println("error saving file "+e.getMessage());
        }

    }

    public void displaySegmentedData(int demograficQuestionId) {
        Question demographicQ = null;
        for (Question q : questions) {
            if (q.getId() == demograficQuestionId) {
                demographicQ = q;
                break;
            }
        }
        if (demographicQ == null) {
            System.out.println("the question is not found");
            return;
        }
        if (!(demographicQ instanceof SingleChoiceQuestion)) {
            System.out.println("the question must be SingleChoiceQuestion");
            return;
        }
        SingleChoiceQuestion scq = (SingleChoiceQuestion) demographicQ;
        List<String> options = scq.getOptions();
        System.out.println(" Segmented Data by" + scq.getQuestionText() + "\n");
        for (String option : options) {
            System.out.println("----" + option + "----");
            List<Respondent> group = new ArrayList<>();
            for (Respondent r : respondents) {
                Object answer = r.getAnswers().get(demograficQuestionId);
                if (answer != null && answer.equals(option))
                    group.add(r);
            }
            System.out.println("Count " + group.size());
            if (group.isEmpty()) {
                System.out.println("no responds \n");
                continue;
            }
            for (Question q : questions) {
                if (q.getId() == demograficQuestionId)
                    continue;
                System.out.println(" " + q.getQuestionText());

                if (q instanceof RatingQuestion) {
                    double sum = 0;
                    int count = 0;
                    for (Respondent r : group) {
                        Object ans = r.getAnswers().get(q.getId());
                        if (ans != null) {
                            sum += (Integer) ans;
                            count++;
                        }
                    }
                    if (count > 0) {
                        System.out.println(" Average " + (sum / count));
                    }
                }
                if (q instanceof FreeTextQuestion) {
                    for (Respondent r : group) {
                        Object ans = r.getAnswers().get(q.getId());
                        if (ans != null)
                            System.out.println(" --- " + ans);
                    }
                    System.out.println();

                }
            }
        }
    }


    @Override
    public String toString() {
        return "Survey{" +
                "title='" + title + '\'' +
                '}' + questions.size() + " questions " + respondents.size() + " respondents";
    }
}