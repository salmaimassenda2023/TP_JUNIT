package com.example.project;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;




@DisplayName("Tests de la classe Calculator")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Nested
    @DisplayName("Tests des cas normaux")
    class CasNormaux {

        @Test
        @DisplayName("Addition de deux nombres positifs")
        void testAdditionNombresPositifs() {
            int resultat = calculator.add(5, 3);
            assertEquals(8, resultat, "5 + 3 devrait être égal à 8");
        }

        @Test
        @DisplayName("Addition de deux nombres négatifs")
        void testAdditionNombresNegatifs() {
            int resultat = calculator.add(-5, -3);
            assertEquals(-8, resultat, "-5 + (-3) devrait être égal à -8");
        }

        @Test
        @DisplayName("Addition d'un nombre positif et un nombre négatif")
        void testAdditionPositifEtNegatif() {
            int resultat = calculator.add(10, -4);
            assertEquals(6, resultat, "10 + (-4) devrait être égal à 6");
        }

    }


    //  Tests des cas limites
    @Nested
    @DisplayName("Tests des cas limites")
    class CasLimites {

        @Test
        @DisplayName("Addition avec zéro")
        void testAdditionAvecZero() {
            int resultat1 = calculator.add(5, 0);
            assertEquals(5, resultat1, "5 + 0 devrait rester 5");

            int resultat2 = calculator.add(0, 10);
            assertEquals(10, resultat2, "0 + 10 devrait rester 10");
        }

        @Test
        @DisplayName("Addition qui donne exactement zéro")
        void testAdditionVerZero() {
            // TEST 2 : Addition d'un nombre positif et son négatif donne 0
            int resultat = calculator.add(100, -100);
            assertEquals(0, resultat, "100 + (-100) devrait être égal à 0");
        }
    }


}