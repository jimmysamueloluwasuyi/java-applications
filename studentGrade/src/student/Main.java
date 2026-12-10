package student;

public class Main {
    public static void main(String[] args) {
        myStudentGrade gradeBook = new myStudentGrade(4, 3);

        gradeBook.recordScore(0, 0, 67);
        gradeBook.recordScore(0, 1, 21);
        gradeBook.recordScore(0, 2, 49);

        gradeBook.recordScore(1, 0, 98);
        gradeBook.recordScore(1, 1, 62);
        gradeBook.recordScore(1, 2, 56);

        gradeBook.recordScore(2, 0, 93);
        gradeBook.recordScore(2, 1, 34);
        gradeBook.recordScore(2, 2, 27);

        gradeBook.recordScore(3, 0, 78);
        gradeBook.recordScore(3, 1, 83);
        gradeBook.recordScore(3, 2, 66);

        System.out.println("NUMBER OF STUDENTS AND SUBJECTS");
        System.out.println("Students: " + gradeBook.getNumberOfStudents());
        System.out.println("Subjects: " + gradeBook.getNumberOfSubjects());
        System.out.println();

        System.out.println("RECORDED SCORES");
        for (int studentIndex = 0; studentIndex < gradeBook.getNumberOfStudents(); studentIndex++) {
            for (int subjectIndex = 0; subjectIndex < gradeBook.getNumberOfSubjects(); subjectIndex++) {
                int studentNumber = studentIndex + 1;
                int subjectNumber = subjectIndex + 1;

                System.out.println("Student " + studentNumber + ", Subject " + subjectNumber + ": "
                        + gradeBook.getScore(studentIndex, subjectIndex));
            }
        }
        System.out.println();

        System.out.println("UNRECORDED SCORE");
        myStudentGrade emptyGradeBook = new myStudentGrade(2, 2);
        System.out.println("Score in an empty grade book: " + emptyGradeBook.getScore(1, 1));
        System.out.println();

        System.out.println("STUDENTS");
        for (int studentIndex = 0; studentIndex < gradeBook.getNumberOfStudents(); studentIndex++) {
            int studentNumber = studentIndex + 1;

            System.out.println("Student " + studentNumber);
            System.out.println("Total: " + gradeBook.getStudentTotal(studentIndex));
            System.out.println("Average: " + gradeBook.getStudentAverage(studentIndex));
            System.out.println("Position: " + gradeBook.getStudentPosition(studentIndex));
            System.out.println();
        }

        System.out.println("TIED STUDENTS");
        myStudentGrade tiedGradeBook = new myStudentGrade(3, 1);
        tiedGradeBook.recordScore(0, 0, 80);
        tiedGradeBook.recordScore(1, 0, 80);
        tiedGradeBook.recordScore(2, 0, 50);
        System.out.println("Student 1 position: " + tiedGradeBook.getStudentPosition(0));
        System.out.println("Student 2 position: " + tiedGradeBook.getStudentPosition(1));
        System.out.println("Student 3 position: " + tiedGradeBook.getStudentPosition(2));
        System.out.println();

        System.out.println("SUBJECTS");
        for (int subjectIndex = 0; subjectIndex < gradeBook.getNumberOfSubjects(); subjectIndex++) {
            int subjectNumber = subjectIndex + 1;
            int highestScoringStudentNumber = gradeBook.getHighestScoringStudent(subjectIndex) + 1;
            int lowestScoringStudentNumber = gradeBook.getLowestScoringStudent(subjectIndex) + 1;

            System.out.println("Subject " + subjectNumber);
            System.out.println("Total: " + gradeBook.getSubjectTotal(subjectIndex));
            System.out.println("Average: " + gradeBook.getSubjectAverage(subjectIndex));
            System.out.println("Passes: " + gradeBook.getNumberOfPasses(subjectIndex));
            System.out.println("Fails: " + gradeBook.getNumberOfFails(subjectIndex));
            System.out.println("Highest scoring student: " + highestScoringStudentNumber);
            System.out.println("Lowest scoring student: " + lowestScoringStudentNumber);
            System.out.println();
        }

        System.out.println("PASS MARK BOUNDARY");
        myStudentGrade boundaryGradeBook = new myStudentGrade(2, 1);
        boundaryGradeBook.recordScore(0, 0, 40);
        boundaryGradeBook.recordScore(1, 0, 39);
        System.out.println("Passes (40 and 39): " + boundaryGradeBook.getNumberOfPasses(0));
        System.out.println("Fails (40 and 39): " + boundaryGradeBook.getNumberOfFails(0));
        System.out.println();

        System.out.println("CLASS");
        int bestStudentNumber = gradeBook.getBestStudent() + 1;
        int worstStudentNumber = gradeBook.getWorstStudent() + 1;
        int hardestSubjectNumber = gradeBook.getHardestSubject() + 1;
        int easiestSubjectNumber = gradeBook.getEasiestSubject() + 1;

        System.out.println("Best student: " + bestStudentNumber);
        System.out.println("Worst student: " + worstStudentNumber);
        System.out.println("Hardest subject: " + hardestSubjectNumber);
        System.out.println("Easiest subject: " + easiestSubjectNumber);
        System.out.println("Class total: " + gradeBook.getClassTotal());
        System.out.println("Class average: " + gradeBook.getClassAverage());
        System.out.println();

        System.out.println("OVERALL HIGHEST AND LOWEST");
        int[] overallHighest = gradeBook.getOverallHighest();
        int highestStudentNumber = overallHighest[0] + 1;
        int highestSubjectNumber = overallHighest[1] + 1;
        int highestScore = overallHighest[2];
        System.out.println("Highest score: " + highestScore
                + " by Student " + highestStudentNumber
                + " in Subject " + highestSubjectNumber);

        int[] overallLowest = gradeBook.getOverallLowest();
        int lowestStudentNumber = overallLowest[0] + 1;
        int lowestSubjectNumber = overallLowest[1] + 1;
        int lowestScore = overallLowest[2];
        System.out.println("Lowest score: " + lowestScore
                + " by Student " + lowestStudentNumber
                + " in Subject " + lowestSubjectNumber);
        System.out.println();

        System.out.println("VALID SCORES");
        System.out.println("Is 0 valid? " + myStudentGrade.isValidScore(0));
        System.out.println("Is 50 valid? " + myStudentGrade.isValidScore(50));
        System.out.println("Is 100 valid? " + myStudentGrade.isValidScore(100));
        System.out.println("Is -1 valid? " + myStudentGrade.isValidScore(-1));
        System.out.println("Is 101 valid? " + myStudentGrade.isValidScore(101));
        System.out.println();

        System.out.println("INVALID SCORES");
        try {
            gradeBook.recordScore(0, 0, -1);
        } catch (IllegalArgumentException exception) {
            System.out.println("Recording -1 failed: " + exception.getMessage());
        }

        try {
            gradeBook.recordScore(0, 0, 101);
        } catch (IllegalArgumentException exception) {
            System.out.println("Recording 101 failed: " + exception.getMessage());
        }

        System.out.println("Student 1, Subject 1 is still: " + gradeBook.getScore(0, 0));
        System.out.println();

        System.out.println("OUT OF RANGE INDEXES");
        try {
            gradeBook.getScore(4, 0);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Student index 4 is out of range");
        }

        try {
            gradeBook.getScore(0, 3);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Subject index 3 is out of range");
        }
    }
}
