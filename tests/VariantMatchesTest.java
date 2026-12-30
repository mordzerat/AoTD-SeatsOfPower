package data.ui.patrolfleet.templates.shiplist.components;

import java.util.ArrayList;
import java.util.List;

/** Run with -ea, including once without xCORE on the runtime classpath. */
public final class VariantMatchesTest {
    public static void main(String[] args) {
        var hulls = new ArrayList<String>();
        var variants = new ArrayList<String>();
        for (int i = 0; i < 300; i++) {
            hulls.add("hull_" + i + "_");
            variants.add("mod_hull_" + (2 * i) + "_Custom");
        }
        var plan = new VariantMatches(hulls, variants);
        plan.prepare();
        assert plan.current(variants);
        var snapshot = List.copyOf(variants);
        variants.clear();
        assert !plan.current(variants);
        assert plan.current(snapshot);
        for (String id : hulls) {
            assert plan.contains(id) == snapshot.stream().anyMatch(v -> v.contains(id));
        }
        assert plan.contains("hull_500_");  // Learned after opening Military.
        assert !plan.contains("HULL_0_");
        plan.cancel();
        var replacement = new VariantMatches(hulls, variants);
        replacement.prepare();
        assert !replacement.contains("hull_0_");
    }
}
