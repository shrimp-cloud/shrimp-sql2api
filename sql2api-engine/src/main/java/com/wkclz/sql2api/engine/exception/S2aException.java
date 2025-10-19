package com.wkclz.sql2api.engine.exception;


/**
 * 系统异常，一般是设计上的问题。需要优化设计才能解决
 * @author shrimp
 */
public class S2aException extends RuntimeException {

    protected Integer code = -1;

    public S2aException() {
        super();
    }

    public S2aException(String msg) {
        super(msg);
    }

    public S2aException(Integer code, String msg) {
        super(msg);
        this.code = code;
    }

    public static S2aException remind(String msg) {
        return new S2aException(0, msg);
    }

    public static S2aException error(String msg) {
        return new S2aException(-1, msg);
    }


    /**
     * 标准错误返回
     */

    public static S2aException result(Integer code, String msg) {
        return new S2aException(code, msg);
    }

}
