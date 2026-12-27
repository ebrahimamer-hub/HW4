package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {
	private static final int COST_PER_DEVICE = 50;
	private static final int LASER_POWER = 10;
	private static final int LASER_COST = 100;
	private static  int deviceCount = 0;
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	deviceCount++;
	}

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
   this(name, commissionYear, maximalSpeed, crewMembers, List.of(new Weapon("Laser Cannons", LASER_POWER, LASER_COST)));

	}
	@Override
	public int getAnnualMaintenanceCost() {
		return super.getAnnualMaintenanceCost() + COST_PER_DEVICE * deviceCount;
	}

}
