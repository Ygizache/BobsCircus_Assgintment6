public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
	//setSize()
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
	//getLength()
    public double getLength() {
        return length;
    }

    @Override
	//getWidth()
    public double getWidth() {
        return width;
    }

    @Override
	//setColor()
    public void setColor(String color) {
        this.color = color;
    }

    @Override
	//getColor()
    public String getColor() {
        return color;
    }

    @Override
	//setBuildingType()
    public void setBuildingType(String buildingType) {
        this.buildingType = buildingType;
    }


    @Override
	//getBuildingType()
    public String getBuildingType() {
        return buildingType;
    }


    @Override
	//displayBuildingDetails()
    public void displayBuildingDetails() {
        System.out.println("Building Details:");
        System.out.println("Type: " + buildingType);
        System.out.println("Color: " + color);
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
    }


    @Override
	//toString()
    public String toString() {
        return "Building Type: " + buildingType +
               "\nColor: " + color +
               "\nLength: " + length +
               "\nWidth: " + width;
    }

}
