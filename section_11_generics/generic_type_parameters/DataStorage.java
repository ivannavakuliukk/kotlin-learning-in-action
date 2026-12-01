package kotlin_in_action.section_11_generics.generic_type_parameters;

import org.jetbrains.annotations.NotNull;

public interface DataStorage<T> {
    void save(T value);

    void saveNonNull(@NotNull T value);
}