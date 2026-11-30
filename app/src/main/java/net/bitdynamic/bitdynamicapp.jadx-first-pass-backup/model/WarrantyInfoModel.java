package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WarrantyInfoModel {
    private String id;
    private String orderNo;
    private String productModelName;
    private String remark;
    private int status;
    private String submitTime;
    private String warrantyExpiryDate;

    public String getId() {
        return this.id;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public String getProductModelName() {
        return this.productModelName;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getStatus() {
        return this.status;
    }

    public String getSubmitTime() {
        return this.submitTime;
    }

    public String getWarrantyExpiryDate() {
        return this.warrantyExpiryDate;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setOrderNo(String str) {
        this.orderNo = str;
    }

    public void setProductModelName(String str) {
        this.productModelName = str;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setSubmitTime(String str) {
        this.submitTime = str;
    }

    public void setWarrantyExpiryDate(String str) {
        this.warrantyExpiryDate = str;
    }

    public String toString() {
        return "WarrantyInfoModel{id='" + this.id + "', orderNo='" + this.orderNo + "', status=" + this.status + ", productModelName='" + this.productModelName + "', submitTime='" + this.submitTime + "', warrantyExpiryDate='" + this.warrantyExpiryDate + "', remark='" + this.remark + "'}";
    }
}
