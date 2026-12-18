package com.ruoyi.erp.service;

import java.util.List;
import com.ruoyi.erp.domain.ErpMaterial;

/**
 * 物料档案Service接口
 * 
 * @author ruoyi
 * @date 2026-12-18
 */
public interface IErpMaterialService 
{
    /**
     * 查询物料档案
     * 
     * @param id 物料档案主键
     * @return 物料档案
     */
    public ErpMaterial selectErpMaterialById(Long id);

    /**
     * 查询物料档案列表
     * 
     * @param erpMaterial 物料档案
     * @return 物料档案集合
     */
    public List<ErpMaterial> selectErpMaterialList(ErpMaterial erpMaterial);

    /**
     * 新增物料档案
     * 
     * @param erpMaterial 物料档案
     * @return 结果
     */
    public int insertErpMaterial(ErpMaterial erpMaterial);

    /**
     * 修改物料档案
     * 
     * @param erpMaterial 物料档案
     * @return 结果
     */
    public int updateErpMaterial(ErpMaterial erpMaterial);

    /**
     * 批量删除物料档案
     * 
     * @param ids 需要删除的物料档案主键集合
     * @return 结果
     */
    public int deleteErpMaterialByIds(Long[] ids);

    /**
     * 删除物料档案信息
     * 
     * @param id 物料档案主键
     * @return 结果
     */
    public int deleteErpMaterialById(Long id);
}
