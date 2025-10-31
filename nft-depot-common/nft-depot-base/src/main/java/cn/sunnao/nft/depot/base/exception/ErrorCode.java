package cn.sunnao.nft.depot.base.exception;

/**
 * 错误码
 *
 * @author sunnao
 */
public interface ErrorCode {
    /**
     * 错误码
     *
     * @return 错误码
     */
    String getCode();

    /**
     * 错误信息
     *
     * @return 错误信息
     */
    String getMessage();
}
