/*

חלק מהשאלות הן שאלות דמוגרפיות (מקום מגורים, קבוצת גיל, מין וכו')
כל השאלות הדמוגרפיות הן חובה
הורשה
 */

public class DemographicQuestion extends Question {
    private String demographicType;

    public DemographicQuestion(String questionText,String demographicType) {
        super(questionText,true);
        this.demographicType = demographicType;
    }

    public String getDemographicType() {
        return demographicType;
    }

    @Override
    public String toString() {
        return "DemographicQuestion{"+
                ", demographicType='" + demographicType + '\'' +
                '}'+super.toString();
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