import java.util.List;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class ApplicationStatusChart {
    public static void show(List<Application> apps) {
        int submitted=0,pending=0,approved=0,rejected=0;
        for(Application a:apps) {
            switch(a.status.toUpperCase()) {
                case "SUBMITTED": submitted++; break;
                case "PENDING": case "UNDER_REVIEW": pending++; break;
                case "APPROVED": approved++; break;
                case "REJECTED": rejected++; break;
            }
        }
        int total=submitted+pending+approved+rejected;
        if(total==0) {
            System.out.println("No application data yet. Submit an application to generate the chart.");
            return;
        }
        DefaultPieDataset<String> data=new DefaultPieDataset<>();
        data.setValue("Submitted",submitted);
        data.setValue("Pending / Under Review",pending);
        data.setValue("Approved",approved);
        data.setValue("Rejected",rejected);
        JFreeChart chart=ChartFactory.createPieChart("ScholarMatch - Application Status Analysis",data,true,true,false);
        ChartFrame frame=new ChartFrame("Application Status Analysis",chart);
        frame.setSize(800,550);frame.setLocationRelativeTo(null);frame.setVisible(true);
        System.out.println("Chart opened. Total applications: "+total);
        System.out.println("Submitted: "+submitted+" | Pending: "+pending+" | Approved: "+approved+" | Rejected: "+rejected);
    }
}
