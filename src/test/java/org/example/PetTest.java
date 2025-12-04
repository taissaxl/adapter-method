package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    @Test
    void deveRetornarPortePet() {
        Pet pet = new Pet();
        pet.setPorte("Grande");

        assertEquals("Grande", pet.getPorte());
    }

    @Test
    void deveRetornarPesoPet() {
        Pet pet = new Pet();
        pet.setPorte("Grande");

        assertEquals(30.0f, pet.getPeso());
    }

}