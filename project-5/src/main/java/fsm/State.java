package fsm;

/** Стани скінченного автомата з діаграми: S – початковий, 1, 2, 3 – проміжні, F – кінцевий. */
public enum State {
    S("S"), ONE("1"), TWO("2"), THREE("3"), F("F");

    private final String label;

    State(String label) {
        this.label = label;
    }

    /** Підпис стану так, як у завданні ("S", "1", "2", "3", "F"). */
    @Override
    public String toString() {
        return label;
    }
}
