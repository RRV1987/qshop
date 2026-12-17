package io.github.rrv1987.qshop;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModularityTest {

    @Test
    void applicationModulesAreConsistent() {
        ApplicationModules.of(QshopApplication.class).verify();
    }
}
