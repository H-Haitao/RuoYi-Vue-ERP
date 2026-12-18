package com.ruoyi.erp.mapper;

import java.util.List;
import com.ruoyi.erp.domain.ErpMaterial;

/**
 * 物料档案Mapper接口
 * 
 * @author ruoyi
 * @date 2026-12-18
 */
public interface ErpMaterialMapper 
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
     * 删除物料档案
     * 
     * @param id 物料档案主键
     * @return 结果
     */
    public int deleteErpMaterialById(Long id);

    /**
     * 批量删除物料档案
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteErpMaterialByIds(Long[] ids);

    /**
     * 根据物料编码统计数量
     * 
     * @param materialCode 物料编码
     * @return 数量
     */
    public int countByMaterialCode(String materialCode);
}
