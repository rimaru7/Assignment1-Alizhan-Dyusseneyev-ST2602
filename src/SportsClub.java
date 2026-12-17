import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SportsClub {
    private String clubName;
    private String city;
    private int maxCapacity;
    private List<Athlete> members;

    public SportsClub() {
        this.clubName = "Default Sports Club";
        this.city = "Astana";
        this.maxCapacity = 50;
        this.members = new ArrayList<>();
    }

    public SportsClub(String clubName, String city, int maxCapacity) {
        this.clubName = clubName;
        this.city = city;
        this.maxCapacity = maxCapacity;
        this.members = new ArrayList<>();
    }

    public String getClubName() {
        return clubName;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        if (maxCapacity >= members.size()) {
            this.maxCapacity = maxCapacity;
        }
    }

    public List<Athlete> getMembers() {
        return members;
    }

    public void setMembers(List<Athlete> members) {
        this.members = members != null ? members : new ArrayList<>();
    }

    public boolean addAthlete(Athlete athlete) {
        if (athlete == null || members.size() >= maxCapacity) {
            return false;
        }
        return members.add(athlete);
    }

    public int getMemberCount() {
        return members.size();
    }

    @Override
    public String toString() {
        return "SportsClub{" +
                "clubName='" + clubName + '\'' +
                ", city='" + city + '\'' +
                ", maxCapacity=" + maxCapacity +
                ", membersCount=" + members.size() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SportsClub that)) return false;
        return maxCapacity == that.maxCapacity &&
                Objects.equals(clubName, that.clubName) &&
                Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clubName, city, maxCapacity);
    }
}