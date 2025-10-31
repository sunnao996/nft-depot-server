package cn.sunnao.nft.depot.base.statemachine;

/**
 * @author sunnao
 */
public interface StateMachine<STATE, EVENT> {

    /**
     * 状态机转移
     *
     * @param state 当前状态
     * @param event 触发事件
     * @return 目标状态
     */
    STATE transition(STATE state, EVENT event);
}

