package com.soft863.common.exception.file;

import com.soft863.common.exception.base.BaseException;

/**
 * 文件信息异常类
 *
 * @author sys
 */
public class FileException extends BaseException
{
    private static final long serialVersionUID = 1L;

    public FileException(String code, Object[] args)
    {
        super("file", code, args, null);
    }

}
