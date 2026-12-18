package com.ruoyi.biz.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 认购订单
 */
@ApiModel("认购订单")
public class BizOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    @ApiModelProperty("订单ID")
    private Long orderId;

    /** 订单号 */
    @ApiModelProperty("订单号")
    private String orderNo;

    /** 会员ID */
    @ApiModelProperty("会员ID")
    private Long memberId;

    /** 手机号 */
    @ApiModelProperty("手机号")
    private String phone;

    /** 产品ID */
    @ApiModelProperty("产品ID")
    private Long productId;

    /** 产品名称 */
    @ApiModelProperty("产品名称")
    private String productName;

    /** 产品所属系列ID */
    @ApiModelProperty("系列ID，同 categoryId")
    private Long categoryId;

    /** 产品所属系列名称 */
    @ApiModelProperty("系列名称")
    private String categoryName;

    /** 系列封面 */
    @ApiModelProperty("系列封面图")
    private String seriesCoverUrl;

    /** 支付/返利币种 */
    @ApiModelProperty("支付/返利币种")
    private String currency;

    /** 认购价格 */
    @ApiModelProperty("认购价格")
    private BigDecimal price;

    /** 认购份数 */
    @ApiModelProperty("认购份数")
    private Integer quantity;

    /** 每日返利 */
    @ApiModelProperty("每日返利")
    private BigDecimal dailyRebate;

    /** 总天数 */
    @ApiModelProperty("总天数")
    private Integer durationDays;

    /** 剩余天数 */
    @ApiModelProperty("剩余天数")
    private Integer remainingDays;

    /** 上次返利日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date lastRebateDate;

    /** 是否提现指定产品 */
    @ApiModelProperty("是否提现指定产品")
    private String withdrawRequired;

    @ApiModelProperty("业务模式快照 REBATE/ASSIST")
    private String bizMode;

    @ApiModelProperty("本次发放助力值快照")
    private BigDecimal assistValue;

    @ApiModelProperty("本金返还天数快照")
    private Integer principalReturnDays;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty("预计退本时间")
    private Date principalReturnAt;

    @ApiModelProperty("是否已退本 0否 1是")
    private String principalReturned;

    @ApiModelProperty("入账方式快照 CREDIT/ACCUMULATE/PROTECT")
    private String incomeMode;

    @ApiModelProperty("累计周期天数快照（ACCUMULATE）")
    private Integer accumulateCycleDays;

    @ApiModelProperty("对档产品快照（ACCUMULATE）")
    private Long relatedProductId;

    @ApiModelProperty("对档产品名称")
    private String relatedProductName;

    @ApiModelProperty("当前周期累计金额")
    private BigDecimal accumulatedAmount;

    @ApiModelProperty("当前周期已累计天数")
    private Integer accumulateDays;

    @ApiModelProperty("满周期无对档暂停 0否1是")
    private String accumulatePaused;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty("当前累计周期开始时间")
    private Date accumulateCycleStartAt;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty("上次累计日期")
    private Date lastAccumulateDate;

    @ApiModelProperty("累计结算已消耗的对档激活份数（本单累计）")
    private Integer relatedSlotsUsed;

    @ApiModelProperty("当前累计周期内已结算份数")
    private Integer accumulateSettledShares;

    @ApiModelProperty("是否可手动结算累计（仅 ACCUMULATE）")
    private Boolean canSettleAccumulate;

    @ApiModelProperty("认购记录是否展示累计。ACCUMULATE 恒 true；PROTECT 保护期内 false")
    private Boolean accumulateVisible;

    @ApiModelProperty("保护天数N快照（PROTECT）")
    private Integer protectDays;

    @ApiModelProperty("是否有可用对档激活份额（未耗尽）")
    private Boolean relatedProductOwned;

    @ApiModelProperty("对档产品已激活份数")
    private Integer relatedActivatedQty;

    @ApiModelProperty("对档剩余可用结算份额")
    private Integer relatedSlotsAvailable;

    @ApiModelProperty("本次预计可结算份数")
    private Integer settleableShares;

    @ApiModelProperty("一拖二：下级几份同档激活上级1份，0关闭")
    private Integer unlockDirectQty;

    @ApiModelProperty("激活后再等待多少小时才开始日返，快照")
    private Integer unlockDelayHours;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty("开始返利时间。一拖二未达标为 null")
    private Date incomeStartTime;

    @ApiModelProperty("激活状态：0未激活 1至少有一份已激活")
    private String activateStatus;

    @ApiModelProperty("是否至少有一份已到返利时间")
    private Boolean incomeReady;

    @ApiModelProperty("本单已激活份数")
    private Integer activatedQty;

    @ApiModelProperty("本单已开始返利份数")
    private Integer incomeReadyQty;

    @ApiModelProperty("已激活份数每天实际返利，币种同 currency")
    private BigDecimal incomeDailyRebate;

    @ApiModelProperty("直属下级已认购同档产品份数")
    private Integer unlockDirectHave;

    @ApiModelProperty("认购后是否展示一拖二。unlockDirectQty>0 且非助力为 true")
    private Boolean showUnlock;

    @ApiModelProperty("本单全部激活所需直推同产品份数 = quantity * unlockDirectQty")
    private Integer unlockNeedQty;

    @ApiModelProperty("还差直推份数，min 0")
    private Integer unlockRemainQty;

    @ApiModelProperty("一拖二说明文案，认购后展示。优先产品 unlockRuleText")
    private String unlockRuleText;

    @ApiModelProperty("true=未激活不发日返（CREDIT/ACCUMULATE）。PROTECT 保护期为 false")
    private Boolean incomeNeedsUnlock;

    /** 状态 */
    @ApiModelProperty("订单状态：0持仓中 1已完成 2已取消")
    private String status;

    @ApiModelProperty("用户是否可取消")
    private Boolean canCancel;

    public Long getOrderId()
    {
        return orderId;
    }

    public void setOrderId(Long orderId)
    {
        this.orderId = orderId;
    }

    public String getOrderNo()
    {
        return orderNo;
    }

    public void setOrderNo(String orderNo)
    {
        this.orderNo = orderNo;
    }

    public Long getMemberId()
    {
        return memberId;
    }

    public void setMemberId(Long memberId)
    {
        this.memberId = memberId;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    @ApiModelProperty("系列ID，同 categoryId")
    public Long getSeriesId()
    {
        return categoryId;
    }

    public void setSeriesId(Long seriesId)
    {
        this.categoryId = seriesId;
    }

    public String getCategoryName()
    {
        return categoryName;
    }

    public void setCategoryName(String categoryName)
    {
        this.categoryName = categoryName;
    }

    @ApiModelProperty("系列名称，同 categoryName")
    public String getSeriesName()
    {
        return categoryName;
    }

    public void setSeriesName(String seriesName)
    {
        this.categoryName = seriesName;
    }

    public String getSeriesCoverUrl()
    {
        return seriesCoverUrl;
    }

    public void setSeriesCoverUrl(String seriesCoverUrl)
    {
        this.seriesCoverUrl = seriesCoverUrl;
    }

    public String getCurrency()
    {
        return currency;
    }

    public void setCurrency(String currency)
    {
        this.currency = currency;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public Integer getQuantity()
    {
        return quantity;
    }

    public void setQuantity(Integer quantity)
    {
        this.quantity = quantity;
    }

    public int quantityOrOne()
    {
        if (quantity == null || quantity.intValue() < 1)
        {
            return 1;
        }
        return quantity.intValue();
    }

    public BigDecimal getDailyRebate()
    {
        return dailyRebate;
    }

    public void setDailyRebate(BigDecimal dailyRebate)
    {
        this.dailyRebate = dailyRebate;
    }

    public Integer getDurationDays()
    {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays)
    {
        this.durationDays = durationDays;
    }

    public Integer getRemainingDays()
    {
        return remainingDays;
    }

    public void setRemainingDays(Integer remainingDays)
    {
        this.remainingDays = remainingDays;
    }

    public Date getLastRebateDate()
    {
        return lastRebateDate;
    }

    public void setLastRebateDate(Date lastRebateDate)
    {
        this.lastRebateDate = lastRebateDate;
    }

    public String getWithdrawRequired()
    {
        return withdrawRequired;
    }

    public void setWithdrawRequired(String withdrawRequired)
    {
        this.withdrawRequired = withdrawRequired;
    }

    public String getBizMode() { return bizMode; }
    public void setBizMode(String bizMode) { this.bizMode = bizMode; }
    public boolean assistMode() { return "ASSIST".equalsIgnoreCase(bizMode); }
    public BigDecimal getAssistValue() { return assistValue; }
    public void setAssistValue(BigDecimal assistValue) { this.assistValue = assistValue; }
    public Integer getPrincipalReturnDays() { return principalReturnDays; }
    public void setPrincipalReturnDays(Integer principalReturnDays) { this.principalReturnDays = principalReturnDays; }
    public Date getPrincipalReturnAt() { return principalReturnAt; }
    public void setPrincipalReturnAt(Date principalReturnAt) { this.principalReturnAt = principalReturnAt; }
    public String getPrincipalReturned() { return principalReturned; }
    public void setPrincipalReturned(String principalReturned) { this.principalReturned = principalReturned; }

    public String getIncomeMode() { return incomeMode; }
    public void setIncomeMode(String incomeMode) { this.incomeMode = incomeMode; }
    public boolean accumulateIncome() { return "ACCUMULATE".equalsIgnoreCase(incomeMode); }
    public boolean protectIncome() { return "PROTECT".equalsIgnoreCase(incomeMode); }
    public Integer getAccumulateCycleDays() { return accumulateCycleDays; }
    public void setAccumulateCycleDays(Integer accumulateCycleDays) { this.accumulateCycleDays = accumulateCycleDays; }
    public Long getRelatedProductId() { return relatedProductId; }
    public void setRelatedProductId(Long relatedProductId) { this.relatedProductId = relatedProductId; }
    public String getRelatedProductName() { return relatedProductName; }
    public void setRelatedProductName(String relatedProductName) { this.relatedProductName = relatedProductName; }
    public BigDecimal getAccumulatedAmount() { return accumulatedAmount; }
    public void setAccumulatedAmount(BigDecimal accumulatedAmount) { this.accumulatedAmount = accumulatedAmount; }
    public Integer getAccumulateDays() { return accumulateDays; }
    public void setAccumulateDays(Integer accumulateDays) { this.accumulateDays = accumulateDays; }
    public String getAccumulatePaused() { return accumulatePaused; }
    public void setAccumulatePaused(String accumulatePaused) { this.accumulatePaused = accumulatePaused; }
    public Date getAccumulateCycleStartAt() { return accumulateCycleStartAt; }
    public void setAccumulateCycleStartAt(Date accumulateCycleStartAt) { this.accumulateCycleStartAt = accumulateCycleStartAt; }
    public Date getLastAccumulateDate() { return lastAccumulateDate; }
    public void setLastAccumulateDate(Date lastAccumulateDate) { this.lastAccumulateDate = lastAccumulateDate; }
    public Integer getRelatedSlotsUsed() { return relatedSlotsUsed; }
    public void setRelatedSlotsUsed(Integer relatedSlotsUsed) { this.relatedSlotsUsed = relatedSlotsUsed; }
    public Integer getAccumulateSettledShares() { return accumulateSettledShares; }
    public void setAccumulateSettledShares(Integer accumulateSettledShares) { this.accumulateSettledShares = accumulateSettledShares; }
    public Boolean getCanSettleAccumulate() { return canSettleAccumulate; }
    public void setCanSettleAccumulate(Boolean canSettleAccumulate) { this.canSettleAccumulate = canSettleAccumulate; }
    public Boolean getAccumulateVisible() { return accumulateVisible; }
    public void setAccumulateVisible(Boolean accumulateVisible) { this.accumulateVisible = accumulateVisible; }
    public Integer getProtectDays() { return protectDays; }
    public void setProtectDays(Integer protectDays) { this.protectDays = protectDays; }
    public Boolean getRelatedProductOwned() { return relatedProductOwned; }
    public void setRelatedProductOwned(Boolean relatedProductOwned) { this.relatedProductOwned = relatedProductOwned; }
    public Integer getRelatedActivatedQty() { return relatedActivatedQty; }
    public void setRelatedActivatedQty(Integer relatedActivatedQty) { this.relatedActivatedQty = relatedActivatedQty; }
    public Integer getRelatedSlotsAvailable() { return relatedSlotsAvailable; }
    public void setRelatedSlotsAvailable(Integer relatedSlotsAvailable) { this.relatedSlotsAvailable = relatedSlotsAvailable; }
    public Integer getSettleableShares() { return settleableShares; }
    public void setSettleableShares(Integer settleableShares) { this.settleableShares = settleableShares; }

    public Integer getUnlockDirectQty() { return unlockDirectQty; }
    public void setUnlockDirectQty(Integer unlockDirectQty) { this.unlockDirectQty = unlockDirectQty; }
    public Integer getUnlockDelayHours() { return unlockDelayHours; }
    public void setUnlockDelayHours(Integer unlockDelayHours) { this.unlockDelayHours = unlockDelayHours; }
    public Date getIncomeStartTime() { return incomeStartTime; }
    public void setIncomeStartTime(Date incomeStartTime) { this.incomeStartTime = incomeStartTime; }
    public String getActivateStatus() { return activateStatus; }
    public void setActivateStatus(String activateStatus) { this.activateStatus = activateStatus; }
    public Boolean getIncomeReady() { return incomeReady; }
    public void setIncomeReady(Boolean incomeReady) { this.incomeReady = incomeReady; }
    public Integer getActivatedQty() { return activatedQty; }
    public void setActivatedQty(Integer activatedQty) { this.activatedQty = activatedQty; }
    public Integer getIncomeReadyQty() { return incomeReadyQty; }
    public void setIncomeReadyQty(Integer incomeReadyQty) { this.incomeReadyQty = incomeReadyQty; }
    public BigDecimal getIncomeDailyRebate() { return incomeDailyRebate; }
    public void setIncomeDailyRebate(BigDecimal incomeDailyRebate) { this.incomeDailyRebate = incomeDailyRebate; }
    public Integer getUnlockDirectHave() { return unlockDirectHave; }
    public void setUnlockDirectHave(Integer unlockDirectHave) { this.unlockDirectHave = unlockDirectHave; }
    public Boolean getShowUnlock() { return showUnlock; }
    public void setShowUnlock(Boolean showUnlock) { this.showUnlock = showUnlock; }
    public Integer getUnlockNeedQty() { return unlockNeedQty; }
    public void setUnlockNeedQty(Integer unlockNeedQty) { this.unlockNeedQty = unlockNeedQty; }
    public Integer getUnlockRemainQty() { return unlockRemainQty; }
    public void setUnlockRemainQty(Integer unlockRemainQty) { this.unlockRemainQty = unlockRemainQty; }
    public String getUnlockRuleText() { return unlockRuleText; }
    public void setUnlockRuleText(String unlockRuleText) { this.unlockRuleText = unlockRuleText; }
    public Boolean getIncomeNeedsUnlock() { return incomeNeedsUnlock; }
    public void setIncomeNeedsUnlock(Boolean incomeNeedsUnlock) { this.incomeNeedsUnlock = incomeNeedsUnlock; }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Boolean getCanCancel()
    {
        return canCancel;
    }

    public void setCanCancel(Boolean canCancel)
    {
        this.canCancel = canCancel;
    }

    public boolean cancelled()
    {
        return "2".equals(status);
    }

}
