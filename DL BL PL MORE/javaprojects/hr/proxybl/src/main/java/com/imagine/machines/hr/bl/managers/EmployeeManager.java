package com.imagine.machines.hr.bl.managers;

import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
import java.math.*;
import com.imagine.machines.network.common.*;
import com.imagine.machines.network.client.*;
import com.imagine.machines.network.common.exceptions.*;

public class EmployeeManager implements EmployeeManagerInterface {
    
    private EmployeeManager() throws BLException {}

    private static EmployeeManager employeeManager = null;

    public static EmployeeManager getEmployeeManager() throws BLException {
        if (employeeManager == null) employeeManager = new EmployeeManager();
        return employeeManager;
    }

    public void addEmployee(EmployeeInterface employee) throws BLException {
        BLException blException = new BLException();
        if (employee == null) {
            blException.setGenericException("Employee required");
            throw blException;
        }
        
        String employeeId = employee.getEmployeeId();
        String name = employee.getName();
        DesignationInterface designation = employee.getDesignation();
        Date dob = employee.getDateOfBirth();
        char gender = employee.getGender();
        BigDecimal basicSalary = employee.getBasicSalary();
        String panNumber = employee.getPANNumber();
        String aadharCardNumber = employee.getAadharCardNumber();

        if (employeeId != null && employeeId.trim().length() > 0) {
            blException.addException("employeeId", "Employee ID should be nil/empty");
        }
        if (name == null || name.trim().length() == 0) {
            blException.addException("name", "Name required");
        }
        if (designation == null || designation.getCode() <= 0) {
            blException.addException("designation", "Designation required");
        }
        if (dob == null) {
            blException.addException("dateOfBirth", "Date of birth required");
        }
        if (gender == ' ') {
            blException.addException("gender", "Gender required");
        }
        if (basicSalary == null || basicSalary.signum() == -1) {
            blException.addException("basicSalary", "Invalid Basic Salary");
        }
        if (panNumber == null || panNumber.trim().length() == 0) {
            blException.addException("panNumber", "PAN Number required");
        }
        if (aadharCardNumber == null || aadharCardNumber.trim().length() == 0) {
            blException.addException("aadharCardNumber", "Aadhar Card Number required");
        }

        if (blException.hasException()) throw blException;

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("addEmployee");
        request.setArguements(new Object[]{employee});
        
        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            EmployeeInterface emp = (EmployeeInterface) response.getResult();
            employee.setEmployeeId(emp.getEmployeeId());
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public void updateEmployee(EmployeeInterface employee) throws BLException {
        BLException blException = new BLException();
        if (employee == null) {
            blException.setGenericException("Employee required");
            throw blException;
        }

        String employeeId = employee.getEmployeeId();
        String name = employee.getName();
        DesignationInterface designation = employee.getDesignation();
        Date dob = employee.getDateOfBirth();
        char gender = employee.getGender();
        BigDecimal basicSalary = employee.getBasicSalary();
        String panNumber = employee.getPANNumber();
        String aadharCardNumber = employee.getAadharCardNumber();

        if (employeeId == null || employeeId.trim().length() == 0) {
            blException.addException("employeeId", "Employee ID required");
        }
        if (name == null || name.trim().length() == 0) {
            blException.addException("name", "Name required");
        }
        if (designation == null || designation.getCode() <= 0) {
            blException.addException("designation", "Designation required");
        }
        if (dob == null) {
            blException.addException("dateOfBirth", "Date of birth required");
        }
        if (gender == ' ') {
            blException.addException("gender", "Gender required");
        }
        if (basicSalary == null || basicSalary.signum() == -1) {
            blException.addException("basicSalary", "Invalid Basic Salary");
        }
        if (panNumber == null || panNumber.trim().length() == 0) {
            blException.addException("panNumber", "PAN Number required");
        }
        if (aadharCardNumber == null || aadharCardNumber.trim().length() == 0) {
            blException.addException("aadharCardNumber", "Aadhar Card Number required");
        }

        if (blException.hasException()) throw blException;

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("updateEmployee");
        request.setArguements(new Object[]{employee});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public void removeEmployee(String employeeId) throws BLException {
        BLException blException = new BLException();
        if (employeeId == null || employeeId.trim().length() == 0) {
            blException.addException("employeeId", "Employee ID required");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("removeEmployee");
        request.setArguements(new Object[]{employeeId});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public EmployeeInterface getEmployeeByEmployeeId(String employeeId) throws BLException {
        BLException blException = new BLException();
        if (employeeId == null || employeeId.trim().length() == 0) {
            blException.addException("employeeId", "Employee ID required");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployeeByEmployeeId");
        request.setArguements(new Object[]{employeeId});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            return (EmployeeInterface) response.getResult();
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public EmployeeInterface getEmployeeByPANNumber(String panNumber) throws BLException {
        BLException blException = new BLException();
        if (panNumber == null || panNumber.trim().length() == 0) {
            blException.addException("panNumber", "PAN Number required");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployeeByPANNumber");
        request.setArguements(new Object[]{panNumber});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            return (EmployeeInterface) response.getResult();
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public EmployeeInterface getEmployeeByAadharCardNumber(String aadharCardNumber) throws BLException {
        BLException blException = new BLException();
        if (aadharCardNumber == null || aadharCardNumber.trim().length() == 0) {
            blException.addException("aadharCardNumber", "Aadhar Card Number required");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployeeByAadharCardNumber");
        request.setArguements(new Object[]{aadharCardNumber});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            return (EmployeeInterface) response.getResult();
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public int getEmployeeCount() {
        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployeeCount");

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            return (Integer) response.getResult();
        } catch (NetworkException networkException) {
            throw new RuntimeException(networkException.getMessage());
        }
    }

    public boolean employeeIdExists(String employeeId) {
        if (employeeId == null || employeeId.trim().length() == 0) return false;
        
        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("employeeIdExists");
        request.setArguements(new Object[]{employeeId});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            return (Boolean) response.getResult();
        } catch (NetworkException networkException) {
            throw new RuntimeException(networkException.getMessage());
        }
    }

    public boolean employeePANNumberExists(String panNumber) {
        if (panNumber == null || panNumber.trim().length() == 0) return false;

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("employeePANNumberExists");
        request.setArguements(new Object[]{panNumber});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            return (Boolean) response.getResult();
        } catch (NetworkException networkException) {
            throw new RuntimeException(networkException.getMessage());
        }
    }

    public boolean employeeAadharCardNumberExists(String aadharCardNumber) {
        if (aadharCardNumber == null || aadharCardNumber.trim().length() == 0) return false;

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("employeeAadharCardNumberExists");
        request.setArguements(new Object[]{aadharCardNumber});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            return (Boolean) response.getResult();
        } catch (NetworkException networkException) {
            throw new RuntimeException(networkException.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public Set<EmployeeInterface> getEmployees() {
        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployees");

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            return (Set<EmployeeInterface>) response.getResult();
        } catch (NetworkException networkException) {
            throw new RuntimeException(networkException.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public Set<EmployeeInterface> getEmployeeByDesignationCode(int designationCode) throws BLException {
        BLException blException = new BLException();
        if (designationCode <= 0) {
            blException.addException("designationCode", "Invalid Designation Code");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployeeByDesignationCode");
        request.setArguements(new Object[]{designationCode});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            return (Set<EmployeeInterface>) response.getResult();
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public int getEmployeeCountByDesignationCode(int designationCode) throws BLException {
        BLException blException = new BLException();
        if (designationCode <= 0) {
            blException.addException("designationCode", "Invalid Designation Code");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("getEmployeeCountByDesignationCode");
        request.setArguements(new Object[]{designationCode});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            return (Integer) response.getResult();
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }

    public boolean designationAlloted(int designationCode) throws BLException {
        BLException blException = new BLException();
        if (designationCode <= 0) {
            blException.addException("designationCode", "Invalid Designation Code");
            throw blException;
        }

        Request request = new Request();
        request.setManager("EmployeeManager");
        request.setAction("designationAlloted");
        request.setArguements(new Object[]{designationCode});

        NetworkClient client = new NetworkClient();
        try {
            Response response = client.send(request);
            if (response.hasException()) {
                throw (BLException) response.getException();
            }
            return (Boolean) response.getResult();
        } catch (NetworkException networkException) {
            blException.setGenericException(networkException.getMessage());
            throw blException;
        }
    }
}
