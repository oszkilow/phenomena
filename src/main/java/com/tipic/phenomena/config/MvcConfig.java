package com.tipic.phenomena.config;
import org.springframework.validation.Validator;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



@Configuration
public class MvcConfig implements WebMvcConfigurer {


    @Override
    public Validator getValidator(){
        return new LocalValidatorFactoryBean();
    }
}