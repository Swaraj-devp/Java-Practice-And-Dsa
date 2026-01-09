package com.nt.service;


public class ReportService {

    public String generateReport(String userId) {
        String data = fetchDataFromRemoteService(userId); // 👈 This is the internal method
        return "Report for " + userId + ": " + data;
    }

    public String fetchDataFromRemoteService(String userId) {
      
        return "Sensitive Data from Remote";
    }
}
