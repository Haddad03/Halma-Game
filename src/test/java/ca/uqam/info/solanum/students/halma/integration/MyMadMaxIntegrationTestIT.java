package ca.uqam.info.solanum.students.halma.integration;

import org.junit.Test;

public class MyMadMaxIntegrationTestIT extends StarArtificialIntelligenceRunnerIT {

    @Test
    public void testSixMadMax() {
        competeArtificialIntelligences(2, new String[] {
                "AI", "AI", "AI", "AI", "AI", "AI"
        });
    }
}
