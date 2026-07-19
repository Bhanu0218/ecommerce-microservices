package com.shoppy.api_gateway;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.circuitbreaker.resilience4j.ReactiveResilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;

import java.time.Duration;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

	@Bean
	public RouteLocator routeBuilder(RouteLocatorBuilder routeLocatorBuilder) {
		return routeLocatorBuilder.routes()
				.route(p -> p
						.path("/ecommerce/api/v1/items/**")
						.filters(f -> f
								.rewritePath("/ecommerce/api/v1/items(?<remaining>/?.*)", "/api/v1/items${remaining}")
								.circuitBreaker(config -> config
										.setName("itemsCircuitBreaker")
										.setFallbackUri("forward:/api/v1/contact-support")
								)
								.retry(retryConfig -> retryConfig
										.setRetries(3)
										.setMethods(HttpMethod.GET)
										.setBackoff(Duration.ofMillis(100), Duration.ofMillis(1000), 2, true)
								)
								.requestRateLimiter(config -> config
										.setRateLimiter(rateLimiter())
										.setKeyResolver(keyResolver())
								)
						)
						.uri("lb://ITEMS")
				)
				.route(p -> p
						.path("/ecommerce/api/v1/admin/**")
						.filters(f -> f
								.rewritePath(
										"/ecommerce/api/v1/admin/(?<segment>.*)",
										"/api/v1/admin/${segment}"
								)
						)
						.uri("lb://ITEMS")
				)
				.route(p -> p
						.path("/ecommerce/api/v1/orders**")
						.filters(f -> f
								.rewritePath("/ecommerce/api/v1/orders/?(?<segment>.*)", "/api/v1/orders${segment}")
								.circuitBreaker(config -> config
										.setName("ordersCircuitBreaker")
										.setFallbackUri("forward:/api/v1/contact-support")
								)
						)
						.uri("lb://ORDERS")
				)
				.route(p -> p
						.path("/ecommerce/api/v1/auth/**")
						.filters( f -> f
								.rewritePath("/ecommerce/api/v1/auth/(?<segment>.*)", "/api/v1/auth/${segment}")
						)
						.uri("lb://USER-SERVICE")
				)
				.build();

	}

	@Bean
	public Customizer<ReactiveResilience4JCircuitBreakerFactory> defaultCustomizer() {
		return factory -> factory.configureDefault(id -> new Resilience4JConfigBuilder(id)
				.circuitBreakerConfig(CircuitBreakerConfig.ofDefaults())
				.timeLimiterConfig(TimeLimiterConfig.custom()
						.timeoutDuration(Duration.ofSeconds(4))
						.build())
				.build()); // Crucial: This returns the Resilience4JCircuitBreakerConfiguration object
	}

	@Bean
	public KeyResolver keyResolver() {
		return exchange -> exchange
				.getPrincipal()
				.map(principal -> principal.getName())
				.cast(String.class)
				.defaultIfEmpty("anonymous");
	}

	@Bean
	public RedisRateLimiter rateLimiter() {
		return new RedisRateLimiter(1,60,20);
	}


}
