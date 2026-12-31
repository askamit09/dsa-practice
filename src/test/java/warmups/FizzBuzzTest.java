package warmups;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

    @Test
    void returnsFizzBuzzUpToFifteen(){
        int n = 15;
        FizzBuzz solver = new FizzBuzz();

        assertEquals(List.of("1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"), solver.fizzBuzz(n));
    }

    @Test
    void returnsJustOneForNOne(){
        int n = 1;
        FizzBuzz solver = new FizzBuzz();


        assertEquals(List.of("1"), solver.fizzBuzz(n));
    }

}