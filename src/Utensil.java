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
   
   private int strengthNecessaryToUse; // Character's strength necessary to use the utensil. Character can have the utensil
                                       // but unable to use, if the strength or other aspect isn't enough.
   private int resistenceNecessaryToUse;
   private int intelligenceNecessaryToUse;
   
   private double utensilResistence;
   private double utensilAttackPower;
   private double utensilDefensePower;
   
   public Utensil() {
      utensilName = "Utensil Name";
      utensilClass = "Utensil Class";
      utensilDescription = "Utensil Description";
      
      strengthNecessaryToUse = 20;
      resistenceNecessaryToUse = 20;
      intelligenceNecessaryToUse = 90;
      
      utensilResistence = 10;
      utensilAttackPower = 10;
      utensilDefensePower = 10
   }
   
   public Utesnil(String utensilName, 
                  String utensilClass,
                  String utensilDescription,
                  int strengthNecessaryToUse,
                  int resistenceNecessaryToUse,
                  int intelligenceNecessaryToUse,
                  double utensilResistence,
                  double utensilAttackPower,
                  double utensilDefensePower) {
   
   this.utensilName = utensilName;
   this.utensilClass = utensilclass;
   this.utensilDescription = utensilDescription;
   this.strengthNecessaryToUse = strengthNecessaryToUse;
   this.resistenceNecessaryToUse = resistenceNecessaryToUse;
   this.intelligenceNecessaryToUse = intelligenceNecessaryToUse;
   this.utensilResistence = utensilResistence;
   this.utensilAttackPower = utensilAttackPower;
   this.utensilDefensePower = utensilDefensePower;
   }
}