//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApartmentBuilder builder = new ApartmentBuilder();


        Apartment ap1 = builder
                .setSqm(80)
                .setRooms(3)
                .setKitchen(true)
                .withAddressBuilder()
                .setCity("Brno")
                .setArea("Královo Pole")
                .setStreet("Vodova")
                .setHouseNumber(12)
                .end()
                .withOwnerBuilder()
                .setName("Jan Novak")
                .setEmail("jan.novak@example.com")
                .setPhone("+420123456789")
                .end()
                .build();

        ap1.display();
      /*  Aparment aparment1=new ApaermentBuilder().setSqm(20).setRooms(1).setArea("Kar3el").setCity("Praha2050").setKitchen(false).build();
        aparment.Display();
        aparment1.Display();

    Aparment aparment2 =new ApaermentBuilder().studioInPrague().build();
    aparment2.Display();*/
    }
}