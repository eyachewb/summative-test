import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/*
כתבו Thread שבכל 10 שניות ידפיס את שמות המצביעים שכבר ענו לסקר, לפי סדר ה-ABC.
-שימוש ב-Threadים
-מיונים


 */
public class MonitorThread extends Thread{

    private SurveySimulation simulation;
    private boolean running;

    public MonitorThread(SurveySimulation simulation)
    {
        this.simulation=simulation;
        this.running=true;
    }

    @Override
    public void run() {
        while(running)
        {
            try
            {
                Thread.sleep(10000);
                printRespondents();
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private void printRespondents()
    {
        List<Respondent> answered=simulation.getAnsweredRespondents();
        System.out.println("  monitor   ");
        System.out.println("respondes who answered: "+answered.size());
        List<String>names=new ArrayList<>();
        for(Respondent r:answered)
        {
            names.add(r.getName());
        }
        Collections.sort(names);
        for(String name:names)
        {
            System.out.println(" - "+name);
        }
    }
    public void stopMonitor()
    {
        running=false;
        this.interrupt();
    }
}
