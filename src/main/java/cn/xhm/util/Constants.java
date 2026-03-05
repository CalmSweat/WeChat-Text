package cn.xhm.util;

/**
 * 常量类
 */
public class Constants {
    // HTTP 状态码
    public static final int SUCCESS_CODE = 200;
    public static final int BAD_REQUEST_CODE = 400;
    public static final int NOT_FOUND_CODE = 404;
    public static final int ERROR_CODE = 500;

    // 通用消息
    public static final String SUCCESS_MESSAGE = "操作成功";
    public static final String INSERT_SUCCESS_MESSAGE = "新增成功";
    public static final String UPDATE_SUCCESS_MESSAGE = "更新成功";
    public static final String DELETE_SUCCESS_MESSAGE = "删除成功";
    public static final String QUERY_SUCCESS_MESSAGE = "查询成功";

    // 错误消息
    public static final String PARAM_ERROR_MESSAGE = "参数错误";
    public static final String NOT_FOUND_MESSAGE = "未找到数据";
    public static final String SYSTEM_ERROR_MESSAGE = "系统错误";
    public static final String DATABASE_ERROR_MESSAGE = "数据库操作失败";
}
