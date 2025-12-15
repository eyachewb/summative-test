import java.util.*;
/*
שאלות בהן יש רשימת אפשרויות לבחירה וניתן לבחור לכל היותר באפשרות אחת. בשאלות מסוג זה יש לוודא כי אין שתי אפשרויות זהות.
-עבור שאלות מסוג 1,2 התוצאות יודפסו באחוזים (מהאחוז הגבוה ביותר לאחוז הנמוך ביותר)
מיונים
 */
public class SingleChoiceQuestion extends Question{
    private List<String> options;
    private Map<String,Integer> counts;
    private int totalRespones;

    public SingleChoiceQuestion(String questionText,boolean isMandatory,List<String> options) {
        super(questionText,isMandatory);

        Set<String> uniqueOptions=new HashSet<>(options);
        if(uniqueOptions.size()!=options.size())
        {
            throw new IllegalArgumentException("Duplicate options not allowed");
        }

        this.options=new ArrayList<>(options);
        this.counts=new HashMap<>();
        this.totalRespones=0;

        for(String opt:options)
        {
            counts.put(opt,0);
        }
    }
    public String displayQuestion()
    {
        String sb="";
        sb+="Q"+getId()+": "+getQuestionText()+"\n";
        sb+="choose one:\n";
        for(int i=0; i< options.size();i++)
        {
            sb+="  "+(i+1)+". "+options.get(i)+"\n";
        }
        return sb;
    }

    public void recordAnswer(String answer)
    {
        if(counts.containsKey(answer))
        {
            counts.put(answer,counts.get(answer)+1);
            totalRespones++;
            System.out.println("  -> "+answer);
        }
    }
    public String displayResults()
    {
        String res="=== Results ===\n";
        res+="Total responses: "+totalRespones+"\n";
        List<Map.Entry<String,Integer>> sorted=new ArrayList<>(counts.entrySet());

        sorted.sort((a,b)->b.getValue()-a.getValue());
        for(Map.Entry<String,Integer> entry:sorted)
        {
            String option = entry.getKey();
            int count=entry.getValue();
            double percentage=0;
            if(totalRespones>0) {
                percentage = count * 100.0 / totalRespones;
            }
            res+="  "+option+": "+percentage+"% ("+count+")\n";

        }
        return res;
    }

    public List<String> getOptions()
    {
        return options;
    }
}