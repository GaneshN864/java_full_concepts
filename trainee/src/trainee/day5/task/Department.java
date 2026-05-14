package trainee.day5.task;

import java.util.*;

public class Department {
	private int deptId;
	private String deptName;
	private List<Employee> l;

	public Department() {
	};

	public Department(int deptId, String deptName, List l) {
		this.deptId = deptId;
		this.deptName = deptName;
		setL(l);
	}

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public List<Employee> getL() {
		return l;
	}

	public void setL(List<Employee> l) {
		if (l == null) {
			this.l = new ArrayList<Employee>();
		} else {
			this.l = l;
		}
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public void addEmployee(Employee e) {
		if(l.isEmpty())
			l.add(e);
		else {
			for(Employee list:l) {
				if(list.getEmpId()==e.getEmpId()) {
//					System.out.println("Duplicate");
					return;
				}
			}
			l.add(e);
		}
	}

	public void display() {
		System.out.println("Department ID: " + deptId);
		System.out.println("Department Name:" + deptName);
		if (l!=null) {
//			HrDepartment hr = new HrDepartment();
			for (Employee e : l) {
				HrDepartment.displayEmployeeDetails(e);
			}
		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(deptId, deptName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Department other = (Department) obj;
		return deptId == other.deptId ;
	}
	

}
