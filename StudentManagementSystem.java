public class StudentManagementSystem{

    static String[] names = new String[10];
    static int[] scores = new int[10];
    static int studentCount = 0;

    public static void main(String[] args){

        addStudent(" Tolan", 98);
        addStudent(" Amnah", 95);
        addStudent(" Reema", 99);
  
        displayStudents();
        countaverageScores();

    }
     public static void addStudent(String name, int score) {

             names[studentCount]= name;
             scores[studentCount]= score;
             studentCount++;
        }
        
     public static void displayStudents() {

         System.out.println("Student List:");

            for (int i = 0; i < studentCount; i++) {
               System.out.println("Name: " + names[i] + ", Score: " + scores[i]);
            }
        }

     public static void countaverageScores() {

            if (studentCount == 0) {
                System.out.println("No students available to calculate average.");
                return;
            }
            int totalScore = 0;

            for (int i = 0; i < studentCount; i++) {
                totalScore += scores[i];
            }
            double averageScore = (double) totalScore / studentCount;
            System.out.println("Average Score: " + averageScore);
        
        }
    
    }