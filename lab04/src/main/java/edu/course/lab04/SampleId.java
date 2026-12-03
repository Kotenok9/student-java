package edu.course.lab04;

/** Неизменяемый идентификатор наблюдения внутри набора данных. */
public final class SampleId {
    private final String datasetName;
    private final int observationNumber;

    public SampleId(String datasetName, int observationNumber) {
        if (datasetName == null || datasetName.isBlank()) {
            throw new IllegalArgumentException("datasetName must not be blank");
        }
        if (observationNumber < 0) {
            throw new IllegalArgumentException("observationNumber must not be negative");
        }
        this.datasetName = datasetName;
        this.observationNumber = observationNumber;
    }

    public String getDatasetName() { return datasetName; }
    public int getObservationNumber() { return observationNumber; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SampleId id)) return false;
        return observationNumber == id.observationNumber
                && datasetName.equals(id.datasetName);
    }

    @Override
    public int hashCode() {
        // Намеренно допускаем коллизии: HashMap различает ключи через equals.
        return Integer.hashCode(observationNumber);
    }
}