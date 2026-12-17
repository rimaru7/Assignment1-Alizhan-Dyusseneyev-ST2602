import java.util.Objects;

public class Sport {
    private String name;
    private String category; // например: Team, Individual, Combat
    private boolean olympic;

    public Sport() {
        this.name = "Unknown";
        this.category = "General";
        this.olympic = false;
    }

    public Sport(String name, String category, boolean olympic) {
        this.name = name;
        this.category = category;
        this.olympic = olympic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isOlympic() {
        return olympic;
    }

    public void setOlympic(boolean olympic) {
        this.olympic = olympic;
    }

    public String getInfo() {
        return name + " (" + category + ", Olympic: " + (olympic ? "Yes" : "No") + ")";
    }

    @Override
    public String toString() {
        return "Sport{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", olympic=" + olympic +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sport sport)) return false;
        return olympic == sport.olympic &&
                Objects.equals(name, sport.name) &&
                Objects.equals(category, sport.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, category, olympic);
    }
}