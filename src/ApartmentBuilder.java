public class ApartmentBuilder {
    private int sqm = -1;
    private int rooms = -1;
    private boolean kitchen = false;
    private Address address;
    private Owner owner;

    private final AddressBuilder internalAddressBuilder = new AddressBuilder(this);
    private final OwnerBuilder internalOwnerBuilder = new OwnerBuilder(this);

    public ApartmentBuilder setSqm(int sqm) {
        if (sqm < 0) throw new IllegalArgumentException("Invalid sqm");
        this.sqm = sqm;
        return this;
    }

    public ApartmentBuilder setRooms(int rooms) {
        if (rooms < 0) throw new IllegalArgumentException("Invalid room count");
        this.rooms = rooms;
        return this;
    }

    public ApartmentBuilder setKitchen(boolean kitchen) {
        this.kitchen = kitchen;
        return this;
    }

    public AddressBuilder withAddressBuilder() {
        return internalAddressBuilder;
    }

    public OwnerBuilder withOwnerBuilder() {
        return internalOwnerBuilder;
    }

    protected void setAddress(Address address) {
        this.address = address;
    }

    protected void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Apartment build() {
        if (address == null || address.getCity().isEmpty()) {
            throw new IllegalStateException("City must be provided");
        }
        Apartment ap = new Apartment(sqm, rooms, kitchen, address, owner);
        reset();
        return ap;
    }

    private void reset() {
        sqm = -1;
        rooms = -1;
        kitchen = false;
        address = null;
        owner = null;
    }
}