package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageInfoModel implements MessageItem {
    private String batchId;
    private String content;
    private String createTime;
    private String intro;
    private String linkAddress;
    private String linkType;
    private String messageType;
    private String status;
    private String title;

    public String getBatchId() {
        return this.batchId;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getIntro() {
        return this.intro;
    }

    public String getLinkAddress() {
        return this.linkAddress;
    }

    public String getLinkType() {
        return this.linkType;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public void setBatchId(String str) {
        this.batchId = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public void setLinkAddress(String str) {
        this.linkAddress = str;
    }

    public void setLinkType(String str) {
        this.linkType = str;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "MessageInfoModel{messageType='" + this.messageType + "', title='" + this.title + "', intro='" + this.intro + "', linkType='" + this.linkType + "', linkAddress='" + this.linkAddress + "', content='" + this.content + "', status='" + this.status + "', batchId='" + this.batchId + "', createTime='" + this.createTime + "'}";
    }
}
