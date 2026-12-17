import java.util.Objects;

public class Athlete {
    private String fullName;
    private int age;
    private Sport primarySport;
    private double rating;

    public Athlete() {
        this.fullName = "Unnamed Athlete";
        this.age = 18;
        this.primarySport = new Sport();
        this.rating = 0.0;
    }

    public Athlete(String fullName, int age, Sport primarySport, double rating) {
        this.fullName = fullName;
        this.age = age;
        this.primarySport = primarySport;
        this.rating = rating;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public Sport getPrimarySport() {
        return primarySport;
    }

    public void setPrimarySport(Sport primarySport) {
        this.primarySport = primarySport;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating >= 0) {
            this.rating = rating;
        }
    }

    public void train(double ratingGain) {
        if (ratingGain > 0) {
            this.rating += ratingGain;
        }
    }

    public boolean isAdult() {
        return age >= 18;
    }

    @Override
    public String toString() {
        return "Athlete{" +
                "fullName='" + fullName + '\'' +
                ", age=" + age +
                ", primarySport=" + (primarySport != null ? primarySport.getName() : "None") +
                ", rating=" + rating +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Athlete athlete)) return false;
        return age == athlete.age &&
                Double.compare(athlete.rating, rating) == 0 &&
                Objects.equals(fullName, athlete.fullName) &&
                Objects.equals(primarySport, athlete.primarySport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, age, primarySport, rating);
    }
}