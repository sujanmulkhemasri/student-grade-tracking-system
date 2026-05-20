import java.util.Scanner;
public class Student_Grade_Tracking_System {
    public static void main(String[] args) {
        System.out.println("Welcome to Student Tracker System!!!");
        /*
        Excellent :- 10 , A+ :- 9 , A :- 8 , B+ :- 7 , B :- 6 , C+ :- 5, F :- 0-4
         */

        System.out.println();
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the no.of Students grades to be analyzed: ");
        int no_of_stud=sc.nextInt();



        System.out.println("Enter the class and section of the students grades to be entered: ");
        System.out.println("Class: ");
        sc.nextInt();
        System.out.println("Section: ");
        sc.next();



        int i, low=Integer.MAX_VALUE, sum=0, high=0,j=-1 , k=0 ,c=0 ,f_c=0, m=0, n=0 , l=0;

        
        String[] name= new String[no_of_stud];
        int[] roll=new int[no_of_stud];
        int[] grade=new int[no_of_stud];


        for(i=0;i<no_of_stud;i++){
            System.out.println("Enter Roll number of the Student " + (i+1));
            roll[i]=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter the name of the Student "+ (i+1));
            name[i]= sc.nextLine();
            System.out.println("Enter the grade of the Student " + (i+1));
            grade[i]=sc.nextInt();


            if(grade[i]==10)
                c++;

            if(grade[i]<=4)
                f_c++;
        }


        System.out.println();
        System.out.println();


        //Input completion message
        System.out.println("The details stored successfully!!!\nAnalyzing the grades of the Students");
        System.out.println();
        System.out.println();


        System.out.println("The Student summary report is here: ");
        System.out.println();


        String[] highNames= new String[c];
        int[] highRolls= new int[c];
        int[] failures_rolls= new int[f_c];
        String[] failures=new String[f_c];
        

        for(i=0;i<no_of_stud;i++){
            //Student wise display in "Roll Number: roll --> Grade: grade" Manner  
            System.out.print("Roll Number: " + roll[i]);
            System.out.print(" --> ");
            System.out.print("Grade: "+ grade[i]);
            System.out.print(" --> ");
            System.out.println(name[i]);

            if(grade[i]>=high){
                high=grade[i];
                if(grade[i]==10){
                highRolls[m++]=roll[i];
                highNames[n++]=name[i];
                }
            }

            if(grade[i]<low)
                low=grade[i];

            sum += grade[i];

            if(grade[i]<=4){
                failures[++j]=name[i];
                failures_rolls[l++]=roll[i];
                k=j;
            }



        }



        System.out.println();
        System.out.println();


        // highest, lowest, and average grades display
        //highest grade student name display
        System.out.println("The highest grade among the Students is: "+ high);
        System.out.println("The lowest grade among the Students is: "+ low);
        System.out.println("The average grade among the Students is : "+ sum/no_of_stud);


        System.out.println();
        System.out.println();



        //Toppers names and roll numbers display
        System.out.println("The Students with highest grade(grade - 10) is(are) : ");
        if(c==0)
            System.out.println("No 10 grader Students present!!!");
        else{
        for(i=0;i<c;i++)
        {
            System.out.print("Roll: " + highRolls[i]);
            System.out.print(" --> ");
            System.out.println(highNames[i]);
        }
        }


        System.out.println();
        System.out.println();


        // failures names display
        System.out.println("The failures are : ");
        if(f_c == 0)
            System.out.println("No failure Students present!!!");
        else{
        for(i=0;i<f_c;i++)
        {
            System.out.println("*" + failures[i] + "- Roll : " + failures_rolls[i]);
        }
        }

        

    }
}
