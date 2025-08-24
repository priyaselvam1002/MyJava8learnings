package anonymonusInnerClass;
 //Functional interface
public interface IanonymousInterface {
 public abstract void weekends();
 public static void schooltiming() {
	 System.out.println("from 9:30 to 4:00 pm");
 }
 default void lunch() {
	 System.out.println("from 12:30 to 1:30 pm");
 }
}
