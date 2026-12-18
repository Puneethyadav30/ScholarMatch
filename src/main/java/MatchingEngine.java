import java.util.*;
public class MatchingEngine {
    static List<String> gaps(Student s,Scholarship h){
        List<String> g=new ArrayList<>();
        if(s.marks<h.minMarks)g.add("Marks must be at least "+h.minMarks+"%.");
        if(s.income>h.maxIncome)g.add("Family income exceeds maximum "+InputUtil.money(h.maxIncome)+".");
        if(!h.category.equalsIgnoreCase("ALL")&&!h.category.equalsIgnoreCase(s.category))g.add("Category must be "+h.category+".");
        if(!h.course.equalsIgnoreCase("ALL")&&!h.course.equalsIgnoreCase(s.course))g.add("Course must be "+h.course+".");
        if(s.year<h.minYear)g.add("Minimum study year is "+h.minYear+".");
        return g;
    }
    static boolean eligible(Student s,Scholarship h){return gaps(s,h).isEmpty();}
    static int score(Student s,Scholarship h){
        int academic=(int)Math.round(s.marks*.40);
        int financial=h.maxIncome<=0?0:(int)Math.round(Math.max(0,Math.min(1,1-s.income/h.maxIncome))*30);
        int category=h.category.equalsIgnoreCase("ALL")?12:15;
        int course=h.course.equalsIgnoreCase("ALL")?8:10;
        return Math.min(100,academic+financial+category+course+5);
    }
    static List<ScholarshipMatch> recommend(Student s,List<Scholarship> all){
        List<ScholarshipMatch> out=new ArrayList<>();
        for(Scholarship h:all)if(eligible(s,h))out.add(new ScholarshipMatch(h,score(s,h)));
        out.sort((a,b)->Integer.compare(b.score,a.score)); return out;
    }
}
