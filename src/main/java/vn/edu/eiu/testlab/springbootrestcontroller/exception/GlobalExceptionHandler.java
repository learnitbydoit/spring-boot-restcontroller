package vn.edu.eiu.testlab.springbootrestcontroller.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import vn.edu.eiu.testlab.springbootrestcontroller.entity.ErrorResponse;
/**
 * Thay vì viết các @ExceptionHandler trong từng class RestController, Ta sẽ gom chúng lại đặt trong class này.
 * Class này đóng vai trò giống như một bộ lọc, giúp bắt lỗi và đưa ra thông báo chủ động trước khi gửi về cho client.*/
@ControllerAdvice //Filter lọc tất cả các lỗi từ các controller
public class GlobalExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> catchError(StudentException e) {
        ErrorResponse er = new ErrorResponse(HttpStatus.NOT_FOUND.value(),e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(er);
    }
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> catchAllErrors(Exception e) {
        ErrorResponse er = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(er);
    }
}
