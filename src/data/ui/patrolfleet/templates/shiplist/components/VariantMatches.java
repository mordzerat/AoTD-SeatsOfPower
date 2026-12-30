package data.ui.patrolfleet.templates.shiplist.components;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/** Military's fallback for hulls with no variants in the game's direct index. */
final class VariantMatches {
    private final Set<String> hulls;
    private final List<String> variants;
    private Set<String> matches;
    private Runnable cancel;

    VariantMatches(Collection<String> hulls, Collection<String> variants) {
        this.hulls = Set.copyOf(hulls);
        this.variants = List.copyOf(variants);
    }

    void prepare() {
        if (matches == null && cancel == null && (long) hulls.size() * variants.size() >= 50_000) {
            cancel = Jobs.submit(hulls, variants, result -> {
                matches = result;
                cancel = null;
            });
        }
    }

    boolean current(Collection<String> ids) {
        return variants.equals(List.copyOf(ids));
    }

    boolean contains(String hull) {
        if (!hulls.contains(hull)) return find(hull, variants);
        if (matches == null) {
            cancel();
            matches = scan(hulls, variants);
        }
        return matches.contains(hull);
    }

    void cancel() {
        if (cancel != null) cancel.run();
        cancel = null;
    }

    static boolean find(String hull, Collection<String> ids) {
        for (String id : ids) if (id.contains(hull)) return true;
        return false;
    }

    private static Set<String> scan(Set<String> hulls, List<String> variants) {
        Set<String> found = new HashSet<>();
        for (String hull : hulls) if (find(hull, variants)) found.add(hull);
        return Set.copyOf(found);
    }

    private static final class Jobs {
        static Runnable submit(Set<String> hulls, List<String> variants, Consumer<Set<String>> success) {
            try {
                if (xcore.XCoreJobs.apiVersion() != 1) return null;
                return xcore.XCoreJobs.trySubmit("aotd_sop", () -> scan(hulls, variants), success,
                        error -> success.accept(null)).<Runnable>map(job -> job::cancel).orElse(null);
            } catch (NoClassDefFoundError | NoSuchMethodError unavailable) {
                return null;
            }
        }
    }
}
