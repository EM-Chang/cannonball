package com.nhnacademy.games.cannonball;

import java.lang.reflect.Method;
import javafx.application.Application;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CannonGameWithPaneTest {

    @Test
    void classExtendsApplication() {
        assertTrue(Application.class.isAssignableFrom(CannonGameWithPane.class));
    }

    @Test
    void mainMethodExists() throws Exception {
        Method main = CannonGameWithPane.class.getDeclaredMethod("main", String[].class);
        assertNotNull(main);
    }
}
