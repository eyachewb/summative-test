import java.util.*;
/*
4. שאלות של טקסט חופשי. בשאלות מסוג זה יש לוודא כי הקלט המקסימלי עבור תשובה לא עולה על 20 תווים.
-עבור שאלות מסוג 4, יוצגו 3 התוצאות המובילות

 */
public class FreeTextQuestion extends Question {
    private Map<String,Integer> answerCounts;
    private int totalRespones;
    private static final int MAX_LENGTH=20;

    public FreeTextQuestion(String questionText, boolean isMandatory) {
        super(questionText, isMandatory);
        this.answerCounts=new HashMap<>();
        this.totalRespones = 0;
    }

    public void recordAnswer(String answer)
    {
        if(answer==null || answer.trim().isEmpty())
        {
            System.out.println("Error: Empty answer!");
            return;
        }
        if(answer.length()>MAX_LENGTH)
        {
            System.out.println("Error: Answer too long! Max "+MAX_LENGTH+" characters");
            return;
        }
        String nor=answer.toLowerCase().trim();

        if(answerCounts.containsKey(nor))
        {
            answerCounts.put(nor,answerCounts.get(nor)+1);
        }
        else
        {
            answerCounts.put(nor,1);
        }
        totalRespones++;
        System.out.println("  -> Answer: "+nor);
    }

    @Override
    public String displayQuestion() {
        String sb="";
        sb+="Q"+getId()+": "+getQuestionText()+"\n";
        sb+="Enter your answer (max "+MAX_LENGTH+" characters)";
        return sb;
    }

    @Override
    public String displayResults() {
        String res="=== Results ===\n";
        res+="Total responses: "+totalRespones+"\n";
        res+="Top 3 answers:\n";
        List<Map.Entry<String,Integer>> sorted=new ArrayList<>(answerCounts.entrySet());
        int count=0;
        sorted.sort((a,b)->b.getValue()-a.getValue());
        for(Map.Entry<String,Integer> entry:sorted)
        {
            if(count>=3)
                break;
            String answer=entry.getKey();
            int answerc=entry.getValue();

            count++;

            res+="  "+count+". \""+answer+"\" - "+answerc+" times\n";
        }
        return res;
    }
}