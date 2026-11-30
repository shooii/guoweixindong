package com.iflytek.sparkchain.core.raasr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RAASR$RaAsrResult {
    private String OstSid;
    private String OstTaskId;
    private String OstTaskStatus;
    private String OstTaskType;
    private int code;
    private long expireTime;
    private String orderId;
    private String orderResult;
    private long originalDuration;
    private long realDuration;
    private int status;
    private int taskEstimateTime;
    final /* synthetic */ RAASR this$0;
    private RAASR$RaAsrTransResult[] transResult;

    public RAASR$RaAsrResult(RAASR raasr) {
        this.this$0 = raasr;
    }

    public int getCode() {
        return this.code;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getOrderResult() {
        return this.orderResult;
    }

    public long getOriginalDuration() {
        return this.originalDuration;
    }

    public String getOstSid() {
        return this.OstSid;
    }

    public String getOstTaskId() {
        return this.OstTaskId;
    }

    public String getOstTaskStatus() {
        return this.OstTaskStatus;
    }

    public String getOstTaskType() {
        return this.OstTaskType;
    }

    public long getRealDuration() {
        return this.realDuration;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTaskEstimateTime() {
        return this.taskEstimateTime;
    }

    public RAASR$RaAsrTransResult[] getTransResult() {
        return this.transResult;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setOrderResult(String str) {
        this.orderResult = str;
    }

    public void setOriginalDuration(long j) {
        this.originalDuration = j;
    }

    public void setOstSid(String str) {
        this.OstSid = str;
    }

    public void setOstTaskId(String str) {
        this.OstTaskId = str;
    }

    public void setOstTaskStatus(String str) {
        this.OstTaskStatus = str;
    }

    public void setOstTaskType(String str) {
        this.OstTaskType = str;
    }

    public void setRealDuration(long j) {
        this.realDuration = j;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTaskEstimateTime(int i) {
        this.taskEstimateTime = i;
    }

    public void setTransResult(RAASR$RaAsrTransResult[] rAASR$RaAsrTransResultArr) {
        this.transResult = rAASR$RaAsrTransResultArr;
    }
}
