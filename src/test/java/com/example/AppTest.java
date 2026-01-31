package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

// import static org.junit.Assert.assertTrue;

// import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }

    @Test
    public void test() {

        assertEquals(App.fooExpected(false, false, true), "qux");
        assertEquals(App.fooBlock(false, false, true), "qux");
        ;

    }

    @Property
    public void ぷろぱちーてすと(@ForAll boolean f, @ForAll boolean f2, @ForAll boolean f3) {

        assertEquals(App.fooExpected(f, f2, f3), App.fooBlock(f, f2, f3), "block");
        assertEquals(App.fooExpected(f, f2, f3), App.fooCond(f, f2, f3), "cond");
        assertEquals(App.fooExpected(f, f2, f3), App.fooCond2(f, f2, f3), "cond2");
        assertEquals(App.fooExpected(f, f2, f3), App.fooSwitch(f, f2, f3), "switch");

    }

    @Property
    public void ぷろぱちーてすと2(@ForAll boolean f, @ForAll boolean f2, @ForAll boolean f3) {

        assertEquals(App.fooExpected(f, f2, f3), App.fooCond3(f, f2, f3), "cond3");
    }
    // @Test
    // public void alwaysfail() {
    // assertTrue(false);
    // }
}
