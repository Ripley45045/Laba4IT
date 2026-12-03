package edu.course.lab04;

import java.util.Objects;

/**
 * Неизменяемый ключ задачи: код проекта + номер.
 *
 * Значимые поля (и для equals, и для hashCode): projectCode и number.
 */
public final class IssueId {
    private final String projectCode;
    private final int number;

    public IssueId(String projectCode, int number) {
        Objects.requireNonNull(projectCode, "projectCode");
        if (projectCode.isBlank()) {
            throw new IllegalArgumentException("projectCode must not be blank");
        }
        if (number <= 0) {
            throw new IllegalArgumentException("number must be positive: " + number);
        }
        this.projectCode = projectCode;
        this.number = number;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        IssueId other = (IssueId) o;
        return number == other.number && projectCode.equals(other.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }

    @Override
    public String toString() {
        return projectCode + "-" + number;
    }
}
