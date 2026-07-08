package ra.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ra.demo.constant.MessageConst;
import ra.demo.dto.response.ApiResponse;
import ra.demo.service.OrderService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    @Override
    public ApiResponse<String> checkStatus() {
        return new ApiResponse<>(
                true,
                "Thành công",
                MessageConst.HEALTH_CHECK_SUCCESS, // Dữ liệu trả về nằm ở biến data
                null,
                HttpStatus.OK,
                LocalDateTime.now()
        );
    }
}