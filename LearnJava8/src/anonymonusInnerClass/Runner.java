package anonymonusInnerClass;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// using Concrete class
		/*RulesforSchool  privateschools =new RulesforSchool()
        		{
        	
        		
        	public void weekendleave() {
        		System.out.println("Sunaday only leave");
        	}
        	
        		};
        		privateschools.schoolTiming();
        		privateschools.LunchTiming();
        		privateschools.weekendleave();*/
		
        //using Abstract class
		/*abstract_AnonymonusInnerClass abstractclass= new abstract_AnonymonusInnerClass() {

			@Override
			public void weekendleave() {
				// TODO Auto-generated method stub
				System.out.println("Sunday oly school leave");
				
			}
			
		};
		abstractclass.schoolTiming();
		abstractclass.LunchTiming();
		abstractclass.weekendleave();
		*/
		// using Interface class
		IanonymousInterface  ia=new IanonymousInterface () {
			public void weekends() {
				System.out.println("Sunday only leave");
			}
		};
		ia.weekends();
		ia.lunch();
	}
	}