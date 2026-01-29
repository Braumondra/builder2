import java.util.Objects;


public class ApaermentBuilder {
    int sqm;
    int rooms;
    String city;
    String area;
    boolean kitchen;


    public ApaermentBuilder setSqm(int a){
        if (a<0){
            this.sqm=a;
            return this;
        }
            this.sqm=a;
            return this;
    }
    public ApaermentBuilder setRooms(int a){
        if (a<0){
            this.rooms=0;
            return  this;
        }
            this.rooms=a;
            return this;
    }
    public ApaermentBuilder setCity(String a){
        this.city=a;
        return this;
    }
    public ApaermentBuilder setArea(String a){
        this.area=a;
        return this;
    }
    public ApaermentBuilder setKitchen(boolean a){
        this.kitchen=a;
        return this;
    }

    public Aparment build(){
        if (this.city==null || this.city.isEmpty()){
            throw new IllegalArgumentException("Invalid City");
        }
        return new Aparment(this.sqm,this.rooms,this.city,this.area,this.kitchen);
    }
    public ApaermentBuilder studioInPrague(){
        return new ApaermentBuilder().setRooms(1).setCity("Praha").setKitchen(true).setArea("Praha69").setSqm(1);
    }
}
