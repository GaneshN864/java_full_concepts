package trainee.day5.task;

import java.util.*;

public class Payroll {
	
	private List<Employee> pay;
	public Payroll() {}
	
	public Payroll(Department dept,int bonus,int days) {
		pay=dept.getL();
		for(Employee emp:pay) {
			if(emp instanceof PermanentEmployee) {
				PermanentEmployee p=(PermanentEmployee)emp;
				setBonus(p,bonus);
			}
			else if(emp instanceof ContractEmployee) {
				ContractEmployee c=(ContractEmployee)emp;
				setDays(c,days);
			}
		}
	}
	public void setDays(ContractEmployee c,int days) {
		c.setContractDuration((days+c.getContractDuration()));
		c.displayDetails(c);
	}
	public void setBonus(PermanentEmployee p,int bonus) {
		p.setBonus(bonus);
		p.displayDetails(p);
		
	}
}
