package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 微信小程序_首页常见问题对象 wx_home_qa
 *
 * @author soft863
 * @date 2025-03-20
 */
public class WxHomeQa extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 答案 */
    @Excel(name = "答案")
    private String answer;

    /** 删除标志 */
    private String delFlag;

    /** 问题 */
    @Excel(name = "问题")
    private String question;

    @Excel(name = "状态")
    private String status;

    private String readQuantity;

    /**文件列表**/
    private List<WxHomeQaFile> fileList;

    public String getReadQuantity() {
        return readQuantity;
    }

    public void setReadQuantity(String readQuantity) {
        this.readQuantity = readQuantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<WxHomeQaFile> getFileList() {
        return fileList;
    }

    public void setFileList(List<WxHomeQaFile> fileList) {
        this.fileList = fileList;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setAnswer(String answer)
    {
        this.answer = answer;
    }

    public String getAnswer()
    {
        return answer;
    }
    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag()
    {
        return delFlag;
    }
    public void setQuestion(String question)
    {
        this.question = question;
    }

    public String getQuestion()
    {
        return question;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("answer", getAnswer())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("delFlag", getDelFlag())
            .append("question", getQuestion())
            .toString();
    }
}
