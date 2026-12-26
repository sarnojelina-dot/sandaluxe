package sandaluxe;

import java.awt.Component;
import java.awt.Container;
import java.util.function.Supplier;

/**
 * Links business logic to the component's Properties > name rather than its
 * GUI Builder Java variable. Deleting a component no longer leaves a missing
 * generated field in the business logic. A deleted control is nonfunctional;
 * add another component of the same type and name to reconnect the action.
 */
final class Bindings {
    private Bindings() {}

    static <T extends Component> T find(Component root, String name, Class<T> type) {
        if (root == null) return null;
        if (name.equals(root.getName()) && type.isInstance(root)) return type.cast(root);
        if (root instanceof Container) {
            for (Component child : ((Container) root).getComponents()) {
                T match = find(child, name, type);
                if (match != null) return match;
            }
        }
        return null;
    }

    static <T extends Component> T get(Component root, String name, Class<T> type, Supplier<? extends T> fallback) {
        T component = find(root, name, type);
        if (component != null) return component;
        // An off-screen placeholder keeps optional design removals from crashing startup.
        T detached = fallback.get();
        detached.setName(name);
        return detached;
    }
}
