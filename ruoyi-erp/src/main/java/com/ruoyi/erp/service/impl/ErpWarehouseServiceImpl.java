package com.ruoyi.erp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.erp.mapper.ErpWarehouseMapper;
import com.ruoyi.erp.domain.ErpWarehouse;
import com.ruoyi.erp.service.IErpWarehouseService;

/**
 * 仓库档案Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-12-18
 */
@Service
public class ErpWarehouseServiceImpl implements IErpWarehouseService 
{
    @Autowired
    private ErpWarehouseMapper erpWarehouseMapper;

    /**
     * 查询仓库档案
     * 
     * @param id 仓库档案主键
     * @return 仓库档案
     */
    @Override
    public ErpWarehouse selectErpWarehouseById(Long id)
    {
        return erpWarehouseMapper.selectErpWarehouseById(id);
    }

    /**
     * 查询仓库档案列表
     * 
     * @param erpWarehouse 仓库档案
     * @return 仓库档案
     */
    @Override
    public List<ErpWarehouse> selectErpWarehouseList(ErpWarehouse erpWarehouse)
    {
        return erpWarehouseMapper.selectErpWarehouseList(erpWarehouse);
    }

    /**
     * 新增仓库档案
     * 
     * @param erpWarehouse 仓库档案
     * @return 结果
     */
    @Override
    public int insertErpWarehouse(ErpWarehouse erpWarehouse)
    {
        erpWarehouse.setCreateTime(DateUtils.getNowDate());
        return erpWarehouseMapper.insertErpWarehouse(erpWarehouse);
    }

    /**
     * 修改仓库档案
     * 
     * @param erpWarehouse 仓库档案
     * @return 结果
     */
    @Override
    public int updateErpWarehouse(ErpWarehouse erpWarehouse)
    {
        erpWarehouse.setUpdateTime(DateUtils.getNowDate());
        return erpWarehouseMapper.updateErpWarehouse(erpWarehouse);
    }

    /**
     * 批量删除仓库档案
     * 
     * @param ids 需要删除的仓库档案主键
     * @return 结果
     */
    @Override
    public int deleteErpWarehouseByIds(Long[] ids)
    {
        return erpWarehouseMapper.deleteErpWarehouseByIds(ids);
    }

    /**
     * 删除仓库档案信息
     * 
     * @param id 仓库档案主键
     * @return 结果
     */
    @Override
    public int deleteErpWarehouseById(Long id)
    {
        return erpWarehouseMapper.deleteErpWarehouseById(id);
    }
}
