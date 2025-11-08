package academy.solvers.interfaces;

public interface ControllerToSolve {
    default boolean execute() {
        if (!validate()) return false;
        solve();
        presentation();

        return true;
    }

    boolean validate();

    void presentation();

    void solve();
}
