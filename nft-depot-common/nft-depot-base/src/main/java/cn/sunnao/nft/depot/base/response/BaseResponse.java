package cn.sunnao.nft.depot.base.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * 通用出参
 *
 * @author sunnao
 */
@Setter
@Getter
@ToString
public class BaseResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Boolean success;

    private String responseCode;

    private String responseMessage;
}
