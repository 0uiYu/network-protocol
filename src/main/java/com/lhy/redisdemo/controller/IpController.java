package com.lhy.redisdemo.controller;

import com.ip2location.IPResult;
import com.lhy.redisdemo.service.IPService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @since 2025/10/24 14:48
 */

@RestController
@RequestMapping("/ip")
@Slf4j
@AllArgsConstructor
@Tag(name = "ip解析")
public class IpController {

    private IPService ipService;

    @GetMapping("/parse")
    @Operation(summary = "解析ip")
    public String parseIp() throws IOException {
        IPResult ipInfo = ipService.getIPInfo("8.8.8.8");
        log.info("==================ipInfo:"+ipInfo+"=====================");
        return "success";
    }

}
