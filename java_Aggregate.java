package StudyOpedia;

public class java_Aggregate {
private String state;
private String country;
java_Aggregate(String state, String country){
	this.state=state;
	this.country=country;
}
String getstate() {
	return state;
}
String getcountry() {
	return country;
}
}
class emp{
	private String name;
	private java_Aggregate x;
	emp(String name, java_Aggregate x){
		this.name=name;
		this.x=x;
	}
	java_Aggregate getaddr() {
		return x;
	}
	String getname() {
		return name;
	}
}
class main {
	public static void main(String [] args) {
		java_Aggregate ob1 =new java_Aggregate("tokyo","Japan");
		emp ob2= new emp("Sriv",ob1);
		System.out.print(ob2.getname()+" "+ "is living in "+ ob2.getaddr().getstate()+"in "+ob2.getaddr().getcountry());
	}
}