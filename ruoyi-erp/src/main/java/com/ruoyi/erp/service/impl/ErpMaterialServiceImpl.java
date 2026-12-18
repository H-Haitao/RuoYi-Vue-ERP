package com.ruoyi.erp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import com.ruoyi.erp.mapper.ErpMaterialMapper;
import com.ruoyi.erp.domain.ErpMaterial;
import com.ruoyi.erp.service.IErpMaterialService;

/**
 * 物料档案Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-12-18
 */
@Slf4j
@Service
public class ErpMaterialServiceImpl implements IErpMaterialService 
{
    @Autowired
    private ErpMaterialMapper erpMaterialMapper;

    /**
     * 查询物料档案
     * 
     * @param id 物料档案主键
     * @return 物料档案
     */
    @Override
    public ErpMaterial selectErpMaterialById(Long id)
    {
        return erpMaterialMapper.selectErpMaterialById(id);
    }

    /**
     * 查询物料档案列表
     * 
     * @param erpMaterial 物料档案
     * @return 物料档案
     */
    @Override
    public List<ErpMaterial> selectErpMaterialList(ErpMaterial erpMaterial)
    {
        return erpMaterialMapper.selectErpMaterialList(erpMaterial);
    }

    /**
     * 新增物料档案
     * 
     * @param erpMaterial 物料档案
     * @return 结果
     */
    @Override
    public int insertErpMaterial(ErpMaterial erpMaterial)
    {
        
        erpMaterial.setCreateTime(DateUtils.getNowDate());
        String materialCode = generateUniqueMaterialCode();
        erpMaterial.setMaterialCode(materialCode);
        log.info("新增物料档案：{}", erpMaterial);
        return erpMaterialMapper.insertErpMaterial(erpMaterial);
    }

    /**
     * 修改物料档案
     * 
     * @param erpMaterial 物料档案
     * @return 结果
     */
    @Override
    public int updateErpMaterial(ErpMaterial erpMaterial)
    {
        return erpMaterialMapper.updateErpMaterial(erpMaterial);
    }

    /**
     * 批量删除物料档案
     * 
     * @param ids 需要删除的物料档案主键
     * @return 结果
     */
    @Override
    public int deleteErpMaterialByIds(Long[] ids)
    {
        return erpMaterialMapper.deleteErpMaterialByIds(ids);
    }

    /**
     * 删除物料档案信息
     * 
     * @param id 物料档案主键
     * @return 结果
     */
    @Override
    public int deleteErpMaterialById(Long id)
    {
        return erpMaterialMapper.deleteErpMaterialById(id);
    }

    /**
 * 生成不重复的六位数字编码
 */
    private String generateUniqueMaterialCode() {
        int maxRetry = 20;
        for (int i = 0; i < maxRetry; i++) {
            // 生成 100000 ~ 999999 的六位数
            int randomNum = ThreadLocalRandom.current().nextInt(100000, 1000000);
            String code = String.valueOf(randomNum);
            // 查库判重
            if (erpMaterialMapper.countByMaterialCode(code) == 0) {
                
                return code;
            }
        }
        throw new RuntimeException("物料编码生成失败，请重试");
    }
}
