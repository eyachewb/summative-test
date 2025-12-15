import com.github.javafaker.Faker;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String [] args)
    {
        /*Question q1=new Question("what is ypur gender?",true);
        Question q2=new Question("any comment?",false);

        System.out.println(q1);
        System.out.println(q2);*/

        /*DemographicQuestion q1=new DemographicQuestion("what is ypur gender?","GENDER");
        DemographicQuestion q2=new DemographicQuestion("WHERE DO YOU LIVE?","RESIDENCE");

        SubstantiveQuestion s1=new SubstantiveQuestion("rate our service",true);
        SubstantiveQuestion s2=new SubstantiveQuestion("any feedback",false);
        System.out.println(q1);
        System.out.println(q2);
        System.out.println(s1);
        System.out.println(s2);*/

     /*   List<String> genderQptions= Arrays.asList("Male","Female","Other");
        SingleChoiceQuestion q1=new SingleChoiceQuestion("what is ypur gender?",true,genderQptions);

        System.out.println(q1.displayQuestion());

        q1.recordAnswer("Male");
        q1.recordAnswer("Male");
        q1.recordAnswer("Male");
        q1.recordAnswer("Male");
        q1.recordAnswer("Male");
        q1.recordAnswer("Male");
        q1.recordAnswer("Female");
        q1.recordAnswer("Female");
        q1.recordAnswer("Female");
        q1.recordAnswer("Other");
        System.out.println(q1.displayResults());*/

        /*RatingQuestion r=new RatingQuestion("how stafid are you?",true);
        System.out.println(r.displayQuestion());

        r.recordAnswer(5);
        r.recordAnswer(4);
        r.recordAnswer(5);
        r.recordAnswer(3);
        r.recordAnswer(4);
        r.recordAnswer(5);
        r.recordAnswer(4);
        r.recordAnswer(2);
        r.recordAnswer(5);
        r.recordAnswer(4);


        System.out.println(r.displayResults());*/


       /* List<String> Qptions= Arrays.asList("Email","sms","phone","whatspp");
        MultiChoiceQuestion q1=
                new MultiChoiceQuestion
                        ("how do you recives updates",
                                true,Qptions,2);

        System.out.println(q1.displayQuestion());

        Set<String> answer1=new HashSet<>();
        answer1.add("Email");
        answer1.add("sms");
        q1.recordAnswer(answer1);

        Set<String> answer2=new HashSet<>();
        answer2.add("Email");
        q1.recordAnswer(answer2);

        Set<String> answer3=new HashSet<>();
        answer3.add("phone");
        answer3.add("whatspp");
        q1.recordAnswer(answer3);

        Set<String> answer4=new HashSet<>();
        answer4.add("Email");
        answer4.add("sms");
        q1.recordAnswer(answer4);

        Set<String> answer5=new HashSet<>();
        answer5.add("sms");
        q1.recordAnswer(answer5);

        System.out.println(q1.displayResults());*/
      /*  FreeTextQuestion q1=new FreeTextQuestion("what did you like about our service?",false);
        System.out.println(q1.displayQuestion());

        q1.recordAnswer("Fast");
        q1.recordAnswer("fast");
        q1.recordAnswer("Professional");
        q1.recordAnswer("Fast");
        q1.recordAnswer("Friendly");
        q1.recordAnswer("Fast");
        q1.recordAnswer("Professional");
        q1.recordAnswer("Cheap");
        q1.recordAnswer("Fast");
        q1.recordAnswer("Friendly");

        q1.recordAnswer("uuuuuuuuuu gggg dddd sss");

        System.out.println(q1.displayResults());*/

       /* Survey survey=new Survey("Customer satifaction 2024");

        List<String> genderQptions= Arrays.asList("Male","Female","Other");
        SingleChoiceQuestion q1=new SingleChoiceQuestion("what is ypur gender?",true,genderQptions);

        RatingQuestion q2=new RatingQuestion("rate our service",true);
        FreeTextQuestion q3=new FreeTextQuestion("any feedback?",false);

        survey.addQuestion(q1);
        survey.addQuestion(q2);
        survey.addQuestion(q3);

        Faker faker=new Faker();
        for(int i=0; i<100;i++)
        {
            String name=faker.name().fullName();
            Respondent r1=new Respondent(name);
            survey.addRespondents(r1);

        }
        System.out.println("total "+survey.getRespondentsCount()+" amount ");

        SurveySimulation simulation=new SurveySimulation(survey);

        MonitorThread monitor=new MonitorThread(simulation);

        simulation.RunSimulation();

        monitor.stopMonitor();

        System.out.println("\n");
        survey.displayAllResults();*/

       /* System.out.println("first 10 responds ");
        List<Respondent> res=survey.getRespondents();
        for(int i=0; i<10;i++)
        {
            System.out.println((i+1)+" "+res.get(i).getName());
        }
        System.out.println("total "+survey.getRespondentsCount()+" amount ");*/

        //survey.displayAllQuestions();

        /*Respondent r1=new Respondent("david cohen");
        Respondent r2=new Respondent("sarah levi");
        Respondent r3=new Respondent("michael ben");*/

       /* survey.addRespondents(r1);
        survey.addRespondents(r2);
        survey.addRespondents(r3);

        System.out.println(survey);*/


        /*
        מריץ את כל החלקים
        יוצר סקר עם שאלות חלק א
        יוצר 100 משיבים עם faker חלק ב
        מריץ סימולציה חלק ג
        מדפיס תוצאות חלק ד
        שומר לקובץ חלק ה
        מסיר משיבים דמוגרפיים בלבד חלק ו
        מציג נתונים מפולחים חלק ז


         */
       System.out.println("=== Survey System ===\n");

        Survey survey = new Survey("Customer Satisfaction 2024");

        List<String> genderOptions = Arrays.asList("Male", "Female", "Other");
        SingleChoiceQuestion q1 = new SingleChoiceQuestion(
                "What is your gender?", true, genderOptions);

        RatingQuestion q2 = new RatingQuestion("Rate our service", true);
        FreeTextQuestion q3 = new FreeTextQuestion("Any feedback?", false);

        survey.addQuestion(q1);
        survey.addQuestion(q2);
        survey.addQuestion(q3);

        Faker faker = new Faker();
        for (int i = 0; i < 10; i++) {
            String name = faker.name().fullName();
            survey.addRespondents(new Respondent(name));
        }

        System.out.println("Created " + survey.getRespondentsCount() + " respondents\n");

        SurveySimulation simulation = new SurveySimulation(survey);

        MonitorThread monitor = new MonitorThread(simulation);
        monitor.start();

        simulation.runSimulation();

        monitor.stopMonitor();

        System.out.println("\n");
        survey.displayAllResults();

        survey.saveResultsToFile("survey_results.txt");

        survey.displaySegmentedData(1);

    }

}
