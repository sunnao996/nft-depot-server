package cn.sunnao.nft.depot.base.request;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;

/**
 * 分页请求
 *
 * @author sunnao
 */
@Setter
@Getter
public class PageRequest extends BaseRequest {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 当前页
     */
    private int currentPage;
    /**
     * 每页结果数
     */
    private int pageSize;
}
