package com.example.demo.config;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.example.demo.tasklet.HelloTasklet;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

	@Autowired
	private HelloTasklet helloTasklet;

	@Bean
	protected Step sampleStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
		return new StepBuilder("HelloStep", jobRepository).tasklet(helloTasklet, transactionManager).build();
	}

	@Bean
	protected Job sampleJob(JobRepository jobRepository, PlatformTransactionManager transactionManager)
			throws Exception {
		return new JobBuilder("HelloJob", jobRepository).incrementer(new RunIdIncrementer())
				.start(sampleStep(jobRepository, transactionManager)).build();
	}
	
}
