package com.Ninza.HRM.EndPointsUtility;

public interface IEndpoints 
{
	//ProjectModule
	String addProject="/addProject";
	String getAllProjects="/getAll";
	String getSingleProject="/project/{projectId}";
	String updateProject="/project/{projectId}";
	String deleteProject="/project/{projectId}";
	String getAllProjects_Pagianated="/projects-paginated";
	
	//Employee Module
	String createEmployee="/employees";
	String getAllEmployees="/employees";
	String getEmployeeById="/employees/{empId}";
	String updateEmployee="/employees/{empId}";
	String deleteEmployee="/employees/{empId}";
}
