package com.ruoyi.erp.service;

import java.util.List;
import com.ruoyi.erp.domain.ErpWarehouse;

/**
 * 仓库档案Service接口
 * 
 * @author ruoyi
 * @date 2026-12-18
 */
public interface IErpWarehouseService 
{
    /**
     * 查询仓库档案
     * 
     * @param id 仓库档案主键
     * @return 仓库档案
     */
    public ErpWarehouse selectErpWarehouseById(Long id);

    /**
     * 查询仓库档案列表
     * 
     * @param erpWarehouse 仓库档案
     * @return 仓库档案集合
     */
    public List<ErpWarehouse> selectErpWarehouseList(ErpWarehouse erpWarehouse);

    /**
     * 新增仓库档案
     * 
     * @param erpWarehouse 仓库档案
     * @return 结果
     */
    public int insertErpWarehouse(ErpWarehouse erpWarehouse);

    /**
     * 修改仓库档案
     * 
     * @param erpWarehouse 仓库档案
     * @return 结果
     */
    public int updateErpWarehouse(ErpWarehouse erpWarehouse);

    /**
     * 批量删除仓库档案
     * 
     * @param ids 需要删除的仓库档案主键集合
     * @return 结果
     */
    public int deleteErpWarehouseByIds(Long[] ids);

    /**
     * 删除仓库档案信息
     * 
     * @param id 仓库档案主键
     * @return 结果
     */
    public int deleteErpWarehouseById(Long id);
}
