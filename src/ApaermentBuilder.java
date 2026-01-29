public class ApaermentBuilder {

    private int sqm;
    private int rooms;
    private boolean kitchen;
    private Addresa address;
    private Owner owner;

    // základní settery
    public ApaermentBuilder setSqm(int sqm) {
        if (sqm < 0) {
            throw new IllegalArgumentException("Sqm cannot be negative");
        }
        this.sqm = sqm;
        return this;
    }

    public ApaermentBuilder setRooms(int rooms) {
        if (rooms < 0) {
            throw new IllegalArgumentException("Rooms cannot be negative");
        }
        this.rooms = rooms;
        return this;
    }

    public ApaermentBuilder setKitchen(boolean kitchen) {
        this.kitchen = kitchen;
        return this;
    }

    // ===== VNOŘENÝ ADDRESS BUILDER =====
    public AddressBuilder withAddressBuilder() {
        return new AddressBuilder(this);
    }

    public class AddressBuilder {
        private String city;
        private String area;
        private String street;
        private int houseNumber;

        private final ApaermentBuilder parent;

        private AddressBuilder(ApaermentBuilder parent) {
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

        public ApaermentBuilder end() {
            parent.address = new Addresa(city, street, houseNumber, area);
            return parent;
        }
    }

    // ===== VNOŘENÝ OWNER BUILDER =====
    public OwnerBuilder withOwnerBuilder() {
        return new OwnerBuilder(this);
    }

    public class OwnerBuilder {
        private String name;
        private String email;
        private String phone;

        private final ApaermentBuilder parent;

        private OwnerBuilder(ApaermentBuilder parent) {
            this.parent = parent;
        }

        public OwnerBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public OwnerBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public OwnerBuilder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public ApaermentBuilder end() {
            parent.owner = new Owner(name, email, phone);
            return parent;
        }
    }

    // ===== BUILD =====
    public Aparment build() {
        if (address == null || address.getCity() == null || address.getCity().isEmpty()) {
            throw new IllegalStateException("City must be set");
        }

        Aparment apartment = new Aparment(sqm, rooms, kitchen, address, owner);
        reset();
        return apartment;
    }

    private void reset() {
        sqm = 0;
        rooms = 0;
        kitchen = false;
        address = null;
        owner = null;
    }
}
