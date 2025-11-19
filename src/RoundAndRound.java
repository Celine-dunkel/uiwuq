public class RoundAndRound {
	
	//rounds the results to 3 decimal places 
	public static double roundTo3DezimalPlaces( double value) {
		final double SCALE = 1000.0;
		return(double) Math.round (value * SCALE) / SCALE;
	}
		
    public static void main(String[] args) {
        Circle circle1 = new Circle ();
        circle1.radius = 5.1;
        // calculate the remaining attributes for circle1 here
		circle1.diameter = 2* circle1.radius;
		circle1.circumference= Math.PI * circle1.diameter;
		circle1.area =  Math.PI * Math.pow (circle1.radius, 2 );

        Circle circle2 = new Circle ();
        circle2.radius = 17.5;
        // calculate the remaining attributes for circle2 here
		circle2.diameter = 2* circle2.radius;
		circle2.circumference=  Math.PI *  circle2.diameter;
		circle2.area = Math.PI * Math.pow (circle2.radius, 2 );
        System.out.println ("circle1.radius = " + circle1.radius);
        
        // add more output-commands here
		System.out.println("circle1.diameter = " + roundTo3DezimalPlaces (circle1.diameter));
		System.out.println("circle1.circumference = " + roundTo3DezimalPlaces (circle1.circumference));
		System.out.println("circle1.area = " + roundTo3DezimalPlaces (circle1.area));
		System.out.println("circle2.radius = " + roundTo3DezimalPlaces (circle2.radius));
		System.out.println("circle2.circumference = " + roundTo3DezimalPlaces (circle2.circumference));
		System.out.println("circle2.area = " + roundTo3DezimalPlaces (circle2.area));
		
				Cone cone1 = new Cone();
		cone1.base = circle1.area;
		cone1.height = 10.3;
		cone1.volume = (1.0/3.0 ) * Math.PI* circle1.radius;
		cone1.surfaceArea = cone1.base * (circle1.radius * Math.PI * cone1.height);
		
		Cone cone2 = new Cone ();
		cone2.base = circle2.area;
		cone2.height = 10.3;
		cone2.volume = (1/3) * Math.PI* circle2.radius;
		cone2.surfaceArea = cone2.base * (circle2.radius * Math.PI * cone2.height);
		
		System.out.println ("cone1.base = " + roundTo3DezimalPlaces (cone1.base) ) ;
		System.out.println ("cone1.height = " + roundTo3DezimalPlaces (cone1.height) );
		System.out.println ("cone1.volume = " + roundTo3DezimalPlaces(cone1.volume) );
		System.out.println ("cone1.surfaceArea = " + roundTo3DezimalPlaces (cone1.surfaceArea ) );
		System.out.println ("cone2.base = " + roundTo3DezimalPlaces(cone2.base) );
		System.out.println ("cone2.height = " + roundTo3DezimalPlaces(cone2.height) );
		System.out.println ("cone2.volume = " + roundTo3DezimalPlaces(cone2.volume) );
		System.out.println ("cone2.surfaceArea = " + roundTo3DezimalPlaces(cone2.surfaceArea) );
    }
	
	
}

    

