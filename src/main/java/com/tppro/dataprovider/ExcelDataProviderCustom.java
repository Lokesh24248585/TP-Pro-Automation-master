package com.tppro.dataprovider;

import org.apache.commons.beanutils.Converter;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.*;

public class ExcelDataProviderCustom  implements Iterator {

    private Sheet sheet;
    private Iterator<Row> rowIterator;
    private Class[] parameterTypes;
    private Converter[] parameterConverters;


    @DataProvider(name = "ExcelDataUsingMaps")
    public static Iterator<Object[]> getExcelData(Method m) {

        Map<Integer, Map<String, String>> sheetData = null;
        System.out.println(m.getDeclaringClass().toString());
        if (m.getDeclaringClass().toString().contains("testLogin")) {
            sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");

        }
        else if (m.getDeclaringClass().toString().contains("testCreateNewTask")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testCreateNewTask");
            }

        }else if (m.getDeclaringClass().toString().contains("testAllocationGrid")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "allocationGrid");

            }
        }else if (m.getDeclaringClass().toString().contains("testTaskSummaryScreen")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testTaskSummaryScreen");
            }
        }else if (m.getDeclaringClass().toString().contains("testLinkTask")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLinkTask");
            }
        }else if (m.getDeclaringClass().toString().contains("testEditTask")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testEditTask");
            }
        }else if (m.getDeclaringClass().toString().contains("testReassignTaskWithinWorkGroup")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testReassignTaskWithinWorkGroup");
            }
        }else if (m.getDeclaringClass().toString().contains("testReassignTaskToNewWorkGroup")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testReassignTaskToNewWorkGroup");
            }
        }else if (m.getDeclaringClass().toString().contains("testClosedTask")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testClosedTask");
            }
        }else if (m.getDeclaringClass().toString().contains("testAttachFile")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testAttachFile");
            }
        }else if (m.getDeclaringClass().toString().contains("testDeleteTask")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testDeleteTask");
            }
        }else if (m.getDeclaringClass().toString().contains("testCommentsSection")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testCommentsSection");
            }
        }else if (m.getDeclaringClass().toString().contains("testFindTasks")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testFindTasks");
            }
        }else if (m.getDeclaringClass().toString().contains("testAuditTrailSection")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testAuditTrailSection");
            }
        }else if (m.getDeclaringClass().toString().contains("testManagePortlet")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testManagePortlet");
            }
        }else if (m.getDeclaringClass().toString().contains("testDueDate")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testDueDate");
            }
        }else if (m.getDeclaringClass().toString().contains("testCaseDistribution")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testCaseDistribution");
            }
        }else if (m.getDeclaringClass().toString().contains("testAdministration")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                if(m.getName().toString().contains("validateEmailNotification")){
                    sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testEmailNotification");
                }else {
                    sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testAdministration");
                }

            }
        }else if (m.getDeclaringClass().toString().contains("testMyProfile")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testMyProfile");
            }
        }else if (m.getDeclaringClass().toString().contains("testAddContact")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testAddContact");
            }
        }else if (m.getDeclaringClass().toString().contains("testEmailFunctionality")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testEmailFunctionality");
            }
        }else if (m.getDeclaringClass().toString().contains("testDashboard")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else  if(m.getName().toString().contains("testDashboard__createWGForDashboard")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testManagePortlet");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testDashboard");
            }
        }else if (m.getDeclaringClass().toString().contains("testFindTaskGrid")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testFindTaskGrid");

            }
        }else if (m.getDeclaringClass().toString().contains("testTotalCases")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testTotalCases");
            }
        }else if (m.getDeclaringClass().toString().contains("testProductivity")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testProductivity");
            }
        }else if (m.getDeclaringClass().toString().contains("testDataExtraction")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testDataExtraction");
            }
        }else if (m.getDeclaringClass().toString().contains("testAgeingReport")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testAgeingReport");
            }
        }else if (m.getDeclaringClass().toString().contains("testAdminAutoAllocation")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testAutoAllocation");
            }
        }else if (m.getDeclaringClass().toString().contains("testAuditTrailLoginAnalysis")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLoginAnalysis");
            }
        }else if (m.getDeclaringClass().toString().contains("testSLAReport")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testSLAReport");
            }
        }else if (m.getDeclaringClass().toString().contains("testTimeSpentReport")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testTimeSpentReport");
            }
        }else if (m.getDeclaringClass().toString().contains("testSlaSummary")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testSlaSummary");
            }
        }else if (m.getDeclaringClass().toString().contains("testLastLoginReport")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLastLoginReport");
            }
        }else if (m.getDeclaringClass().toString().contains("testMaxUserCount")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testMaxUserCount");
            }
        }else if (m.getDeclaringClass().toString().contains("testFollowUpReport")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testFollowUpReport");
            }
        }else if (m.getDeclaringClass().toString().contains("testDataImport")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testDataImport");
            }
        }else if (m.getDeclaringClass().toString().contains("testCreateMultipleTasks")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testCreateMultipleTasks");
            }
        }else if (m.getDeclaringClass().toString().contains("testLogout")){
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogout");
            }

        }else if (m.getDeclaringClass().toString().contains("testUserStatus")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")|| m.getName().toString().contains("testUserStatus__testLogoutForOtherUser")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testUserStatus");
            }
        }else if (m.getDeclaringClass().toString().contains("testOnHoldStatus")) {
            if(m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")){
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls","testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testOnHoldStatus");
            }
        }else if (m.getDeclaringClass().toString().contains("testNewDataImport")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testNewDataImport");
            }
        }else if (m.getDeclaringClass().toString().contains("testShiftWiseTicketVolume")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else if (m.getName().toString().contains("testShiftWiseTicketVolume__verifyNewlyCreatedTask")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testCreateNewTask");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testShiftWiseTicketVolume");
            }
        }else if (m.getDeclaringClass().toString().contains("testReconcillation")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLoginAnalysis");
            }
        }else if (m.getDeclaringClass().toString().contains("testManageKnowledgeArticle")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLoginAnalysis");
            }
        }else if (m.getDeclaringClass().toString().contains("testCustomEmail")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testCustomEmail");
            }
        }else if (m.getDeclaringClass().toString().contains("testParentChildRelation")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testOnHoldStatus");
            }
        }else if (m.getDeclaringClass().toString().contains("testUserProvisioning")) {
            sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testMFASignIn");
        }else if (m.getDeclaringClass().toString().contains("testColumnHierarchyInDE")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testDataExtraction");
            }
        }else if (m.getDeclaringClass().toString().contains("testWTT")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else if (m.getName().toString().contains("testWTTCreateTask__TPPrologin")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testMFASignIn");
            }  else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testWTTAccount");
            }
        }
        else if (m.getDeclaringClass().toString().contains("testAutoAllocationRR")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testAutoAllocationRR");
            }
        } else if (m.getDeclaringClass().toString().contains("testAutoAllocationBasic")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testAutoAllocationRR");
            }
        }else if (m.getDeclaringClass().toString().contains("testFormLayout")) {
            sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testMFASignIn");
        }else if (m.getDeclaringClass().toString().contains("testQuickEdit")) {
            sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
        }
        else if (m.getDeclaringClass().toString().contains("testFeedbackSurvey")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }
        }
        else if (m.getDeclaringClass().toString().contains("testSubTaskRRAutoAllocation")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testAutoAllocationRR");
            }
        }else if (m.getDeclaringClass().toString().contains("testTimeTracking")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testTimeTracking");
            }
        }else if (m.getDeclaringClass().toString().contains("testReportScheduling")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testTimeTracking");

            }
        }else if (m.getDeclaringClass().toString().contains("testManageEscalation")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testManageEscalation");
            }
        }else if (m.getDeclaringClass().toString().contains("testCustomerPortalWTTRoundRobin")) {

            if (m.getName().toString().contains("testCustomerPortalWTTRoundRobin__validate_customPortalLoginPage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testWTTAccount");
            }else if (m.getName().toString().contains("testCustomerPortalWTTRoundRobin__validate_SSOLoginPage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testMFASignIn");
            }
            else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testCustomerPortalWTTRoundRobin");
            }
        }else if (m.getDeclaringClass().toString().contains("testAutomationApprovalFlow")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testAutomatedApproval");
            }
        }else if (m.getDeclaringClass().toString().contains("testManageEscalation")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testManageEscalation");
            }
        }else if (m.getDeclaringClass().toString().contains("testApprovalFlowManual")) {
            if (m.getName().toString().contains("testSimpleLogin__validate_TPPro_HomePage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPPro.xls", "testLogin");
            }else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testApprovalFlowManual");
            }
        }else if (m.getDeclaringClass().toString().contains("testKBCustomerPortalWTT")) {

            if (m.getName().toString().contains("testKBCustomerPortalWTT__validate_customPortalLoginPage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testWTTAccount");
            } else if (m.getName().toString().contains("testKBCustomerPortalWTT__validate_SSOLoginPage")) {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testMFASignIn");
            } else {
                sheetData = readExcelSheet("src/test/java/testData/testDataTPProRoadMap.xls", "testCustomerPortalWTTRoundRobin");
            }
        }

        List<Object[]> excelData = new ArrayList<Object[]>();
        for (Map<String, String> rowData : sheetData.values()) {
            String executionStatus = rowData.get("ExecutionStatus");
            if (null != executionStatus && "y".equalsIgnoreCase(executionStatus.trim())) {
                excelData.add(new Object[] { rowData });
            }
        }

        return excelData.iterator();
    }

    @Override
    public boolean hasNext() {
        return rowIterator.hasNext();

    }

    @Override
    public Object next() {
        String[] data;
        if (rowIterator != null && rowIterator.hasNext()) {
            Object[] args = parseLine(rowIterator.next());
            System.out.println(args);
            return args;

        }
        return null;
    }
    private Object[] parseLine(Row row) {
        int len = row.getPhysicalNumberOfCells();
        Object[] ovals = new Object[len];
        for (int i = 0; i < len; i++) {
            ovals[i] = parameterConverters[i].convert(parameterTypes[i], row.getCell(i));
        }
        return ovals;
    }

    public static Map<Integer, Map<String, String>> readExcelSheet(String path, String sheetName){
        File f = new File(path);
        FileInputStream is = null;
        try {
            is = new FileInputStream(f);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        Workbook book = null;
        try {
            book =  getWorkbook(is, path);;
        } catch (IOException e) {
            e.printStackTrace();
        }
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        Sheet sheet = book.getSheet(sheetName);
        for(int i=1;i<sheet.getPhysicalNumberOfRows();i++){
            Row currRow = sheet.getRow(i);
            if(null == currRow)
                continue;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            int columnCount = sheet.getRow(0).getLastCellNum();
            for(int j=0;j<columnCount;j++){
                String header = sheet.getRow(0).getCell(j).getStringCellValue();
                String value = "";

                Cell currCell = currRow.getCell(j);
                if(null != currCell){
                    currCell.setCellType(CellType.STRING);
                    value = currCell.getStringCellValue();
                }
                rowData.put(header, value);

            }
            /// FOR SINGLE ROW DATA ITS SELF (PUT BREAK)
            sheetData.put(Integer.valueOf(i), rowData);

        }

        return sheetData;

    }
    private static Workbook getWorkbook(FileInputStream inputStream, String excelFilePath)
            throws IOException {
        Workbook workbook = null;

        if (excelFilePath.endsWith("xlsx")) {
            workbook = new XSSFWorkbook(inputStream);
        } else if (excelFilePath.endsWith("xls")) {
            workbook = new HSSFWorkbook(inputStream);
        } else {
            throw new IllegalArgumentException("The specified file is not Excel file");
        }
        return workbook;
    }
}
