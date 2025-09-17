package com.app.schedulers;

import java.util.Date;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AppSchedulers {
	
	@Scheduled(fixedDelay = 5000)
	public void doSchedulerWork1() throws Exception {
		System.out.println("From doSchedulerWork1 method: Timestamp: "+new Date()+", ThreadName: "+Thread.currentThread().getName());
	}
	
	@Scheduled(fixedRate = 3000)
	public void doSchedulerWork2() throws Exception {
		System.out.println("From doSchedulerWork2 method: Timestamp: "+new Date()+", ThreadName: "+Thread.currentThread().getName());
	}
	
	@Scheduled(fixedRate = 2000, initialDelay = 3000)
	public void doSchedulerWork3() throws Exception {
		System.out.println("From doSchedulerWork3 method: Timestamp: "+new Date()+", ThreadName: "+Thread.currentThread().getName());
	}
}
