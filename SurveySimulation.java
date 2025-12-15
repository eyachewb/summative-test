import java.util.*;
/*
כתבו מתודה המדמה את תהליך המענה של תשובות על ידי המצביעים.
בכל 3-5 יצביע נמען נוסף
התשובות של הנמען יהיו אקראיות
האקראיות לא תתבטא רק בתשובה, אלא גם בכמות השאלות שעליהן בחר אותו מצביע לענות
-שימוש ב-Threadים
 */
public class SurveySimulation {
    private Survey survey;
    private Random random;
    private List<Respondent> answeredRespondents;

    public SurveySimulation(Survey survey) {
        this.survey = survey;
        this.random = new Random();
        this.answeredRespondents = new ArrayList<>();
    }

    public void runSimulation() {
        List<Respondent> res = survey.getRespondents();
        System.out.println(" starting simulation ");
        System.out.println(" total responds " + res.size());

        for (Respondent respond : res) {
            System.out.println("\n" + respond.getName() + " is answering ");
            simulateAnswers(respond);
            answeredRespondents.add(respond);
            int waitTime = random.nextInt(3, 6);
            try {
                Thread.sleep(waitTime * 1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(" simulation complete ");
    }

    public void simulateAnswers(Respondent respond) {
        List<Question> questions = survey.getQuestions();
        for (Question q : questions) {
            boolean isDemographic = q instanceof DemographicQuestion;
            if (isDemographic || q.isMandatory() || random.nextBoolean()) {
                Object answer = generateRandomAnswer(q);
                if (answer != null) {
                    respond.addAnswer(q.getId(), answer, isDemographic);
                    recordAnswer(q, answer);
                }
            }
        }
    }

    public Object generateRandomAnswer(Question q) {
        if (q instanceof SingleChoiceQuestion) {
            SingleChoiceQuestion scq = (SingleChoiceQuestion) q;
            List<String> options = scq.getOptions();
            return options.get(random.nextInt(options.size()));
        }
        if (q instanceof MultiChoiceQuestion) {
            MultiChoiceQuestion mcq = (MultiChoiceQuestion) q;
            List<String> options = mcq.getOptions();
            int max = mcq.getMaxSelections();
            int numSelections = random.nextInt(1, max + 1);

            Set<String> select = new HashSet<>();
            while (numSelections > select.size()) {
                select.add(options.get(random.nextInt(options.size())));
            }
            return select;
        }
        if (q instanceof RatingQuestion) {
            return random.nextInt(1, 6);
        }
        if (q instanceof FreeTextQuestion) {
            String[] answers = {"Great", "Good", "OK", "exellent", "fast", "helpful"};
            return answers[random.nextInt(answers.length)];
        }
        return null;
    }

    private void recordAnswer(Question q, Object answer) {
        if (q instanceof SingleChoiceQuestion) {
            ((SingleChoiceQuestion) q).recordAnswer((String) answer);
        } else if (q instanceof MultiChoiceQuestion) {
            ((MultiChoiceQuestion) q).recordAnswer((Set<String>) answer);
        } else if (q instanceof RatingQuestion) {
            ((RatingQuestion) q).recordAnswer((Integer) answer);
        } else if (q instanceof FreeTextQuestion) {
            ((FreeTextQuestion) q).recordAnswer((String) answer);
        }
    }

    public List<Respondent> getAnsweredRespondents() {
        return answeredRespondents;
    }
}