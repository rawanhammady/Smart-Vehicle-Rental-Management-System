package payments;
import users.*;
import vehicles.*;

public class RentalContract {
    public static int contractidbase = 3000;
    private int contractID;
    private double paymentRC;
    private String contractDate;
    private int noDays;
    private String vType;
    private String vID;
    private String custName;
    private String empName;
    private int custNum;
    private int empID;
    private double insuranceType;

    public RentalContract(Vehicle v, Customer customer, Employee employee, int days, String contractDate, double insurance, double payment) {
        this.contractDate = contractDate;
        this.vType = v.getType();
        this.vID = v.getVehicleID();
        this.custName = customer.getCustomerName();
        this.custNum = customer.getCustomerNumber();
        this.empName = employee.getEmployeeName();
        this.empID = employee.getEmployeeID();
        this.noDays = days;
        this.insuranceType = insurance;
        this.paymentRC = payment;
        this.contractID = contractidbase++;
    }

    public String getVID() {
        return this.vID;
    }
    public double getPaymentRC() {
        return this.paymentRC;
    }
    public String getContractDate() {
        return this.contractDate;
    }
    public int getContractID() {
        return this.contractID;
    }
    public int getNoDays() {
        return this.noDays;
    }
    public String getVType() {
        return this.vType;
    }
    public String getCustName() {
        return this.custName;
    }
    public String getEmpName() {
        return this.empName;
    }
    public int getEmpID() {
        return this.empID;
    }
    public int getCustNum() {
        return this.custNum;
    }
    public double getInsuranceType() {
        return this.insuranceType;
    }

    public void showRentalContract() {
        String ins=""; 
        if (insuranceType == 0.25) {
            ins = "Regular Insurance";
        }
        else if (insuranceType == 0.5) {
            ins = "Premium Insurance";
        }

        System.out.println("\nRental contract\n\nPayment: " + this.paymentRC + "\nVehicle ID: " + this.vID + "\nContract Date: " + this.contractDate + 
        "\nNumber of Days: " + this.noDays + "\nVehicle Type: " + this.vType + "\nInsurance Type: " + ins + "\nCustomer Name: " 
        + this.custName + "\nCustomer Number: " + this.custNum + "\nEmployee Name: " + this.empName + "\nEmployee ID: " + this.empID + "\n");
    }
}
