// 文件：src/main/java/com/yourcompany/service/IPService.java

package com.lhy.redisdemo.service;

import com.ip2location.IP2Location;
import com.ip2location.IPResult;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.io.IOException;

@Service
public class IPService {

    private IP2Location ip2Location;

    // 数据库文件在 resources/geo/ 下
    private static final String DB_FILE_PATH = "geo/IP2LOCATION-LITE-DB5.BIN";

    /**
     * 应用启动时自动加载数据库文件
     */
    @PostConstruct
    public void init() throws Exception {
        ip2Location = new IP2Location();
        ClassPathResource resource = new ClassPathResource(DB_FILE_PATH);

        // 获取文件在磁盘上的真实路径（适用于 jar 包外加载）
        String dbPath = resource.getFile().getAbsolutePath();
        ip2Location.Open(dbPath);
        System.out.println("✅ IP2Location 数据库加载成功: " + dbPath);
    }

    /**
     * 查询 IP 地理位置信息
     */
    public IPResult getIPInfo(String ipAddress) throws IOException {
        IP2Location ip2Location = new IP2Location();
        ip2Location.Open("src/main/resources/geo/IP2LOCATION-LITE-DB5.BIN");

        // ✅ 正确方法：ipQuery()
        IPResult result = ip2Location.IPQuery("8.8.8.8");
        System.out.println("resutl:"+result);

        // 输出结果
        System.out.println("国家: " + result.getCountryLong());
        System.out.println("城市: " + result.getCity());
        System.out.println("纬度: " + result.getLatitude());
        System.out.println("经度: " + result.getLongitude());
        return result;
    }

    /**
     * 应用关闭时释放资源
     */
    @PreDestroy
    public void destroy() {
        if (ip2Location != null) {
            ip2Location.Close();
            System.out.println("🗑️ IP2Location 数据库已关闭");
        }
    }
}