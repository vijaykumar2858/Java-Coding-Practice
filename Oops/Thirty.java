// 30. Write a Java program to create a class called "GymMembership" with attributes for member name, membership type, and duration. Create a subclass "PremiumMembership" that adds attributes for personal trainer availability and spa access. Implement methods to calculate membership fees and check for special offers based on membership type.

class GymMembership {
       private String memberName;
       private String memberShipType;
       private int duration;

       public GymMembership(String memberName, String memberShipType, int duration) {
              this.memberName = memberName;
              this.memberShipType = memberShipType;
              this.duration = duration;
       }

       public String getMemberShipType() {
              return memberShipType;
       }

       public void displayDetails() {
              System.out.println("Member name: " + memberName);
              System.out.println("MemberShip type: " + memberShipType);
              System.out.println("Duration time: " + duration + " months");
       }

       public void calculatefees(String memberShipType) {
              if (memberShipType.equals("Basic")) {
                     System.out.println("Feature: Only access to all gym machinces & equipments.");
                     System.out.println("Fees: 1000$");
              }
              if (memberShipType.equals("Pro")) {
                     System.out.println("Feature: Access to gym machinces, equipments & spa.");
                     System.out.println("Fees: 1500$");
              }
              if (memberShipType.equals("Advanced")) {
                     System.out.println("Feature: Access to gym machinces, equipments, spa with personal trainer.");
                     System.out.println("Fees: 2000$");
              }
       }

       public void checkOffers(String memberShipType) {
              if (memberShipType.equals("Basic")) {
                     System.out.println("Offers: No discount.");
              }
              if (memberShipType.equals("Pro")) {
                     System.out.println("Offers: 5% off for 3 months.");
              }
              if (memberShipType.equals("Advanced")) {
                     System.out.println("Offers: 10% discount for 5 months.");
              }
       }

}

class PremiumMembership extends GymMembership {
       private String personalTrainer;
       private String spaAccess;

       public PremiumMembership(String memberName, String memberShipType, int duration, String personalTrainer,
                     String spaAccess) {
              super(memberName, memberShipType, duration);
              this.personalTrainer = personalTrainer;
              this.spaAccess = spaAccess;
       }

       public void displayDetails() {
              super.displayDetails();
              System.out.println("Personal Trainer available: " + personalTrainer);
              System.out.println("Spa access : " + spaAccess);
       }
}

public class Thirty {
       public static void main(String[] args) {
              PremiumMembership pMembership1 = new PremiumMembership("Vijay", "Basic", 1, "No",
                            "No");
              pMembership1.displayDetails();
              System.out.println();
              System.out.println("Feature, Fees and Offers in: " + pMembership1.getMemberShipType());
              pMembership1.calculatefees(pMembership1.getMemberShipType());
              pMembership1.checkOffers(pMembership1.getMemberShipType());
              System.out.println();

              PremiumMembership pMembership2 = new PremiumMembership("Prince", "Pro", 3, "No", "yes");
              pMembership2.displayDetails();
              System.out.println();
              System.out.println("Feature, Fees and Offers in: " + pMembership2.getMemberShipType());
              pMembership2.calculatefees(pMembership2.getMemberShipType());
              pMembership2.checkOffers(pMembership2.getMemberShipType());
              System.out.println();

              PremiumMembership pMembership3 = new PremiumMembership("Sonu", "Advanced", 5, "Yes", "Yes");
              pMembership3.displayDetails();
              System.out.println();
              System.out.println("Feature, Fees and Offers in: " + pMembership3.getMemberShipType());
              pMembership3.calculatefees(pMembership3.getMemberShipType());
              pMembership3.checkOffers(pMembership3.getMemberShipType());
              System.out.println();
       }
}
