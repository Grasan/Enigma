package test;

import org.junit.jupiter.api.Test;
import src.Reflector;
import src.Rotor;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReflectorTest {
    Rotor rotor = new Rotor(0, "EKMFLGDQVZNTOWYHXUSPAIBRCJ");

    @Test
    public void standardReflection() {
        Reflector reflector = new Reflector(rotor);

        char reflectedChar = reflector.reflect('A');

        assertEquals('N', reflectedChar);
    }

    @Test
    public void customReflection() {
        Reflector reflector = new Reflector(rotor, 20);

        char reflectedChar = reflector.reflect('A');

        assertEquals('U', reflectedChar);
    }
}
