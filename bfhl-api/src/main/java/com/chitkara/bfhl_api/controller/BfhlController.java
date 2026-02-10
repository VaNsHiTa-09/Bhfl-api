package com.chitkara.bfhl_api.controller;

import com.chitkara.bfhl_api.ai.GeminiService;
import com.chitkara.bfhl_api.model.ApiResponse;
import com.chitkara.bfhl_api.model.BfhlRequest;
import com.chitkara.bfhl_api.service.MathService;
import org.springframework.web.bind.annotation.*;

@RestController
public class BfhlController {

    private static final String EMAIL = "vanshita2318.be23@chitkara.edu.in";

    private final MathService mathService;
    private final GeminiService geminiService;

    public BfhlController(MathService mathService, GeminiService geminiService) {
        this.mathService = mathService;
        this.geminiService = geminiService;
    }

    @GetMapping("/health")
    public ApiResponse<Void> health() {
        return new ApiResponse<>(true, EMAIL, null);
    }

    @PostMapping("/bfhl")
    public ApiResponse<?> bfhl(@RequestBody BfhlRequest req) {

        int count =
                (req.getFibonacci() != null ? 1 : 0) +
                        (req.getPrime() != null ? 1 : 0) +
                        (req.getLcm() != null ? 1 : 0) +
                        (req.getHcf() != null ? 1 : 0) +
                        (req.getAi() != null ? 1 : 0);

        if (count != 1) {
            throw new IllegalArgumentException("Exactly one key is required");
        }

        if (req.getFibonacci() != null) {
            return new ApiResponse<>(true, EMAIL,
                    mathService.fibonacci(req.getFibonacci()));
        }

        if (req.getPrime() != null) {
            return new ApiResponse<>(true, EMAIL,
                    mathService.filterPrimes(req.getPrime()));
        }

        if (req.getLcm() != null) {
            return new ApiResponse<>(true, EMAIL,
                    mathService.lcm(req.getLcm()));
        }

        if (req.getHcf() != null) {
            return new ApiResponse<>(true, EMAIL,
                    mathService.hcf(req.getHcf()));
        }

        return new ApiResponse<>(true, EMAIL,
                geminiService.ask(req.getAi()));
    }
}
