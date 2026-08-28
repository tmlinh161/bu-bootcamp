import org.junit.jupiter.api.Test; 
import static org.junit.jupiter.api.Assertions.*; 
import java.util.ArrayList; 
import java.util.Arrays; 
 
public class GradeAnalyzerTest { 
 
    @Test
    void calculateAverage_returnsZero_whenListIsEmpty() { 
        ArrayList<Integer> scores = new ArrayList<>(); 
        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores)); 
    } 
 
    @Test
    void calculateAverage_returnsCorrectAverage_forTypicalScores() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(80, 90, 100)); 
        assertEquals(90.0, GradeAnalyzer.calculateAverage(scores));
    }
 
    @Test
    void calculateAverage_returnsSingleValue_whenListHasOneItem() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(67)); 
        assertEquals(67.0, GradeAnalyzer.calculateAverage(scores));
    } 
 
    @Test
    void calculateAverage_returnsDouble_notInteger() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(3, 4)); 
        assertEquals(3.5, GradeAnalyzer.calculateAverage(scores)); 
    } 
 
    @Test 
    void calculateAverage_handlesAllSameValues() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(1, 1, 1)); 
        assertEquals(1.0, GradeAnalyzer.calculateAverage(scores)); 
    }

    //Lily's test:
    @Test
    void size_correctNumberofScores() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(25, 99, 99, 100, 45));
        assertEquals(5, scores.size());
    }

    @Test
    void get_FirstScoreInvalid() {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(-7, 99, 99, 100, 45));
        assertTrue(scores.get(0) < 0);
    }
}