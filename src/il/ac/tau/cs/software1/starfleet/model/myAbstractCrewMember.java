package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {

private final String name ;
private final int age;
private final int yearsInService;

protected myAbstractCrewMember(int age, int yearsInService, String name) {
    this.age = age;
    this.yearsInService = yearsInService;
    this.name = name;   
}
@Override
public String getName() {
    return name;
}
@Override  

public int getAge() {
    return age;
}
@Override
public int getYearsInService() {
    return yearsInService;
}
@Override
public boolean equals(Object obj){
    if (!(obj instanceof CrewMember)){
        return false;
    }
    CrewMember other = (CrewMember) obj;
    return this.name.equals(other.getName());
}
@Override
public int hashCode(){
    return name.hashCode();
}
}