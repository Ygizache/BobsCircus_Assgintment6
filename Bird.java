import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
    	System.out.println(name + " is flying.");
    }
    @Override
	//makeSound()
	public void makeSound() {
    	System.out.println(name + " is chirping.");
    }
    @Override
    //getName()
    public String getName() {
    	return name;
    }
    @Override
    //getAge()
	public int getAge() {
    	return age;
    }
    @Override
	//equals()
     public boolean equals(Object obj) {
		// Check for reference equality
    	if (this == obj) return true;
		// Check for null or different class
    	if (obj == null || getClass() != obj.getClass()) return false;
	// Compare fields for logical equality
    	Bird other = (Bird) obj;
    	return age == other.age &&
    			Objects.equals(name, other.name)&&
    			Objects.equals(species, other.species)&&
    			Objects.equals(color, other.color);
    }
    @Override
	//toString()   
  public String toString() {
    	return "Brid [Name: " + name +
    			", Age: " + age +
    			", Species: " + species +
    			", Color: " + color + "]";
    }
}

