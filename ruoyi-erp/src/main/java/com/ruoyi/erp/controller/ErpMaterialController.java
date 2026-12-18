package com.ruoyi.erp.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import lombok.extern.slf4j.Slf4j;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.erp.domain.ErpMaterial;
import com.ruoyi.erp.service.IErpMaterialService;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import java.io.IOException;

/**
 * 物料档案Controller
 * 
 * @author ruoyi
 * @date 2026-12-18
 */
@Slf4j
@RestController
@RequestMapping("/material/material")
public class ErpMaterialController extends BaseController
{
    @Autowired
    private IErpMaterialService erpMaterialService;

    /**
     * 查询物料档案列表
     */
    @PreAuthorize("@ss.hasPermi('material:material:list')")
    @GetMapping("/list")
    public TableDataInfo list(ErpMaterial erpMaterial)
    {
        startPage();
        List<ErpMaterial> list = erpMaterialService.selectErpMaterialList(erpMaterial);
        return getDataTable(list);
    }

    /**
     * 导出物料档案列表
     */
    @PreAuthorize("@ss.hasPermi('material:material:export')")
    @Log(title = "物料档案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ErpMaterial erpMaterial)
    {
        List<ErpMaterial> list = erpMaterialService.selectErpMaterialList(erpMaterial);
        ExcelUtil<ErpMaterial> util = new ExcelUtil<ErpMaterial>(ErpMaterial.class);
        util.exportExcel(response, list, "物料档案数据");
    }

    /**
     * 获取物料档案详细信息
     */
    @PreAuthorize("@ss.hasPermi('material:material:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(erpMaterialService.selectErpMaterialById(id));
    }

    /**
     * 新增物料档案
     */
    @PreAuthorize("@ss.hasPermi('material:material:add')")
    @Log(title = "物料档案", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated ErpMaterial erpMaterial,
                         @RequestParam(value = "file", required = false) MultipartFile file
    ) throws IOException
    {
        log.info("新增物料档案：{}", erpMaterial);
        if (file != null && !file.isEmpty()) {
            String url = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), file);
            erpMaterial.setImgUrl(url);
        }
        return toAjax(erpMaterialService.insertErpMaterial(erpMaterial));
    }

    /**
     * 修改物料档案
     */
    @PreAuthorize("@ss.hasPermi('material:material:edit')")
    @Log(title = "物料档案", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated ErpMaterial erpMaterial,
        @RequestParam(value = "file", required = false) MultipartFile file
    ) throws IOException
    {
        log.info("修改物料档案：{}", erpMaterial);
        if (file != null && !file.isEmpty()) {
            String url = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), file);
            erpMaterial.setImgUrl(url);
        }
        return toAjax(erpMaterialService.updateErpMaterial(erpMaterial));
    }

    /**
     * 删除物料档案
     */
    @PreAuthorize("@ss.hasPermi('material:material:remove')")
    @Log(title = "物料档案", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(erpMaterialService.deleteErpMaterialByIds(ids));
    }
}
