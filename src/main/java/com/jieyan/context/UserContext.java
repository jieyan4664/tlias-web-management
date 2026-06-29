package com.jieyan.context;

/**
 * 用户上下文 - 使用ThreadLocal存储当前登录用户信息
 */
public class UserContext {
    
    private static final ThreadLocal<Integer> threadLocal = new ThreadLocal<>();
    
    /**
     * 设置当前用户ID
     */
    public static void setCurrentUserId(Integer userId) {
        threadLocal.set(userId);
    }
    
    /**
     * 获取当前用户ID
     */
    public static Integer getCurrentUserId() {
        return threadLocal.get();
    }
    
    /**
     * 清除当前用户ID（防止内存泄漏）
     */
    public static void clear() {
        threadLocal.remove();
    }
}
