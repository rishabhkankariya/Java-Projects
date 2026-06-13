package com.imagine.machines.hr.server;
import com.imagine.machines.network.server.*;
import com.imagine.machines.network.common.*;
import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;

public class RequestHandler implements RequestHandlerInterface
{
 private DesignationManagerInterface designationManager;
 private EmployeeManagerInterface employeeManager;
 public RequestHandler()
 {
  try
  {
   designationManager = DesignationManager.getDesignationManager();
   employeeManager = EmployeeManager.getEmployeeManager();
  }catch(BLException blException)
   {
    System.out.println("Exception during RequestHandler initialization:");
    if (blException.hasGenericException()) {
        System.out.println(blException.getGenericException());
    }
    blException.printStackTrace();
   }
 }
 public Response process(Request request)
 {
  Response response = new Response();
  String manager = request.getManager();
  String action  = request.getAction();
  Object[] arguments = request.getArguements();
  
  if(manager.equals("DesignationManager")) 
  {
   if(designationManager == null)
   {
    response.setSuccess(false);
    response.setException("DesignationManager is null");
    return response;
   }
   if(action.equals("getDesignations"))
   {
    Object result = designationManager.getDesignations();
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("addDesignation"))
   {
    try{
     designationManager.addDesignation((DesignationInterface)arguments[0]);
     Object result = arguments[0];
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("updateDesignation"))
   {
    try{
     designationManager.updateDesignation((DesignationInterface)arguments[0]);
     Object result = arguments[0];
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("removeDesignation"))
   {
    try{
     designationManager.removeDesignation((int)arguments[0]);
     response.setSuccess(true);
     response.setResult(null);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getDesignationByCode"))
   {
    try{
     Object result = designationManager.getDesignationByCode((int)arguments[0]); 
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getDesignationByTitle"))
   {
    try{
     Object result = designationManager.getDesignationByTitle((String)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getDesignationCount"))
   {
    Object result = designationManager.getDesignationCount();
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("designationCodeExists"))
   {
    Object result = designationManager.designationCodeExists((int)arguments[0]);
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("designationTitleExists"))
   {
    Object result = designationManager.designationTitleExists((String)arguments[0]);
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
  } // DesignationManager Parts end here
  
  if(manager.equals("EmployeeManager"))
  {
   if(employeeManager == null)
   {
    response.setSuccess(false);
    response.setException("EmployeeManager is null");
    return response;
   }
   if(action.equals("getEmployees"))
   {
    Object result = employeeManager.getEmployees();
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("addEmployee"))
   {
    try{
     employeeManager.addEmployee((EmployeeInterface)arguments[0]);
     Object result = arguments[0];
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("updateEmployee"))
   {
    try{
     employeeManager.updateEmployee((EmployeeInterface)arguments[0]);
     Object result = arguments[0];
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("removeEmployee"))
   {
    try{
     employeeManager.removeEmployee((String)arguments[0]);
     response.setSuccess(true);
     response.setResult(null);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getEmployeeByEmployeeId"))
   {
    try{
     Object result = employeeManager.getEmployeeByEmployeeId((String)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getEmployeeByPANNumber"))
   {
    try{
     Object result = employeeManager.getEmployeeByPANNumber((String)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getEmployeeByAadharCardNumber"))
   {
    try{
     Object result = employeeManager.getEmployeeByAadharCardNumber((String)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getEmployeeCount"))
   {
    Object result = employeeManager.getEmployeeCount();
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("employeeIdExists"))
   {
    Object result = employeeManager.employeeIdExists((String)arguments[0]);
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("employeePANNumberExists"))
   {
    Object result = employeeManager.employeePANNumberExists((String)arguments[0]);
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("employeeAadharCardNumberExists"))
   {
    Object result = employeeManager.employeeAadharCardNumberExists((String)arguments[0]);
    response.setSuccess(true);
    response.setResult(result);
    response.setException(null);
    return response;
   }
   if(action.equals("getEmployeeByDesignationCode"))
   {
    try{
     Object result = employeeManager.getEmployeeByDesignationCode((int)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("getEmployeeCountByDesignationCode"))
   {
    try{
     Object result = employeeManager.getEmployeeCountByDesignationCode((int)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
   if(action.equals("designationAlloted"))
   {
    try{
     Object result = employeeManager.designationAlloted((int)arguments[0]);
     response.setSuccess(true);
     response.setResult(result);
     response.setException(null);
     return response;
    }
    catch(BLException blException)
    {
     response.setException(blException.getMessage());
     response.setResult(null);
     response.setSuccess(false);
     return response;
    }
   }
  } // EmployeeManager Parts end here
  
  return response;
 }
}
/* 
client side :- java -classpath ..\..\netclient\build\libs\netclient.jar;..\..\netcommon\build\libs\netcommon.jar;..\..\common\dist\hr-common.jar;..\..\proxybl\build\libs\proxybl.jar;..\build\libs\pl.jar;c:\itext7\*;..\..\dbdl\build\libs\dbdl.jar;. DesignationModelTestCase
server side :- java -classpath ..\build\libs\hrserver.jar;..\..\netcommon\build\libs\netcommon.jar;..\..\netserver\build\libs\netserver.jar;..\..\bl\build\libs\bl.jar;..\..\dbdl\build\libs\dbdl.jar;..\..\common\dist\hr-common.jar;c:\mysqljar\*;. com.imagine.machines.hr.server.main.Main
*/