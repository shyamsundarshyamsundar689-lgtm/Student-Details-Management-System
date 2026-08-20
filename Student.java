public class Student {
    String name;
    int registerno;
    String department;
    String className;
    int mark;
    double attendance;
    Student(String name,int registerno,String department,String className,int mark,double attendance)
    {
        this.name=name;
        this.registerno=registerno;
        this.department=department;
        this.className=className;
        this.mark=mark;
        this.attendance=attendance;
    }
    public String toString(){
        return name+", "+registerno+", "+department+", "+className+", "+mark+", "+attendance;
    }
    
}
