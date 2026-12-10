package student;

public class myStudentGrade {
    private int[][] scores;
    private int numberOfStudents;
    private int numberOfSubjects;

    private static final int minimum_score = 0;
    private static final int maximum_score = 100;
    private static final int pass_mark = 40;

    public myStudentGrade(int numberOfStudents, int numberOfSubjects) {
        this.numberOfStudents = numberOfStudents;
        this.numberOfSubjects = numberOfSubjects;
        scores = new int[numberOfStudents][numberOfSubjects];
    }

    public static boolean isValidScore(int score) {
        return score >= minimum_score&& score <= maximum_score;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public int getNumberOfSubjects() {
        return numberOfSubjects;
    }

    public void recordScore(int studentIndex, int subjectIndex, int score) {
        if (!isValidScore(score)) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        scores[studentIndex][subjectIndex] = score;
    }

    public int getScore(int studentIndex, int subjectIndex) {
        return scores[studentIndex][subjectIndex];
    }

    public int getStudentTotal(int studentIndex) {
        int studentTotal = 0;
        for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
            studentTotal += scores[studentIndex][subjectIndex];
        }
        return studentTotal;
    }

    public double getStudentAverage(int studentIndex) {
        return (double) getStudentTotal(studentIndex) / numberOfSubjects;
    }

    public int getStudentPosition(int studentIndex) {
        int studentTotal = getStudentTotal(studentIndex);
        int position = 1;

        for (int otherStudentIndex = 0; otherStudentIndex < numberOfStudents; otherStudentIndex++) {
            int otherStudentTotal = getStudentTotal(otherStudentIndex);
            if (otherStudentTotal > studentTotal) {
                position++;
            }
        }
        return position;
    }

    public int getBestStudent() {
        int bestStudentIndex = 0;

        for (int studentIndex = 1; studentIndex < numberOfStudents; studentIndex++) {
            if (getStudentTotal(studentIndex) > getStudentTotal(bestStudentIndex)) {
                bestStudentIndex = studentIndex;
            }
        }
        return bestStudentIndex;
    }

    public int getWorstStudent() {
        int worstStudentIndex = 0;

        for (int studentIndex = 1; studentIndex < numberOfStudents; studentIndex++) {
            if (getStudentTotal(studentIndex) < getStudentTotal(worstStudentIndex)) {
                worstStudentIndex = studentIndex;
            }
        }
        return worstStudentIndex;
    }

    public int getSubjectTotal(int subjectIndex) {
        int subjectTotal = 0;
        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            subjectTotal += scores[studentIndex][subjectIndex];
        }
        return subjectTotal;
    }

    public double getSubjectAverage(int subjectIndex) {
        return (double) getSubjectTotal(subjectIndex) / numberOfStudents;
    }

    public int getHighestScoringStudent(int subjectIndex) {
        int highestScoringStudentIndex = 0;

        for (int studentIndex = 1; studentIndex < numberOfStudents; studentIndex++) {
            int currentScore = scores[studentIndex][subjectIndex];
            int highestScore = scores[highestScoringStudentIndex][subjectIndex];

            if (currentScore > highestScore) {
                highestScoringStudentIndex = studentIndex;
            }
        }
        return highestScoringStudentIndex;
    }

    public int getLowestScoringStudent(int subjectIndex) {
        int lowestScoringStudentIndex = 0;

        for (int studentIndex = 1; studentIndex < numberOfStudents; studentIndex++) {
            int currentScore = scores[studentIndex][subjectIndex];
            int lowestScore = scores[lowestScoringStudentIndex][subjectIndex];

            if (currentScore < lowestScore) {
                lowestScoringStudentIndex = studentIndex;
            }
        }
        return lowestScoringStudentIndex;
    }

    public int getNumberOfPasses(int subjectIndex) {
        int numberOfPasses = 0;

        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            if (scores[studentIndex][subjectIndex] >= pass_mark) {
                numberOfPasses++;
            }
        }
        return numberOfPasses;
    }

    public int getNumberOfFails(int subjectIndex) {
        return numberOfStudents - getNumberOfPasses(subjectIndex);
    }

    public int getHardestSubject() {
        int hardestSubjectIndex = 0;

        for (int subjectIndex = 1; subjectIndex < numberOfSubjects; subjectIndex++) {
            if (getNumberOfFails(subjectIndex) > getNumberOfFails(hardestSubjectIndex)) {
                hardestSubjectIndex = subjectIndex;
            }
        }
        return hardestSubjectIndex;
    }

    public int getEasiestSubject() {
        int easiestSubjectIndex = 0;

        for (int subjectIndex = 1; subjectIndex < numberOfSubjects; subjectIndex++) {
            if (getSubjectAverage(subjectIndex) > getSubjectAverage(easiestSubjectIndex)) {
                easiestSubjectIndex = subjectIndex;
            }
        }
        return easiestSubjectIndex;
    }

    public int[] getOverallHighest() {
        int highestStudentIndex = 0;
        int highestSubjectIndex = 0;
        int highestScore = scores[0][0];

        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
                int currentScore = scores[studentIndex][subjectIndex];

                if (currentScore > highestScore) {
                    highestScore = currentScore;
                    highestStudentIndex = studentIndex;
                    highestSubjectIndex = subjectIndex;
                }
            }
        }
        return new int[]{highestStudentIndex, highestSubjectIndex, highestScore};
    }

    public int[] getOverallLowest() {
        int lowestStudentIndex = 0;
        int lowestSubjectIndex = 0;
        int lowestScore = scores[0][0];

        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
                int currentScore = scores[studentIndex][subjectIndex];

                if (currentScore < lowestScore) {
                    lowestScore = currentScore;
                    lowestStudentIndex = studentIndex;
                    lowestSubjectIndex = subjectIndex;
                }
            }
        }
        return new int[]{lowestStudentIndex, lowestSubjectIndex, lowestScore};
    }

    public int getClassTotal() {
        int classTotal = 0;

        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            classTotal += getStudentTotal(studentIndex);
        }
        return classTotal;
    }

    public double getClassAverage() {
        return (double) getClassTotal() / numberOfStudents;
    }
}