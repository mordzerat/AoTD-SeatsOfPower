package data.scripts.patrolfleet.managers;

import data.scripts.patrolfleet.utilis.BalancedFleetAllocator;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/** One plan per distinct set of fleets, assignments and eligible bases. */
final class PatrolPlan {
    record SystemInput(String id, List<String> bases, Map<String, String> previous) {
        SystemInput {
            bases = List.copyOf(bases);
            // Unassigned fleets have null base IDs, which Map.copyOf rejects.
            previous = Collections.unmodifiableMap(new LinkedHashMap<>(previous));
        }
    }

    private final List<SystemInput> inputs;
    private Map<String, String> result;
    private Runnable cancel;

    PatrolPlan(List<SystemInput> inputs) {
        this.inputs = List.copyOf(inputs);
    }

    boolean matches(List<SystemInput> current) {
        return inputs.equals(current);
    }

    void prepare() {
        if (result != null || cancel != null || inputs.isEmpty()) return;
        cancel = Jobs.submit(inputs, assignments -> {
            result = assignments;
            cancel = null;
        });
    }

    void cancel() {
        if (cancel != null) cancel.run();
        cancel = null;
    }

    Map<String, String> resolve() {
        if (result == null) {
            cancel();
            result = allocate(inputs);
        }
        return result;
    }

    private static Map<String, String> allocate(List<SystemInput> inputs) {
        Map<String, String> assignments = new LinkedHashMap<>();
        for (SystemInput system : inputs) {
            assignments.putAll(BalancedFleetAllocator.allocate(system.bases(), system.previous()));
        }
        return Collections.unmodifiableMap(assignments);
    }

    private static final class Jobs {
        static Runnable submit(List<SystemInput> snapshot, Consumer<Map<String, String>> done) {
            try {
                if (xcore.XCoreJobs.apiVersion() != 1) return null;
                return xcore.XCoreJobs.trySubmit("aotd_sop", () -> allocate(snapshot), done,
                        error -> done.accept(null)).<Runnable>map(job -> job::cancel).orElse(null);
            } catch (NoClassDefFoundError | NoSuchMethodError unavailable) {
                return null;
            }
        }
    }
}
