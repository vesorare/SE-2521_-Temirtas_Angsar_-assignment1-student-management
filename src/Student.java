package src;
class Student{
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    Student(String name, int id, String major){
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0;
        this.credits = 0;
    }

    public String get_name(){
        return this.name;
    }
    public void set_name(String new_name){
        this.name = new_name;
    }

    public int get_id(){
        return this.id;
    }
    public void set_id(int new_id){
        this.id = new_id;
    }

    public String get_major(){
        return this.major;
    }
    public void set_major(String new_major){
        this.major = new_major;
    }

    public double get_gpa(){
        return this.gpa;
    }
    public void set_gpa(double new_gpa){
        this.gpa = new_gpa;
    }

    public int get_credits(){
        return this.credits;
    }
    public void set_credits(int new_credits){
        this.credits = new_credits;
    }
    
    public void add_credits(int a){
        this.credits += a;
    }

    public boolean is_honors(){
        if(this.gpa >= 3.5){
            return true;
        }
        else{
            return false;
        }
    }

    public String to_string(Student s){
        return "Name: " + s.name + "\n"
            + "ID: " + s.id + "\n" 
            + "Major: " + s.major + "\n" 
            + "GPA: " + s.gpa  + "\n" 
            + "Credits: " + s.credits;
    }
}