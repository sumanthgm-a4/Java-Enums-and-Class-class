public enum SampleEnum {

    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday");

    private final String description;

    SampleEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}

