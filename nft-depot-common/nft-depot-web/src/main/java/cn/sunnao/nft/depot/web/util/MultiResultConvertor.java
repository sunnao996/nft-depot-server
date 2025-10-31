package cn.sunnao.nft.depot.web.util;

import cn.sunnao.nft.depot.base.response.PageResponse;
import cn.sunnao.nft.depot.web.vo.MultiResult;

import static cn.sunnao.nft.depot.base.response.ResponseCode.SUCCESS;

/**
 * @author sunnao
 */
public class MultiResultConvertor {

    public static <T> MultiResult<T> convert(PageResponse<T> pageResponse) {
        return new MultiResult<T>(true, SUCCESS.name(), SUCCESS.name(), pageResponse.getDatas(), pageResponse.getTotal(), pageResponse.getCurrentPage(), pageResponse.getPageSize());
    }
}
