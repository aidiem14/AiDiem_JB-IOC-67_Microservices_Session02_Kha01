package ra.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.demo.constant.MessageConst;
import ra.demo.dto.response.ApiResponse;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Lỗi sai định dạng JSON
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        return new ResponseEntity<>(new ApiResponse<>(
                false,
                "Định dạng request body không hợp lệ",
                null,
                null,
                HttpStatus.BAD_REQUEST,
                LocalDateTime.now()
        ), HttpStatus.BAD_REQUEST);
    }

    // 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>(new ApiResponse<>(
                false,
                ex.getMessage(),
                null,
                null,
                HttpStatus.BAD_REQUEST,
                LocalDateTime.now()
        ), HttpStatus.BAD_REQUEST);
    }

    // B500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(Exception ex) {
        return new ResponseEntity<>(new ApiResponse<>(
                false,
                MessageConst.ERROR_INTERNAL_SERVER,
                null,
                ex.getMessage(), // Đưa chi tiết lỗi thực tế vào field errors để debug
                HttpStatus.INTERNAL_SERVER_ERROR,
                LocalDateTime.now()
        ), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}