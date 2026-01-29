//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Aparment aparment =new ApaermentBuilder().setSqm(100).setRooms(10).setArea("Karel").setCity("Praha").setKitchen(true).build();
    Aparment aparment1=new ApaermentBuilder().setSqm(20).setRooms(1).setArea("Kar3el").setCity("Praha2050").setKitchen(false).build();
        aparment.Display();
        aparment1.Display();

    Aparment aparment2 =new ApaermentBuilder().studioInPrague().build();
    aparment2.Display();
    }
}