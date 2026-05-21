package com.librarymanagement.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.librarymanagement.serviceImp.ReminderService;

@Component
public class DueDateReminderSchedular {
	
	@Autowired
	private ReminderService reminderService;
	
	
	@Scheduled(cron ="0 0 9 * * ?")
	public void runDailyReminder() {
		reminderService.sendEmail();
	}
	

}
