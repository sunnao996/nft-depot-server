package cn.sunnao.nft.depot.base.request;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

/**
 * 通用入参
 *
 * @author sunnao
 */
@Setter
@Getter
public class BaseRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

}
