class Property {
    private String address;
    private double price;
    private double area;

    public Property() {
    }

    public Property(String address, double price, double area) {
        this.address = address;
        this.price = price;
        this.area = area;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void displayPropertyInfo() {
        System.out.println("Address: " + address);
        System.out.println("Price: " + price);
        System.out.println("Area: " + area + " sq ft");
    }
}

class ResidentialProperty extends Property {
    private int number_of_bedrooms;
    private double garden_size;

    public ResidentialProperty() {
    }

    public ResidentialProperty(int number_of_bedrooms, double garden_size) {
        this.number_of_bedrooms = number_of_bedrooms;
        this.garden_size = garden_size;
    }

    public ResidentialProperty(String address, double price, double area, int number_of_bedrooms, double garden_size) {
        super(address, price, area);
        this.number_of_bedrooms = number_of_bedrooms;
        this.garden_size = garden_size;
    }

    public int getNumber_of_bedrooms() {
        return number_of_bedrooms;
    }

    public void setNumber_of_bedrooms(int number_of_bedrooms) {
        this.number_of_bedrooms = number_of_bedrooms;
    }

    public double getGarden_size() {
        return garden_size;
    }

    public void setGarden_size(double garden_size) {
        this.garden_size = garden_size;
    }

    @Override
    public void displayPropertyInfo() {
        super.displayPropertyInfo();
        System.out.println("Number of Bedrooms: " + number_of_bedrooms);
        System.out.println("Garden Size: " + garden_size + " sq ft");
    }
}

class CommercialProperty extends Property {
    private double office_space;
    private Boolean has_parking;

    public CommercialProperty() {
    }

    public CommercialProperty(double office_space, Boolean has_parking) {
        this.office_space = office_space;
        this.has_parking = has_parking;
    }

    public CommercialProperty(String address, double price, double area, double office_space, Boolean has_parking) {
        super(address, price, area);
        this.office_space = office_space;
        this.has_parking = has_parking;
    }

    public double getOffice_space() {
        return office_space;
    }

    public void setOffice_space(double office_space) {
        this.office_space = office_space;
    }

    public Boolean getHas_parking() {
        return has_parking;
    }

    public void setHas_parking(Boolean has_parking) {
        this.has_parking = has_parking;
    }

    @Override
    public void displayPropertyInfo() {
        super.displayPropertyInfo();
        System.out.println("Office Space: " + office_space + " sq ft");
        System.out.println("Has Parking: " + has_parking);
    }
}

public class RealEstateTest {
    public static void main(String[] args) {
        ResidentialProperty res = new ResidentialProperty("12 Green Valley", 8500000, 2400, 3, 450);
        CommercialProperty com = new CommercialProperty("Plot 44, HITEC City", 25000000, 6000, 4800, true);

        res.displayPropertyInfo();
        System.out.println();
        com.displayPropertyInfo();
    }
}