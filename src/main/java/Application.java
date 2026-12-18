public class Application {
    String id,studentId,scholarshipId,status;
    Application(String id,String studentId,String scholarshipId,String status){this.id=id;this.studentId=studentId;this.scholarshipId=scholarshipId;this.status=status;}
    String save(){return id+"|"+studentId+"|"+scholarshipId+"|"+status;}
    static Application load(String l){String[]p=l.split("\\|",-1);return p.length==4?new Application(p[0],p[1],p[2],p[3]):null;}
}
