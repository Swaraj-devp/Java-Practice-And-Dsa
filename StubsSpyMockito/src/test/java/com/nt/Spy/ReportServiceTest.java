package com.nt.Spy;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.doReturn;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nt.service.ReportService;

@ExtendWith(MockitoExtension.class) // Tells JUnit to use Mockito
	public class ReportServiceTest {

	    @Spy // 👈 Create a real object but allow partial mocking
	    private ReportService reportService;

	    @Test
	    void testGenerateReport_withSpying() {
	        // 👇 Stub just one method
	        doReturn("Mocked Data").when(reportService).fetchDataFromRemoteService("user123");

	        // 👇 Now test the main method
	        String result = reportService.generateReport("user123");

	        // 👇 Assert that it returned the expected result
	        assertEquals("Report for user123: Mocked Data", result);
	    }
	

}
