package de.bht.pr2.lab02.part2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
public class TestTeil2 {


    private int[] array;
    private int[] erwartet;

    @BeforeEach
    void vorbereiten() {
        array = new int[]{5, 2, 8, 1, 9, 3};
        erwartet = new int[]{1, 2, 3, 5, 8, 9};
    }

    // BubbleSort testen

    @Test
    void testeBubbleSort() {

        // Act
        int[] ergebnis = BubbleSort.sort(array);

        // Assert
        assertArrayEquals(erwartet, ergebnis);
    }

    // InsertionSort testen

    @Test
    void testeInsertionSort() {

        // Act
        int[] ergebnis = InsertionSort.sort(array);

        // Assert
        assertArrayEquals(erwartet, ergebnis);
    }

    // QuickSort testen

    @Test
    void testeQuickSort() {

        // Act
        int[] ergebnis = QuickSort.sort(array);

        // Assert
        assertArrayEquals(erwartet, ergebnis);
    }
}



