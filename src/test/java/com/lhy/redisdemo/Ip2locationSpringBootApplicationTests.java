package com.lhy.redisdemo;


import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import com.google.i18n.phonenumbers.geocoding.PhoneNumberOfflineGeocoder;
import com.ip2location.IP2Location;
import com.ip2location.IPResult;
import com.lhy.redisdemo.service.IPService;
import com.lhy.redisdemo.service.MailService;
import com.lhy.redisdemo.utils.OkHttpUtil;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.collections.CollectionUtils;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @since 2025/10/24 15:02
 */

@SpringBootTest
@Slf4j
public class Ip2locationSpringBootApplicationTests {


    @Autowired
    private IPService ipService;

    @Autowired
    private MailService mailService;


    /**
     * Function:ip2location技术-----查询ip地址信息
     * Why:登录场景-检测用户电话号码是否正确
     * How:
     *
     * @throws IOException
     */
    @Test
    public void test() throws IOException {
        String ip = "1.1.1.1";
        String binFile = "src/main/resources/geo/IP2LOCATION-LITE-DB11.BIN";
        IP2Location loc = new IP2Location();
        loc.Open(binFile);
        IPResult ipResult = loc.IPQuery(ip);

        System.out.println("国家："+ipResult.getCountryLong());
        System.out.println("地区："+ipResult.getRegion());
        System.out.println("城市："+ipResult.getCity());
        System.out.println("经度："+ipResult.getLongitude());
        System.out.println("纬度："+ipResult.getLatitude());
        System.out.println("ip状态:"+ipResult.getStatus());

    }

    @Test
    public void test1() {
        String pn  = "+41440 23 82 23";
        String pn1 = "+861888 910 167";
        PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();

        try {
            Phonenumber.PhoneNumber switchPhoneNumber = phoneUtil.parse(pn1, "CH");
            boolean validNumber = phoneUtil.isValidNumber(switchPhoneNumber);
            String format = phoneUtil.format(switchPhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
            log.info("====================parse :"+switchPhoneNumber+"===================");
            log.info("====================validNumber:"+validNumber+"===================");
            log.info("=================="+"formatPhone："+format+"=====================");

        } catch (NumberParseException e) {
            log.info("====================NumberParseException reason is:"+e.toString()+"===================");
        }
    }

    @Test
    public void test2(){
//        String swissNumberStr = "086 1888 910 1697";
        String swissNumberStr = " +8618 88 91 0 1 697";  //有些格式比如 0086作为前缀会报错，不给出国家号不能解析出号码归属地
        PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();
        try {
            Phonenumber.PhoneNumber swissNumberProto = phoneUtil.parse(swissNumberStr, "CH");
            boolean validNumber = phoneUtil.isValidNumber(swissNumberProto);
            PhoneNumberOfflineGeocoder geocoder = PhoneNumberOfflineGeocoder.getInstance();
            String descriptionForNumber = geocoder.getDescriptionForNumber(swissNumberProto, Locale.CHINESE);
            System.out.println("号码是否有效："+validNumber);
            System.out.println(swissNumberProto);
            System.out.println("电话号码所在地区："+descriptionForNumber);
        } catch (NumberParseException e) {
            System.err.println("NumberParseException was thrown: " + e.toString());
        }

    }

    @Test
    public void test3(){
        String chinaNumberStr = "086 123456";
        PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();
        try {
            Phonenumber.PhoneNumber ch = phoneUtil.parse(chinaNumberStr, "CH");
            boolean validNumber = phoneUtil.isValidNumber(ch);
            System.out.println(validNumber);

        } catch (NumberParseException e) {
            throw new RuntimeException(e);
        }
    }


    /**
     * comons-lang3
     */
    @Test
    public void test4(){
        String s = "";
        boolean notBlank = StringUtils.isBlank(s);
        System.out.println("字符串："+notBlank);

        ArrayList<String> list = new ArrayList<>();
        boolean notEmpty = CollectionUtils.isNotEmpty(list);
        System.out.println("集合："+notEmpty);

    }


    @Autowired
    private JavaMailSender mailSender;

    @Test
    public void test5(){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("18889101697@139.com");
        message.setTo("1932365387@qq.com");
        message.setSubject("这是一封通过java程序发送的邮件");
        message.setText("Hello,这是邮件正文");
        mailSender.send(message);
        System.out.println("邮件已发送至对方的邮箱");
    }


    @Autowired
    private OkHttpUtil okHttpUtil;


    /**
     * 同步get请求
     */
    @Test
    public void test6(){
        OkHttpClient client = okHttpUtil.getClient();
        Request request = new Request.Builder()
                .url("https://www.tongyi.com/?sessionId=04149d91b26d428581c0fca227fc31bf")
                .get() // .get() 可省略，GET 是默认方法
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                System.out.println(response.body().string());
            } else {
                System.out.println("请求失败: " + response.code());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    /**
     * OkHttp
     * @throws IOException
     */
    @Test
    public void test8() throws IOException {
        GetExample example = new GetExample();
        String response = example.run("https://raw.github.com/square/okhttp/master/README.md");
        System.out.println(response);

    }

    public class GetExample {
        final OkHttpClient client = new OkHttpClient();

        String run(String url) throws IOException {
            Request request = new Request.Builder()
                    .url(url)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                return response.body().string();
            }
        }
    }


    @Test
    void test9(){

// 自定义配置（推荐）
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)  // 连接超时
                .readTimeout(30, TimeUnit.SECONDS)    // 读取超时
                .writeTimeout(15, TimeUnit.SECONDS)   // 写入超时
                .build();

        //自定义客户端实例
        OkHttpClient builder = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(30,TimeUnit.SECONDS)
                .writeTimeout(15,TimeUnit.SECONDS)
                .build();

        new Request.Builder()
                .url("http://10.41.3.2:3306/").build();

        Request request = new Request.Builder()
                .url("https://api.example.com/data")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                String responseData = response.body().string();
                // 处理响应数据
                System.out.println("响应数据: " + responseData);
            } else {
                throw new IOException("请求失败: " + response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }


}
