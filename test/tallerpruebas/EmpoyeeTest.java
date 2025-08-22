package tallerpruebas;



import static org.junit.Assert.*;

import org.junit.Test;

import taller.Employee;
import taller.EmployeeType;

public class EmpoyeeTest {

	@Test
    public void workerCsTest() {
        Employee emp = new Employee(1000, "USD", 0, EmployeeType.Worker);
        float result = emp.cs();
        assertTrue(result >= 1000);
    }
	
	@Test
    public void supervisorCsTest() {
		Employee emp = new Employee(2000, "EUR", 500, EmployeeType.Supervisor);
        float result = emp.cs();
        assertTrue(result > 0);	
	}
	
	@Test
	public void managerCsTest() {
		Employee emp = new Employee(3000, "USD", 1000, EmployeeType.Manager);
        float result = emp.cs();
        assertTrue(result >= 3000);
	}
	
	@Test
	public void workerCalculateYearBonusTest() {
		Employee emp = new Employee(1000, "USD", 0, EmployeeType.Worker);
        assertEquals(386f, emp.CalculateYearBonus(), 0.01);
	}
	
	@Test
	public void supervisorCalculateYearBonusTest() {
		Employee emp = new Employee(2000, "EUR", 0, EmployeeType.Supervisor);
        float salarioConvertido = 2000 * 0.95f;
        float esperado = salarioConvertido + 386f * 0.5f;
        assertEquals(esperado, emp.CalculateYearBonus(), 0.01);
	}
	         
	@Test
	public void managerCalculateYearBonusTest() {
		Employee emp = new Employee(3000, "USD", 0, EmployeeType.Manager);
        float esperado = 3000 + 386f;
        assertEquals(esperado, emp.CalculateYearBonus(), 0.01);
	}

}
