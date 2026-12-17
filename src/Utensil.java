public class Utensil {
   /* The item cannot be completely destroyed, 
   but it may become inactive—rendered unusable, if it sustains significant damage or is struck by a powerful spell.
   Depending on the nature of the attack, the item might require a specific type of magic to recover; 
   however, it can also recover on its own if the attack does not necessitate an external element for restoration. 
   In other words, the item possesses a self-recovery capability.
   */
   private String utensilName; // The Character gives the name
   private String utensilClass; // Book, sword, watch, knife, magic etc.
   private String utensilDescription; // What the utensil is capable of?
   
   private int strengthNecessary; // Character's strength necessary to use the utensil. Character can have the utensil
                                       // but unable to use, if the strength or other aspect isn't enough.
   private int resistenceNecessary;
   private int intelligenceNecessary;
   
   private double utensilResistence;
   private double utensilAttackPower;
   private double utensilDefensePower;
   
   public Utensil() {
      utensilName = "Utensil Name";
      utensilClass = "Utensil Class";
      utensilDescription = "Utensil Description";
      
      strengthNecessary = 20;
      resistenceNecessary = 20;
      intelligenceNecessary = 90;
      
      utensilResistence = 10;
      utensilAttackPower = 10;
      utensilDefensePower = 10;
   }
   
   public Utensil(String utensilName, 
                  String utensilClass,
                  String utensilDescription,
                  int strengthNecessary,
                  int resistenceNecessary,
                  int intelligenceNecessary,
                  double utensilResistence,
                  double utensilAttackPower,
                  double utensilDefensePower) {
   
   this.utensilName = utensilName;
   this.utensilClass = utensilClass;
   this.utensilDescription = utensilDescription;
   this.strengthNecessary = strengthNecessary;
   this.resistenceNecessary = resistenceNecessary;
   this.intelligenceNecessary = intelligenceNecessary;
   this.utensilResistence = utensilResistence;
   this.utensilAttackPower = utensilAttackPower;
   this.utensilDefensePower = utensilDefensePower;
   }
   
   //Getters
   public String getUtensilName() {
      return utensilName;
   }
   public String getUtensilClass() {
      return utensilClass;
   }
   public String getUtensilDescription() {
      return utensilDescription;
   }
   public int getStrengthNecessary() {
      return strengthNecessary;
   }
   public int getResistenceNecessary() {
      return resistenceNecessary;
   }
   public int getIntelligenceNecessary() {
      return intelligenceNecessary;
   }
   public double getUtensilResistence() {
      return utensilResistence;
   }
   public double getUtensilAttackPower() {
      return utensilAttackPower;
   }
   public double getUtensilDefensePower() {
      return utensilDefensePower;
   }
  
   //Setters 
   public void setUtensilName(String utensilName) {
      this.utensilName = utensilName;
   }
   public void setUtensilClass(String utensilClass) {
      this.utensilClass = utensilClass;
   }
   public void setUtensilDescription(String utensilDescription) {
      this.utensilDescription = utensilDescription;
   }
   public void setStrengthNecessary(int strengthNecessary) {
      this.strengthNecessary = strengthNecessary;
   }
   public void setResistenceNecessary(int resistenceNecessary) {
      this.resistenceNecessary = resistenceNecessary;
   }
   public void setIntelligenceNecessary(int intelligenceNecessary) {
      this.intelligenceNecessary = intelligenceNecessary;
   }
   public void setUtensilResistence(double utensilResistence) {
      this.utensilResistence = utensilResistence;
   }
   public void setUtensilAttackPower(double utensilAttackPower) {
      this.utensilAttackPower = utensilAttackPower;
   }
   public void setUtensilDefensePower(double utensilDefensePower) {
      this.utensilDefensePower = utensilDefensePower;
   }
}