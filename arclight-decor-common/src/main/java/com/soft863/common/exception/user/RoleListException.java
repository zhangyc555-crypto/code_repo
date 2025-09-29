package com.soft863.common.exception.user;

/**
 * 角色异常类
 *
 * @author sys
 */
public class RoleListException extends UserException
{
    private static final long serialVersionUID = 1L;

    public RoleListException()
    {
        super("work.blocked", null);
    }
}
