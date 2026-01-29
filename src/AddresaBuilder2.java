public class AddresaBuilder2 {
     String city;
     String street;
     int houseNumber;
     String area;

    public AddresaBuilder2 setCity(String city){
         this.city = city;
         return this;
     }
     public AddresaBuilder2 setStreet(String street){
         this.street = street;
         return this;
     }
     public AddresaBuilder2 setHouseNumber(int houseNumber){
         this.houseNumber = houseNumber;
         return this;
     }
     public AddresaBuilder2 setArea(String area){
         this.area = area;
         return this;
     }

     public Addresa build(){
         return new Addresa(this.city, this.street, this.houseNumber,this.area);
     }
}
