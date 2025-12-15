/*
) וחלק מהשאלות הן שאלות מהותיות
חלק מהשאלות הן שאלות חובה וחלק אינן חובה
הורשה
 */

public class SubstantiveQuestion extends Question{

    public SubstantiveQuestion(String questionText, boolean isMandatory) {
        super(questionText, isMandatory);
    }

    @Override
    public String toString() {
        return "SubstantiveQuestion{" +
                super.toString();
    }

    @Override
    public String displayQuestion() {
        return "";
    }

    @Override
    public String displayResults() {
        return "";
    }
}
