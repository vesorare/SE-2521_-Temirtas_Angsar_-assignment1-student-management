package src;
public class Course {
    private String course_name;
    private String instructor;
    private Student students[];

    Course(String course_name, String instructor, int array_len){
        this.course_name = course_name;
        this.instructor = instructor;
        this.students = new Student[array_len];
    }

    public void add_student(Student s, int index){
        if(index >= 0 && index <= this.students.length){
            this.students[index] = s;
        }
    }

    public float course_average_gpa(){
        int sum = 0;
        for(int i = 0; i < this.students.length; i++){
            sum += this.students[i].get_gpa();
        }
        return (sum/this.students.length);
    }
    
    public Student highest_credit_student(){
        int max = 0;
        int index_ofmax = 0;
        for(int i = 0; i < this.students.length; i++){
            if(max < this.students[i].get_credits()){
                max = this.students[i].get_credits();
                index_ofmax = i;
            }
        }
        return this.students[index_ofmax];
    }

    public String to_string(){
        String students_names = "";
        for(int i = 0; i < this.students.length; i++){
            students_names += this.students[i].get_name();
        }
        return "Course name: " + this.course_name + "\n" 
                + "Instructor: " + this.instructor + "\n"
                + "Students names: " + students_names;
    }


}
