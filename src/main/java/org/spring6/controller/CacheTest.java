package org.spring6.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cache")
public class CacheTest {

  @GetMapping("/noCache")
  public Object noCache(HttpServletRequest request, HttpServletResponse response) {
    String body = "noCache-2";
    // 使用固定时间便于演示；实际项目应根据数据变更时间设置
    long lastModified = 1000000000000L; // 2001-09-09 01:46:40 UTC

    // 使用 response 直接设置，避免 ResponseEntity 的 Last-Modified 被 Spring 移除
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Last-Modified", lastModified);

    // 若客户端发送了 If-Modified-Since 且资源未变，返回 304
    long ifModifiedSince = request.getDateHeader("If-Modified-Since");
    if (ifModifiedSince != -1 && ifModifiedSince >= lastModified) {
      return ResponseEntity.status(HttpStatus.NOT_MODIFIED).build();
    }

    return body;
  }

  @GetMapping("/noStore")
  public String noStore(HttpServletResponse response) {
    response.setHeader("Cache-Control", "no-store");
    return "noStore";
  }

  @GetMapping("/public")
  public String publicCache(HttpServletResponse response) {
    response.setHeader("Cache-Control", "public, max-age=60");
    return "publicCache";
  }

  @GetMapping("/private")
  public String privateCache(HttpServletResponse response) {
    response.setHeader("Cache-Control", "private, max-age=60");
    return "privateCache";
  }

}
