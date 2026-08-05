package com.cognizant.tdd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CalculatorServiceTest {

    @Mock
    private MathOperation mathOperation;

    @InjectMocks
    private CalculatorService calculatorService;

    @Test
    public void testPerformAddition() {
        // Arrange
        when(mathOperation.add(10, 20)).thenReturn(30);

        // Act
        int result = calculatorService.performAddition(10, 20);

        // Assert
        assertEquals(30, result);
        verify(mathOperation).add(10, 20);
    }

    @Test
    public void testPerformDivision() {
        // Arrange
        when(mathOperation.divide(40, 2)).thenReturn(20);

        // Act
        int result = calculatorService.performDivision(40, 2);

        // Assert
        assertEquals(20, result);
        verify(mathOperation).divide(40, 2);
    }

    @Test
    public void testPerformDivisionByZero() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            calculatorService.performDivision(40, 0);
        });
    }
}
