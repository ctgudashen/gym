package com.lushen.handler;

import com.lushen.common.exception.BaseException;
import com.lushen.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import javax.validation.ConstraintViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;

import java.sql.SQLIntegrityConstraintViolationException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 业务异常
    @ExceptionHandler(BaseException.class)
    public Result<?> handleBaseException(BaseException ex) {
        log.warn("业务异常: {}", ex.getMessage(), ex);
        return Result.error(ex.getMessage());
    }

    // 参数校验异常（@Valid/@Validated）
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst().map(e -> e.getField() + " " + e.getDefaultMessage())
                .orElse("参数校验失败");
        log.warn("参数校验异常: {}", msg, ex);
        return Result.error(msg);
    }

    // 表单/路径绑定异常
    @ExceptionHandler(BindException.class)
    public Result<?> handleBindException(BindException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst().map(e -> e.getField() + " " + e.getDefaultMessage())
                .orElse("参数绑定失败");
        log.warn("参数绑定异常: {}", msg, ex);
        return Result.error(msg);
    }

    // 单参数校验异常
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<?> handleConstraintViolation(ConstraintViolationException ex) {
        String msg = ex.getConstraintViolations().stream()
                .findFirst().map(v -> v.getMessage())
                .orElse("参数不合法");
        log.warn("约束校验异常: {}", msg, ex);
        return Result.error(msg);
    }

    // 缺少参数
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public Result<?> handleMissingParam(MissingServletRequestParameterException ex) {
        String msg = "缺少必要参数: " + ex.getParameterName();
        log.warn(msg, ex);
        return Result.error(msg);
    }

    // 参数类型错误
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public Result<?> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String msg = "参数类型错误: " + ex.getName();
        log.warn(msg, ex);
        return Result.error(msg);
    }

    // 请求体JSON错误
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<?> handleNotReadable(HttpMessageNotReadableException ex) {
        String msg = "请求体格式错误或缺失";
        log.warn(msg, ex);
        return Result.error(msg);
    }

    // 请求方法不支持
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result<?> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        String msg = "请求方法不支持: " + ex.getMethod();
        log.warn(msg, ex);
        return Result.error(msg);
    }

    // 唯一约束冲突（如课程名唯一）
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<?> handleDuplicateKey(DuplicateKeyException ex) {
        String msg = "唯一约束冲突，相关数据已存在";
        log.warn(msg + ": " + ex.getMessage(), ex);
        return Result.error(msg);
    }

    // 外键/非空等数据完整性（如课程类型不存在导致外键失败）
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result<?> handleDataIntegrity(DataIntegrityViolationException ex) {
        String lower = ex.getMostSpecificCause() != null
                ? ex.getMostSpecificCause().getMessage().toLowerCase()
                : ex.getMessage().toLowerCase();
        String msg = "数据完整性错误";
        if (lower.contains("foreign key") || lower.contains("a foreign key constraint fails")) {
            msg = "关联数据不存在或已被删除（可能的外键约束）";
        } else if (lower.contains("cannot be null") || lower.contains("null")) {
            msg = "必填字段缺失";
        }
        log.warn(msg + ": " + ex.getMessage(), ex);
        return Result.error(msg);
    }

    // SQL层面的完整性异常
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public Result<?> handleSqlIntegrity(SQLIntegrityConstraintViolationException ex) {
        String msg = "数据库唯一/外键约束违反";
        log.warn(msg + ": " + ex.getMessage(), ex);
        return Result.error(msg);
    }

    // JWT相关异常
    @ExceptionHandler({ExpiredJwtException.class, SignatureException.class, MalformedJwtException.class})
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result<?> handleJwtExceptions(RuntimeException ex) {
        String msg = "登录状态无效或已过期，请重新登录";
        log.warn("JWT异常: {}", ex.getMessage(), ex);
        return Result.error(msg);
    }

    // 资源/接口不存在（需已启用 throw-exception-if-no-handler-found）
    @ExceptionHandler({NoResourceFoundException.class, NoHandlerFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Result<?> handleNotFound(Exception ex) {
        String msg = "请求的资源/接口不存在";
        log.warn(msg + ": " + ex.getMessage(), ex);
        return Result.error(msg);
    }

    // 兜底异常
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<?> handleAll(Exception ex) {
        String msg = "服务器内部错误，请稍后重试";
        log.error("未处理异常: {}", ex.getMessage(), ex);
        return Result.error(msg);
    }
}