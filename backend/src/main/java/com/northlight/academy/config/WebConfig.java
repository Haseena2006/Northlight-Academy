
package com.northlight.academy.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.*;

import java.nio.file.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final Path root;

    public WebConfig(@Value("${app.storage.dir}") String dir) {
        this.root = Paths.get(dir).toAbsolutePath().normalize();
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(
                        root.toUri().toString().endsWith("/")
                                ? root.toUri().toString()
                                : root.toUri() + "/"
                )
                .setCacheControl(
                        CacheControl.maxAge(java.time.Duration.ofDays(7))
                );
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/")
                .setViewName("forward:/index.html");

        registry.addViewController("/{path:[a-zA-Z0-9_-]+}")
                .setViewName("forward:/index.html");

        registry.addViewController("/**/{path:[a-zA-Z0-9_-]+}")
                .setViewName("forward:/index.html");
    }
}
