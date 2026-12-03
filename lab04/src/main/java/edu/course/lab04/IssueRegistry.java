package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Реестр задач на основе композиции с {@link HashMap}. */
public final class IssueRegistry {
    private final Map<IssueId, ProjectTask> tasks = new HashMap<>();

    /**
     * Добавляет задачу или заменяет существующую с равным ключом.
     *
     * @return прежнее значение либо Optional.empty(), если ключа не было
     */
    public Optional<ProjectTask> put(IssueId id, ProjectTask task) {
        if (id == null || task == null) {
            throw new NullPointerException("id and task must not be null");
        }
        return Optional.ofNullable(tasks.put(id, task));
    }

    public Optional<ProjectTask> get(IssueId id) {
        return Optional.ofNullable(tasks.get(id));
    }

    /** @return удалённое значение либо Optional.empty(), если ключа не было */
    public Optional<ProjectTask> remove(IssueId id) {
        return Optional.ofNullable(tasks.remove(id));
    }

    public boolean containsKey(IssueId id) {
        return tasks.containsKey(id);
    }

    public int size() {
        return tasks.size();
    }
}
