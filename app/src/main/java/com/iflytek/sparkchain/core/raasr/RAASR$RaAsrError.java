package com.iflytek.sparkchain.core.raasr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RAASR$RaAsrError {
    private String OstSid;
    private String OstTaskId;
    private String OstTaskStatus;
    private String OstTaskType;
    private int code;
    private String errMsg;
    private int failType;
    private String orderId;
    final /* synthetic */ RAASR this$0;

    public RAASR$RaAsrError(RAASR raasr) {
        this.this$0 = raasr;
    }

    public int getCode() {
        return this.code;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getFailType() {
        return this.failType;
    }

    public String getOrderId() {
        return this.orderId;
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

    public void setCode(int i) {
        this.code = i;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setFailType(int i) {
        this.failType = i;
    }

    public void setOrderId(String str) {
        this.orderId = str;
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
}
