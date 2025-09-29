package com.soft863.common.utils.uuid;

import com.soft863.common.core.domain.BaseEntity;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;

public class EntityUtils {

    public static void setCreate(BaseEntity entity)
    {
        entity.setCreateBy(SecurityUtils.getNickName());
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setUpdateBy(SecurityUtils.getNickName());
        entity.setUpdateTime(DateUtils.getNowDate());
    }

    public static void setUpdate(BaseEntity entity)
    {
        entity.setUpdateBy(SecurityUtils.getNickName());
        entity.setUpdateTime(DateUtils.getNowDate());
    }
}
