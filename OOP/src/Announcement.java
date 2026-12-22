import java.util.ArrayList;

public class Announcement {
    public String coverImage;
    //public int [] images;
    public Double price;
    public String phoneNumber;
    public String description;
    public String fullname;
    public String date;
    public String city;
    public Boolean isUp;
    public Boolean isVip;
    public Boolean isPremium;
    public String brand;
    public String model;
    public String engine;
    public String engineType;
    public Integer year;
    public String color;
    public Integer km;
    public String propellant;
    public Boolean isNew;
    public Integer seatCount;
    public String status;
    public String region;
    public Boolean isActive;

    public Announcement(String coverImage, Double price, String phoneNumber, String description, String fullname, String date, String city, Boolean isUp, Boolean isVip, Boolean isPremium, String brand, String model, String engine, String engineType, Integer year, String color, Integer km, String propellant, Boolean isNew, Integer seatCount, String status, String region, Boolean isActive) {
        this.coverImage = coverImage;
        this.price = price;
        this.phoneNumber = phoneNumber;
        this.description = description;
        this.fullname = fullname;
        this.date = date;
        this.city = city;
        this.isUp = isUp;
        this.isVip = isVip;
        this.isPremium = isPremium;
        this.brand = brand;
        this.model = model;
        this.engine = engine;
        this.engineType = engineType;
        this.year = year;
        this.color = color;
        this.km = km;
        this.propellant = propellant;
        this.isNew = isNew;
        this.seatCount = seatCount;
        this.status = status;
        this.region = region;
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return "Announcement{" +
                "coverImage='" + coverImage + '\'' +
                ", price=" + price +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", description='" + description + '\'' +
                ", fullname='" + fullname + '\'' +
                ", date='" + date + '\'' +
                ", city='" + city + '\'' +
                ", isUp=" + isUp +
                ", isVip=" + isVip +
                ", isPremium=" + isPremium +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", engine='" + engine + '\'' +
                ", engineType='" + engineType + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", km=" + km +
                ", propellant='" + propellant + '\'' +
                ", isNew=" + isNew +
                ", seatCount=" + seatCount +
                ", status='" + status + '\'' +
                ", region='" + region + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
