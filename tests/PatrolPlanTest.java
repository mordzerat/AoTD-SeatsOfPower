package data.scripts.patrolfleet.managers;

import data.scripts.patrolfleet.utilis.BalancedFleetAllocator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Run with java -ea. No running game or xCORE installation is needed. */
public final class PatrolPlanTest {
    public static void main(String[] args) {
        List<String> bases = new ArrayList<>(List.of("b", "a", "c"));
        Map<String, String> previous = new LinkedHashMap<>();
        for (int i = 0; i < 100; i++) {
            previous.put("fleet-" + i, i % 4 == 0 ? null : i % 3 == 0 ? "lost" : "b");
        }
        var first = new PatrolPlan.SystemInput("one", bases, previous);
        var second = new PatrolPlan.SystemInput("two", List.of(), Map.of("orphan", "gone"));
        var plan = new PatrolPlan(List.of(first, second));
        var expected = BalancedFleetAllocator.allocate(bases, previous);
        expected.put("orphan", null);
        plan.prepare();
        bases.remove("b");
        previous.remove("fleet-0");
        assert !plan.matches(List.of(new PatrolPlan.SystemInput("one", bases, previous), second));
        assert !plan.matches(List.of(first));
        assert plan.matches(List.of(first, second));
        assert plan.resolve().equals(expected);
        assert plan.resolve() == plan.resolve();
        plan.cancel();
    }
}
