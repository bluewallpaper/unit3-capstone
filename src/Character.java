public class Character {
   
   private String name;
   private int age;
   private boolean alive;
   private double life;
   private int strength;
   private int resistence;
   private int intelligence;
   private boolean shield;
   private double shieldLife;
   
   private Utensil utensil;
   
   private static int objectCount = 0;
   
   public Character() {
      name = "Name";
      age = 0;
      alive = true;
      life = 100;
      strength = 20;
      resistence = 20;
      intelligence = 90;
      shield = false;
      shieldLife = 0;
   }
   
   public Character(String name, 
                    int age, 
                    boolean alive, 
                    double life, 
                    int strength, 
                    int resistence, 
                    int intelligence, 
                    boolean shield, 
                    double shieldLife) {

      this.name = name;
      this.age = age; 
      this.alive = alive;
      this.life = life;
      this.strength = strength;
      this.resistence = resistence;
      this.intelligence = intelligence;
      this.shield = shield;
      this.shieldLife = shieldLife;
   }
   
   // Getters
   public String getName() {
      return name;
   }
   public int getAge() { 
      return age;
   }
   public boolean getAlive() {
      return alive;
   }
   public double getLife() { 
      return life;
   }
   public int getStrength() {
      return strength;
   }
   public int getResistence() {
      return resistence;
   }
   public int getIntelligence() {
      return intelligence;
   }
   public boolean getShield() {
      return shield;
   }
   public double getShieldLife() {
      return shieldLife;
   }
   
   // Setters
   public void setName(String name) {
      this.name = name;
   }
   public void setAge(int age) {
      this.age = age;
   }
   public void setLife(double life) {
      this.life = life;
   }
   public void setStrength(int strength) {
      this.strength = strength;
   }
   public void setResistence(int resistence) {
      this.resistence = resistence;
   }
   public void setIntelligence(int intelligence) {
      this.intelligence = intelligence;
   }
   public void setShield(boolean shield) {
      this.shield = shield;
   }
   public void setShieldLife(double shieldLife) {
      this.shieldLife = shieldLife;
   }
}