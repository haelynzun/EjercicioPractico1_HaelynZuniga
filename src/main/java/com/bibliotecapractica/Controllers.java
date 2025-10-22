package com.bibliotecapractica;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class Controllers {

    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    @GetMapping("/libros")
    public String libros() {
        return "libros";
    }

    
}

/*package com.bibliotecapractica;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.templatemode.TemplateMode;

@Configuration
public class Controllers implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("index");
        registry.addViewController("/libros").setViewName("libros");
        //registry.addViewController("/multimedia").setViewName("multimedia");
        //registry.addViewController("/iframes").setViewName("iframes");
        //registry.addViewController("/login").setViewName("login");
        // Si tienes templates/registro/nuevo.html
        //registry.addViewController("/registro/nuevo").setViewName("registro/nuevo");
    } 

    @Bean
    public SpringResourceTemplateResolver templateResolver_0() {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        // importante: la barra final
        resolver.setPrefix("classpath:/templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setOrder(0);
        resolver.setCheckExistence(true);
        return resolver;
    }
}*/

