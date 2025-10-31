package cn.sunnao.nft.depot.cache.config;

import com.alicp.jetcache.anno.config.EnableMethodCache;
import org.springframework.context.annotation.Configuration;

/**
 * 缓存配置
 *
 * @author sunnao
 */
@Configuration
@EnableMethodCache(basePackages = "cn.sunnao.nft.depot")
public class CacheConfiguration {
}
