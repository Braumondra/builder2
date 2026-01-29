public class AddressBuilder {
    private String city = "";
    private String area = "";
    private String street = "";
    private int houseNumber = 0;

    private final ApartmentBuilder parent;

    public AddressBuilder(ApartmentBuilder parent) {
        this.parent = parent;
    }

    public AddressBuilder setCity(String city) {
        this.city = city;
        return this;
    }

    public AddressBuilder setArea(String area) {
        this.area = area;
        return this;
    }

    public AddressBuilder setStreet(String street) {
        this.street = street;
        return this;
    }

    public AddressBuilder setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
        return this;
    }

    public ApartmentBuilder end() {
        parent.setAddress(new Address(city, area, street, houseNumber));
        return parent;
    }
}