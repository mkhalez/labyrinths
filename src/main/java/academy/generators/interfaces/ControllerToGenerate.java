package academy.generators.interfaces;

public interface ControllerToGenerate {
    default boolean execute() {
        if (!validate()) return false;
        generate();
        presentation();
        return true;
    }
    ;

    boolean validate();

    void generate();

    void presentation();
}
