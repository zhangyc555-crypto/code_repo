package com.soft863.biz.domain.response;

import com.soft863.common.annotation.Excel;
import lombok.Data;

/**
 * 平台-合同附件返回参数
 *
 * @author tianyakun
 * @date 2025-03-24
 */
@Data
public class BizContractFileVO{
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 文件url
     */
    @Excel(name = "文件url")
    private String url;


    /**
     * 文件名称
     */
    @Excel(name = "文件名称")
    private String fileName;

}
