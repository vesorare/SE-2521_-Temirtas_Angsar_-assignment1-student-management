class Student{
    private String name;
    private int id;
    private String major;
    private float gpa;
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

    public float get_gpa(){
        return this.gpa;
    }
    public void set_gpa(float new_gpa){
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

    public String to_string(){
        return "Name: " + this.name + "\n"
            + "ID: " + this.id + "\n" 
            + "Major: " + this.major + "\n" 
            + "GPA: " + this.gpa  + "\n" 
            + "Credits: " + this.credits;
    }
}