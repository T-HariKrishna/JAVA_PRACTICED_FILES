
class Parent {
	String color = "PWhite";
	String eyeColor = "PBlue";
	String hairColor = "PBlack";
	{
		System.out.println("Parent Instance block");
	}
	static {
		System.out.println("Parent Static block");
	}

	public Parent() {
		System.out.println("Parent Constructor");
	}

	void work() {
		System.out.println("Software");
	}

	void studies() {
		System.out.println("B.Tech");
	}
}

class Child extends Parent {
	String hairColor = "ChildBlack";
	String color = "CWhite";
	String eyeColor = "CBlue";
	static {
		System.out.println("Child Static block");
	}
	
	public Child() {
		System.out.println("Child Constructor");
	}

	{
		System.out.println("Child Instance block");
	}
}

public class InheritancePrac {
	public static void main(String[] args) {
		Child child = new Child();

		System.out.println(child.color);
		System.out.println(child.eyeColor);
		System.out.println(child.hairColor);
		child.work();
	}
}
