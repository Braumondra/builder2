public class OwnerBuilder2 {
     String name;
     String email;
     String phone;

     public OwnerBuilder2 setName(String name){
         this.name = name;
         return this;
     }
     public OwnerBuilder2 setEmail(String email){
         this.email = email;
         return this;
     }
     public OwnerBuilder2 setPhone(String phone){
         this.phone = phone;
         return this;
     }

     public Owner build(){
         return new Owner(this.name, this.email, this.phone);
     }

}
