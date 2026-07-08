package com.example.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/**
 * ClassName: StartupInfoPrinter
 * Description: 应用启动完成后，在控制台打印本机访问地址（IP + 端口）
 *
 * @Author cgp
 * @Version 1.0
 */
@Component
@Slf4j
public class StartupInfoPrinter {

    private final Environment environment;

    public StartupInfoPrinter(Environment environment) {
        this.environment = environment;
    }

    /**
     * 监听应用就绪事件，打印本地与局域网访问地址
     */
    @EventListener(ApplicationReadyEvent.class)
    public void printStartupInfo() {
        // 读取端口，默认 8080
        String port = environment.getProperty("server.port", "8080");
        // 读取上下文路径（context-path），默认为空
        String contextPath = environment.getProperty("server.servlet.context-path", "");
        String localIp = getLocalIp();

        log.info("\n----------------------------------------------------------\n" +
                        "  应用启动成功！访问地址如下：\n" +
                        "  本地(Local):    http://localhost:{}{}\n" +
                        "  局域网(Network): http://{}:{}{}\n" +
                        "----------------------------------------------------------",
                port, contextPath, localIp, port, contextPath);
    }

    /**
     * 获取本机局域网 IPv4 地址，获取失败时回退为 127.0.0.1
     */
    private String getLocalIp() {
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface ni = interfaces.nextElement();
                // 跳过未启用、回环、虚拟网卡
                if (!ni.isUp() || ni.isLoopback() || ni.isVirtual()) {
                    continue;
                }
                Enumeration<InetAddress> addresses = ni.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress addr = addresses.nextElement();
                    // 仅取 IPv4 且非回环地址
                    if (!addr.isLoopbackAddress() && addr.getHostAddress().indexOf(':') < 0) {
                        return addr.getHostAddress();
                    }
                }
            }
        } catch (SocketException e) {
            log.warn("获取本机 IP 失败，回退为 127.0.0.1", e);
        }
        return "127.0.0.1";
    }
}
