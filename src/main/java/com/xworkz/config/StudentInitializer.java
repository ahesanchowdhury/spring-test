package com.xworkz.config;

import java.io.File;

import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletRegistration;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class StudentInitializer extends AbstractAnnotationConfigDispatcherServletInitializer{
	
	 private int maxUploadSizeInMb=5*1024*1024;

	    @Override
	    protected void customizeRegistration(ServletRegistration.Dynamic registration) {

	      
	        File uploadDirectory = new File(System.getProperty("java.io.tmpdir"));

	        

	        MultipartConfigElement multipartConfigElement =
	                new MultipartConfigElement(uploadDirectory.getAbsolutePath(),
	                        maxUploadSizeInMb, maxUploadSizeInMb * 2, maxUploadSizeInMb / 2);

	        registration.setMultipartConfig(multipartConfigElement);

	    }


	    @Override
	    protected Class<?>[] getRootConfigClasses() {
	        return new Class[0];
	    }

	    @Override
	    protected Class<?>[] getServletConfigClasses() {
	        return new Class[]{StudentConfig.class};
	    }

	    @Override
	    protected String[] getServletMappings() {
	        return new String[]{"/"};
	    }

}
