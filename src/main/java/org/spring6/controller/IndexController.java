package org.spring6.controller;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

  @GetMapping({"/", "/test"})
  public String index(HttpServletResponse response) {
    // 首页不缓存，确保每次刷新都能重新加载 iframe 以观察缓存效果
    response.setHeader("Cache-Control", "no-store");
    return "index";
  }
}
