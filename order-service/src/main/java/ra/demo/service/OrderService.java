package ra.demo.service;

import ra.demo.dto.response.ApiResponse;

public interface OrderService {
    ApiResponse<String> checkStatus();
}