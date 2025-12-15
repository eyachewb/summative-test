import java.util.*;
/*

2. שאלות בהן יש רשימת אפשרויות לבחירה וניתן לבחור במספר רב של אפשרויות, אך עד המקסימום המוגדר עבור השאלה. בשאלות מסוג זה יש לוודא כי אין שתי אפשרויות זהות.

-עבור שאלות מסוג 1,2 התוצאות יודפסו באחוזים (מהאחוז הגבוה ביותר לאחוז הנמוך ביותר)
 */
public class MultiChoiceQuestion extends Question{
    private List<String> options;
    private Map<String,Integer> counts;
    private int totalRespones;
    private int maxSelections;

    public MultiChoiceQuestion(String questionText, boolean isMandatory, List<String> options
            ,int maxSelections) {
        super(questionText, isMandatory);
        Set<String> uniqueOptions=new HashSet<>(options);
        if(uniqueOptions.size()!=options.size())
        {
            throw new IllegalArgumentException("Duplicate options not allowed");
        }
        this.options=new ArrayList<>(options);
        this.maxSelections=maxSelections;
        this.totalRespones=0;
        this.counts=new HashMap<>();
        for(String opt:options)
        {
            counts.put(opt,0);
        }
    }

    public void recordAnswer(Set<String>selectOptions)
    {
        if(selectOptions.size()>maxSelections) {
            System.out.println("Too many options! Max is " + maxSelections);
            return;
        }
        for(String x:selectOptions)
        {
            if(!counts.containsKey(x))
            {
                System.out.println("Invalid option: " + x);
                return;
            }
        }
        for(String x:selectOptions)
        {
            counts.put(x,counts.get(x)+1);
        }
        totalRespones++;
        System.out.println("  -> Selected: " + selectOptions);
    }

    @Override
    public String displayQuestion() {
        String sb="";
        sb+="Q"+getId()+": "+getQuestionText()+"\n";
        sb+="Choose up to "+maxSelections+":\n";
        for(int i=0; i< options.size();i++)
        {
            sb+="  "+(i+1)+". "+options.get(i)+"\n";
        }
        return sb;
    }

    @Override
    public String displayResults() {
        String res="=== Results ===\n";
        res+="Total respondents: "+totalRespones+"\n";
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
    public int getMaxSelections()
    {
        return maxSelections;
    }
}