package cn.sunnao.nft.depot.base.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author sunnao
 */
public class MoneyUtils {

    /**
     * 元转分
     *
     * @param number 元
     * @return 分
     */
    public static Long yuanToCent(BigDecimal number) {
        return number.multiply(new BigDecimal("100")).longValue();
    }

    /**
     * 分转元
     *
     * @param number 分
     * @return 元
     */
    public static BigDecimal centToYuan(Long number) {
        if (number == null) {
            return null;
        }
        return new BigDecimal(number.toString()).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }
}
