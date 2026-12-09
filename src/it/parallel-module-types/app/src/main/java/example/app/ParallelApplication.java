package example.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** 使用普通业务包名，让回归能从实际产物核对插件识别出的主类。 */
@SpringBootApplication
public class ParallelApplication {

    /** 保留真实启动入口，供构建插件写入清单。 */
    public static void main(String[] args) {
        SpringApplication.run(ParallelApplication.class, args);
    }
}
