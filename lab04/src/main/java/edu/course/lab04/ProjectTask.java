package edu.course.lab04;

import java.util.Objects;

/** Минимальная неизменяемая модель задачи — значение для {@link IssueRegistry}. */
public final class ProjectTask {
    private final String title;
    private final int estimatedHours;

    public ProjectTask(String title, int estimatedHours) {
        this.title = Objects.requireNonNull(title, "title");
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("estimatedHours must be positive: " + estimatedHours);
        }
        this.estimatedHours = estimatedHours;
    }

    public String getTitle() {
        return title;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ProjectTask other = (ProjectTask) o;
        return estimatedHours == other.estimatedHours && title.equals(other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, estimatedHours);
    }

    @Override
    public String toString() {
        return "ProjectTask{title='" + title + "', estimatedHours=" + estimatedHours + "}";
    }
}
