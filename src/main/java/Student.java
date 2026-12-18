public class Student {
    String id,name,email,course,category; int age,year; double marks,income;
    Student(String id,String name,String email,int age,String course,int year,double marks,double income,String category){
        this.id=id;this.name=name;this.email=email;this.age=age;this.course=course;this.year=year;this.marks=marks;this.income=income;this.category=category;
    }
    String save(){return String.join("|",id,clean(name),clean(email),""+age,clean(course),""+year,""+marks,""+income,clean(category));}
    static Student load(String l){try{String[]p=l.split("\\|",-1);return new Student(p[0],p[1],p[2],Integer.parseInt(p[3]),p[4],Integer.parseInt(p[5]),Double.parseDouble(p[6]),Double.parseDouble(p[7]),p[8]);}catch(Exception e){return null;}}
    static String clean(String s){return s.replace("|","/");}
}
