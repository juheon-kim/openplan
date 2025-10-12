package com.openplan.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import com.openplan.app.config.AppConfigList;

@SpringBootApplication(
		scanBasePackages = {
				"com.openplan.app",
				"com.openplan.common"
		}
)
@EntityScan(basePackages = {
		"com.openplan.common.entity"
})
@EnableJpaRepositories(basePackages = {
		"com.openplan.common.repository"
})
@EnableJpaAuditing
@Import(AppConfigList.class)
public class AppApplication {

	public static void main(String[] args) {
		System.out.println("AppApplication Hello world!");
		SpringApplication.run(AppApplication.class, args);
	}

}

