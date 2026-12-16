public class Character {
   private String name;
   private int age;
   private boolean alive;
   private double life;
   private int strength;
   private int resistence;
   private int intelligence;
   private boolean shield;
   private int shieldAmmount;
   
   public Character() {
      name = "Name";
      age = 0;
      alive = true;
      life = 100;
      strength = 20;
      resistence = 20;
      intelligence = 90;
      shield = false;
      shieldAmmount = 0;
   }
   public Character(String name, 
                    int age, 
                    boolean alive, 
                    double life, 
                    int strength, 
                    int resistence, 
                    int intelligence, 
                    boolean shield, 
                    int shieldAmmount) {

      this.name = name;
      this.age = age; 
      this.alive = alive;
      this.life = life;
      this.strength = strength;
      this.resistence = resistence;
      this.intelligence = intelligence;
      this.shield = shield;
      this.shieldAmmount = shieldAmmount;
   }
}