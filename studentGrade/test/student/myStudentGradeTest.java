package student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class myStudentGradeTest {
    private myStudentGrade gradeBook;

    @BeforeEach
    public void setUp() {
        gradeBook = new myStudentGrade(4, 3);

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
    }

    @Test
    public void testThat_IShouldHave_FourStudents() {
        assertEquals(4, gradeBook.getNumberOfStudents());
    }

    @Test
    public void testThat_IShouldHave_ThreeSubjects() {
        assertEquals(3, gradeBook.getNumberOfSubjects());
    }

    @Test
    public void testThat_IShouldRecord_EveryScore() {
        assertEquals(67, gradeBook.getScore(0, 0));
        assertEquals(21, gradeBook.getScore(0, 1));
        assertEquals(56, gradeBook.getScore(1, 2));
        assertEquals(66, gradeBook.getScore(3, 2));
    }

    @Test
    public void testThat_ICanReturnZero_ForUnrecordedScore() {
        myStudentGrade emptyGradeBook = new myStudentGrade(2, 2);

        assertEquals(0, emptyGradeBook.getScore(1, 1));
    }

    @Test
    public void testThat_ICanCalculate_TotalFor_EveryStudent() {
        assertEquals(137, gradeBook.getStudentTotal(0));
        assertEquals(216, gradeBook.getStudentTotal(1));
        assertEquals(154, gradeBook.getStudentTotal(2));
        assertEquals(227, gradeBook.getStudentTotal(3));
    }

    @Test
    public void testThat_ICanCalculate_AverageFor_EveryStudent() {
        assertEquals(45.67, gradeBook.getStudentAverage(0), 0.01);
        assertEquals(72.0, gradeBook.getStudentAverage(1), 0.01);
        assertEquals(51.33, gradeBook.getStudentAverage(2), 0.01);
        assertEquals(75.67, gradeBook.getStudentAverage(3), 0.01);
    }

    @Test
    public void testThat_ICanCalculate_PositionFor_EveryStudent() {
        assertEquals(4, gradeBook.getStudentPosition(0));
        assertEquals(2, gradeBook.getStudentPosition(1));
        assertEquals(3, gradeBook.getStudentPosition(2));
        assertEquals(1, gradeBook.getStudentPosition(3));
    }

    @Test
    public void testThat_ICanGiveTied_StudentsThe_SamePosition() {
        myStudentGrade tiedGradeBook = new myStudentGrade(3, 1);
        tiedGradeBook.recordScore(0, 0, 80);
        tiedGradeBook.recordScore(1, 0, 80);
        tiedGradeBook.recordScore(2, 0, 50);

        assertEquals(1, tiedGradeBook.getStudentPosition(0));
        assertEquals(1, tiedGradeBook.getStudentPosition(1));
        assertEquals(3, tiedGradeBook.getStudentPosition(2));
    }

    @Test
    public void testThat_ICanCalculate_TotalFor_EverySubject() {
        assertEquals(336, gradeBook.getSubjectTotal(0));
        assertEquals(200, gradeBook.getSubjectTotal(1));
        assertEquals(198, gradeBook.getSubjectTotal(2));
    }

    @Test
    public void testThat_ICanCalculate_AverageFor_EverySubject() {
        assertEquals(84.0, gradeBook.getSubjectAverage(0), 0.01);
        assertEquals(50.0, gradeBook.getSubjectAverage(1), 0.01);
        assertEquals(49.5, gradeBook.getSubjectAverage(2), 0.01);
    }

    @Test
    public void testThat_ICanFindHighest_ScoringStudentIn_EverySubject() {
        assertEquals(1, gradeBook.getHighestScoringStudent(0));
        assertEquals(3, gradeBook.getHighestScoringStudent(1));
        assertEquals(3, gradeBook.getHighestScoringStudent(2));
    }

    @Test
    public void testThat_ICanFindLowest_ScoringStudent_InEverySubject() {
        assertEquals(0, gradeBook.getLowestScoringStudent(0));
        assertEquals(0, gradeBook.getLowestScoringStudent(1));
        assertEquals(2, gradeBook.getLowestScoringStudent(2));
    }

    @Test
    public void testThat_ICountPasses_AndFailsFor_EverySubject() {
        assertEquals(4, gradeBook.getNumberOfPasses(0));
        assertEquals(0, gradeBook.getNumberOfFails(0));

        assertEquals(2, gradeBook.getNumberOfPasses(1));
        assertEquals(2, gradeBook.getNumberOfFails(1));

        assertEquals(3, gradeBook.getNumberOfPasses(2));
        assertEquals(1, gradeBook.getNumberOfFails(2));
    }

    @Test
    public void testThat_ICanTreatPassMark_AsPassAndOne_BelowAsFail() {
        myStudentGrade boundaryGradeBook = new myStudentGrade(2, 1);
        boundaryGradeBook.recordScore(0, 0, 40);
        boundaryGradeBook.recordScore(1, 0, 39);

        assertEquals(1, boundaryGradeBook.getNumberOfPasses(0));
        assertEquals(1, boundaryGradeBook.getNumberOfFails(0));
    }

    @Test
    public void testThat_ICanFindHardest_SubjectAsTheOne_WithMostFails() {
        assertEquals(1, gradeBook.getHardestSubject());
    }

    @Test
    public void testThat_IShouldFindEasiestSubject_AsTheOneWith_HighestAverage() {
        assertEquals(0, gradeBook.getEasiestSubject());
    }

    @Test
    public void testThat_ICanFind_OverallHighestScore() {
        assertArrayEquals(new int[]{1, 0, 98}, gradeBook.getOverallHighest());
    }

    @Test
    public void testThat_ICanFind_OverallLowestScore() {
        assertArrayEquals(new int[]{0, 1, 21}, gradeBook.getOverallLowest());
    }

    @Test
    public void testThat_ICanFind_BestStudent() {
        assertEquals(3, gradeBook.getBestStudent());
    }

    @Test
    public void testThat_ICanFind_WorstStudent() {
        assertEquals(0, gradeBook.getWorstStudent());
    }

    @Test
    public void testThat_ICanCalculate_ClassTotal() {
        assertEquals(734, gradeBook.getClassTotal());
    }

    @Test
    public void testThat_ICanCalculate_ClassAverage_AsAverageOf_StudentTotals() {
        assertEquals(183.5, gradeBook.getClassAverage(), 0.01);
    }

    @Test
    public void testThat_ICanAcceptScores_FromZero_ToHundred() {
        assertTrue(myStudentGrade.isValidScore(0));
        assertTrue(myStudentGrade.isValidScore(50));
        assertTrue(myStudentGrade.isValidScore(100));
    }

    @Test
    public void testThat_ICanRejectScores_OutsideZero_ToHundred() {
        assertFalse(myStudentGrade.isValidScore(-1));
        assertFalse(myStudentGrade.isValidScore(101));
    }

    @Test
    public void testThat_ICanThrow_WhenRecordingScore_BelowZero() {
        assertThrows(IllegalArgumentException.class, () -> gradeBook.recordScore(0, 0, -1));
    }

    @Test
    public void testThat_IShouldThrow_WhenRecordingScore_Above100() {
        assertThrows(IllegalArgumentException.class, () -> gradeBook.recordScore(0, 0, 101));
    }

    @Test
    public void testThat_IShouldNotChange_ExistingScoreWhen_InvalidScore_IsRejected() {
        assertThrows(IllegalArgumentException.class, () -> gradeBook.recordScore(0, 0, 101));

        assertEquals(67, gradeBook.getScore(0, 0));
    }

    @Test
    public void testThat_IShouldThrow_WhenStudentIndex_IsOutOfRange() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> gradeBook.getScore(4, 0));
    }

    @Test
    public void testThat_IShouldThrow_WhenSubjectIndex_IsOutOfRange() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> gradeBook.getScore(0, 3));
    }
}