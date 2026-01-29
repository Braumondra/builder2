public class OwnerBuilder {
    private String name = "";
    private String email = "";
    private String phone = "";

    private final ApartmentBuilder parent;

    public OwnerBuilder(ApartmentBuilder parent) {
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

    public ApartmentBuilder end() {
        parent.setOwner(new Owner(name, email, phone));
        return parent;
    }
}