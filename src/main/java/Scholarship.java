public class Scholarship {
    String id,name,description,category,course,deadline; double minMarks,maxIncome,award; int minYear;
    Scholarship(String id,String name,String description,double minMarks,double maxIncome,String category,String course,int minYear,double award,String deadline){
        this.id=id;this.name=name;this.description=description;this.minMarks=minMarks;this.maxIncome=maxIncome;this.category=category;this.course=course;this.minYear=minYear;this.award=award;this.deadline=deadline;
    }
    String save(){return String.join("|",id,Student.clean(name),Student.clean(description),""+minMarks,""+maxIncome,Student.clean(category),Student.clean(course),""+minYear,""+award,Student.clean(deadline));}
    static Scholarship load(String l){try{String[]p=l.split("\\|",-1);return new Scholarship(p[0],p[1],p[2],Double.parseDouble(p[3]),Double.parseDouble(p[4]),p[5],p[6],Integer.parseInt(p[7]),Double.parseDouble(p[8]),p[9]);}catch(Exception e){return null;}}
}
