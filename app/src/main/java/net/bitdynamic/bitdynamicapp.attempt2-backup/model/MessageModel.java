package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageModel implements MessageItem {
    public static final String TYPE_REQUEST = "10";
    public static final String TYPE_RESPONSE = "20";
    private String contentOriginal;
    private String createTime;
    private String fileUrl;
    private String id;
    private String messageType;

    public MessageModel(String str, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.messageType = str2;
        this.contentOriginal = str3;
        this.fileUrl = str4;
        this.createTime = str5;
    }

    public String getContentOriginal() {
        return this.contentOriginal;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public String getId() {
        return this.id;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String toString() {
        return "MessageModel{id='" + this.id + "', messageType='" + this.messageType + "', contentOriginal='" + this.contentOriginal + "', fileUrl='" + this.fileUrl + "', createTime='" + this.createTime + "'}";
    }

    public MessageModel(String str, String str2, String str3, String str4) {
        this.messageType = str;
        this.contentOriginal = str2;
        this.fileUrl = str3;
        this.createTime = str4;
    }
}
