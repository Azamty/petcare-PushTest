package com.pet.exception;


import com.pet.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("程序出现错误",e);
        return Result.error("出错了，请稍后再试");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("程序出现错误");
        String message = e.getMessage();

        System.out.println( message);
        int i = message.indexOf("Duplicate entry");

        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");

        return Result.error(arr[2]+"已存在");
    }

    @ExceptionHandler
    public Result handleBusinessException(BusinessException e){
        log.error("程序出现错误");
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result handleDataIntegrityViolationException(DataIntegrityViolationException e){
        log.error("程序出现错误");
        String message = e.getMessage();
        //System.out.println( message);
        int i = message.indexOf("Column");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[1]+"不能为空");

    }

}
