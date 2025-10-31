package cn.sunnao.nft.depot.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author sunnao
 * @since 2024/1/20 16:09
 */
@SpringBootApplication(scanBasePackages = "cn.sunnao.nft.depot.auth")
public class NftDepotGatewayApplication {

    static void main(String[] args) {
        SpringApplication.run(NftDepotGatewayApplication.class, args);
    }

}
