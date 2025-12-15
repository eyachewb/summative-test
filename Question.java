/*
. חלק מהשאלות הן שאלות חובה וחלק אינן חובה
עצבו את המחלקות השונות במערכת
מחלקות אבסטרקטיות ופולימורפיזם
 */

public abstract class Question {
    private int id;
    private String questionText;
    protected boolean isMandatory;
    private static int idCounter=1;

    public Question(String questionText,boolean isMandatory) {
        this.id = idCounter;
        idCounter++;
        this.isMandatory = isMandatory;
        this.questionText = questionText;
    }

    public boolean isMandatory() {
        return isMandatory;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    @Override
    public String toString() {

        String str="";
        if(isMandatory)
            str+="MUST";
        else
            str+="optional";
        return "Question{" +
                "id=" + id +
                ", questionText='" + questionText + '\'' +
                ", isMandatory=" + isMandatory +
                '}'+str;
    }

    public abstract String displayQuestion();
    public abstract String displayResults();
}