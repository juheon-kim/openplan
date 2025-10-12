package com.openplan.app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Open Academy - 보험 상품 관리 시스템 API")
                        .description("""
                                ## 📋 API 개요
                                
                                B2B 보험 플랫폼의 보험 설계(견적) 시스템을 위한 REST API입니다.
                                보험 상품 선택부터 설계 생성, 보험료 계산까지의 전 과정을 지원합니다.
                                
                                ## 🚀 주요 기능
                                
                                - **상품 관리**: 보험 상품 목록 조회 및 상세 정보 조회
                                - **설계 관리**: 비동기 보험 설계 생성 및 상태 모니터링
                                - **담보 관리**: 설계별 담보 선택 및 변경
                                - **비동기 처리**: Spring @Async를 활용한 백그라운드 설계 처리
                                
                                ## 🔧 기술 스택
                                
                                - Spring Boot 3.4.10
                                - Spring Data JPA (Hibernate)
                                - H2 Database (개발용)
                                - SpringDoc OpenAPI 3.0
                                
                                ## 📝 사용 방법
                                
                                1. 상품 목록을 조회하여 원하는 보험 상품을 선택합니다.
                                2. 설계 생성 API를 호출하여 비동기로 설계를 생성합니다.
                                3. 설계 상태 조회 API로 진행 상황을 모니터링합니다.
                                4. 설계 완료 후 상세 정보를 조회합니다.
                                
                                ## ⚠️ 주의사항
                                
                                - 모든 API는 JSON 형식으로 요청/응답합니다.
                                - 설계 생성은 비동기 처리되므로 즉시 완료되지 않습니다.
                                - 설계 상태를 주기적으로 확인하여 완료 여부를 판단하세요.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Open Academy 개발팀")
                                .email("dev@openacademy.com")
                                .url("https://openacademy.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("개발 서버 (로컬 개발용)"),
                        new Server()
                                .url("https://api-dev.openacademy.com")
                                .description("개발 서버 (원격)"),
                        new Server()
                                .url("https://api.openacademy.com")
                                .description("운영 서버")
                ))
                .tags(List.of(
                        new Tag()
                                .name("상품 관리")
                                .description("보험 상품 조회 및 관리 API"),
                        new Tag()
                                .name("설계 관리")
                                .description("보험 설계 생성, 조회 및 상태 관리 API"),
                        new Tag()
                                .name("담보 관리")
                                .description("설계별 담보 선택 및 변경 API")
                ))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT 토큰을 사용한 인증 (향후 구현 예정)")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}

