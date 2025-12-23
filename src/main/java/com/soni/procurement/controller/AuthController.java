package com.soni.procurement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Operation(
            summary = "User Login",
            description = "Authenticate user and return JWT token",
            requestBody = @RequestBody(
                    content = @Content(
                            schema = @Schema(example = """
                {
                  "username": "admin",
                  "password": "admin123"
                }
                """)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "JWT Token generated",
                            content = @Content(
                                    schema = @Schema(example = """
                    {
                      "token": "eyJhbGciOiJIUzI1NiJ9..."
                    }
                    """)
                            )
                    )
            }
    )
    @PostMapping("/login")
    public String login() {
        return "{ \"token\": \"dummy-jwt-token\" }";
    }
}
