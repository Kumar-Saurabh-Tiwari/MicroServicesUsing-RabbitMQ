package com.practice.UserProductService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

import com.practice.UserProductService.filter.Filter;

@SpringBootApplication
public class UserProductServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserProductServiceApplication.class, args);
	}

	@Bean
	public FilterRegistrationBean jwtFilter(@Value("${app.jwt.secret}") String jwtSecret)
	{
		FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean();
		filterRegistrationBean.setFilter(new Filter(jwtSecret));
		filterRegistrationBean.addUrlPatterns("/userproductservice/v1/user/*");
		return filterRegistrationBean;

	}
}
