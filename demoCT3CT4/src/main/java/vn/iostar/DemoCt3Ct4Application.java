package vn.iostar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

@SpringBootApplication(scanBasePackages = {"vn.iostar"})
@ComponentScan
public class DemoCt3Ct4Application {

	public static void main(String[] args) {
		SpringApplication.run(DemoCt3Ct4Application.class, args);
	}

	public InternalResourceViewResolver viewResolver() {
		 InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		 viewResolver.setViewClass(JstlView.class);
		 viewResolver.setPrefix("/WEB-INF/views/");
		 viewResolver.setSuffix(".jsp");
		 return viewResolver;
		 }
}
