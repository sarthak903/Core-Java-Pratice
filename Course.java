public class Course {

        static int maxCapacity =100;
        String courseName;
        int  encrollment;
        String[] enrolledStudents ;
        Course(String courseName){
            this.courseName =courseName;
            this.encrollment = 0;
            this.enrolledStudents=new String[maxCapacity];
        }


        static void setMaxCapacity(int maxCapacity){
            Course.maxCapacity = maxCapacity;
        }
        void enrollStudnet(String studentName){
            enrolledStudents[encrollment] = studentName;
            encrollment++;
        }
        void unenrollStudent(){
            System.out.println("Student removed");
            encrollment--;
        }

        static void main() {
            Course CE = new Course("Computer Engineering");
            System.out.println(Course.maxCapacity);
            CE.enrollStudnet("Sarthak");
            CE.unenrollStudent();




        }

    }

