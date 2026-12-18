import java.io.*;import java.util.*;
public class ScholarshipManager {
    List<Student> students=new ArrayList<>(); List<Scholarship> scholarships=new ArrayList<>(); List<Application> applications=new ArrayList<>(); Map<String,String> users=new HashMap<>();
    void loadAll(){read("data/students.txt",l->{Student s=Student.load(l);if(s!=null)students.add(s);});
        read("data/scholarships.txt",l->{Scholarship s=Scholarship.load(l);if(s!=null)scholarships.add(s);});
        read("data/applications.txt",l->{Application a=Application.load(l);if(a!=null)applications.add(a);});
        read("data/users.txt",l->{String[] p=l.split("\\|",2);if(p.length==2)users.put(p[0].toUpperCase(),p[1]);});
        // Provide a demo password for the 15 preloaded student accounts on first run.
        for(Student st:students) users.putIfAbsent(st.id.toUpperCase(), "student123");
        if(scholarships.isEmpty()){scholarships.add(new Scholarship("SCH101","Merit Scholarship","For high academic marks",80,500000,"ALL","ALL",1,25000,"31-12-2026"));
        scholarships.add(new Scholarship("SCH102","National Student Support","Financial support",75,300000,"ALL","ALL",1,20000,"15-01-2027"));
        scholarships.add(new Scholarship("SCH103","Need-Based Education Aid","For lower-income families",60,250000,"ALL","ALL",1,15000,"28-02-2027"));
        scholarships.add(new Scholarship("SCH104","Engineering Excellence Award","For engineering students",85,800000,"ALL","B.Tech",2,30000,"30-03-2027"));
        scholarships.add(new Scholarship("SCH105","Community Education Scholarship","Category-based support",65,400000,"OBC","ALL",1,18000,"30-04-2027"));saveAll();}}
    interface LineAction{void run(String l);}
    void read(String path,LineAction a){File f=new File(path);if(!f.exists())return;try(BufferedReader b=new BufferedReader(new FileReader(f))){String l;while((l=b.readLine())!=null&&!l.isEmpty())a.run(l);}catch(Exception e){System.out.println(e.getMessage());}}
    void write(String path,List<String> lines){new File("data").mkdirs();try(PrintWriter w=new PrintWriter(new FileWriter(path))){for(String l:lines)w.println(l);}catch(Exception e){System.out.println(e.getMessage());}}
    void saveAll(){List<String>a=new ArrayList<>(),b=new ArrayList<>(),c=new ArrayList<>(),u=new ArrayList<>();for(Student s:students)a.add(s.save());for(Scholarship s:scholarships)b.add(s.save());for(Application x:applications)c.add(x.save());for(Map.Entry<String,String> e:users.entrySet())u.add(e.getKey()+"|"+Student.clean(e.getValue()));write("data/students.txt",a);write("data/scholarships.txt",b);write("data/applications.txt",c);write("data/users.txt",u);}
    Student register(String n,String e,int age,String course,int year,double marks,double income,String cat,String password){int next=1001;for(Student old:students){try{next=Math.max(next,Integer.parseInt(old.id.substring(3))+1);}catch(Exception ignored){}}Student s=new Student("STU"+next,n,e,age,course,year,marks,income,cat);students.add(s);users.put(s.id.toUpperCase(),password);saveAll();return s;}
    Student authenticate(String id,String password){Student s=student(id);String saved=users.get(id.toUpperCase());return s!=null&&saved!=null&&saved.equals(password)?s:null;}
    void showStudents(){
        System.out.println("\n========== PRELOADED STUDENT DATASET ==========");
        if(students.isEmpty()){System.out.println("No student records found in data/students.txt");return;}
        System.out.printf("%-10s %-22s %-12s %-10s %-8s %-10s %-12s %-10s%n","Student ID","Name","Course","Year","Marks","Income","Category","Email");
        for(Student s:students) System.out.printf("%-10s %-22s %-12s %-10d %-8.1f %-10.0f %-12s %-10s%n",s.id,s.name,s.course,s.year,s.marks,s.income,s.category,s.email);
        System.out.println("Total students: "+students.size());
    }
    Student student(String id){for(Student s:students)if(s.id.equalsIgnoreCase(id))return s;return null;}
    Scholarship scholarship(String id){for(Scholarship s:scholarships)if(s.id.equalsIgnoreCase(id))return s;return null;}
    Scholarship addScholarship(String n,String d,double m,double i,String c,String co,int y,double a,String dl){Scholarship s=new Scholarship("SCH"+(101+scholarships.size()),n,d,m,i,c,co,y,a,dl);scholarships.add(s);saveAll();return s;}
    boolean apply(String sid,String hid){for(Application a:applications)if(a.studentId.equalsIgnoreCase(sid)&&a.scholarshipId.equalsIgnoreCase(hid))return false;applications.add(new Application("APP"+(1001+applications.size()),sid,hid,"SUBMITTED"));saveAll();return true;}
    boolean updateStatus(String id,String status){if(!Arrays.asList("SUBMITTED","PENDING","APPROVED","REJECTED").contains(status))return false;for(Application a:applications)if(a.id.equalsIgnoreCase(id)){a.status=status;saveAll();return true;}return false;}
    List<Application> getApplications(){return applications;}
    void showScholarships(){for(Scholarship s:scholarships)System.out.println(s.id+" | "+s.name+" | Min marks: "+s.minMarks+"% | Max income: "+InputUtil.money(s.maxIncome)+" | Award: "+InputUtil.money(s.award)+" | Deadline: "+s.deadline);}
    void search(String k){boolean found=false;for(Scholarship s:scholarships)if(s.name.toLowerCase().contains(k.toLowerCase())||s.category.toLowerCase().contains(k.toLowerCase())||s.course.toLowerCase().contains(k.toLowerCase())){System.out.println(s.id+" - "+s.name);found=true;}if(!found)System.out.println("No results found.");}
    void track(String id){boolean found=false;for(Application a:applications)if(a.studentId.equalsIgnoreCase(id)){System.out.println(a.id+" | "+a.scholarshipId+" | "+a.status);found=true;}if(!found)System.out.println("No applications found.");}
}
