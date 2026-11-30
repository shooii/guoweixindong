package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import defpackage.g85;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImChatModel implements ImChatItem {
    private static final long serialVersionUID = 1;
    private ImMergerElem chatMerger;
    private ImQuoteElem chatQuote;
    private String email;
    private String iconUrl;
    private boolean isOnline;
    private boolean isRead;
    private String jsonText;
    private String message;
    private String name;
    private String phone;
    private Date time;
    private String translate;
    private String userId;
    private int dataType = 0;
    private int handleResult = -1;
    private int unreadCount = 0;
    private int messageType = 0;
    private long dataSize = 0;

    public ImMergerElem getChatMerger() {
        return this.chatMerger;
    }

    public ImQuoteElem getChatQuote() {
        return this.chatQuote;
    }

    public long getDataSize() {
        return this.dataSize;
    }

    public int getDataType() {
        return this.dataType;
    }

    public String getEmail() {
        return this.email;
    }

    public int getHandleResult() {
        return this.handleResult;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getJsonText() {
        return this.jsonText;
    }

    public String getMessage() {
        return this.message;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public Date getTime() {
        return this.time;
    }

    public String getTranslate() {
        return this.translate;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isOnline() {
        return this.isOnline;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public void setChatMerger(ImMergerElem imMergerElem) {
        this.chatMerger = imMergerElem;
    }

    public void setChatQuote(ImQuoteElem imQuoteElem) {
        this.chatQuote = imQuoteElem;
    }

    public void setDataSize(long j) {
        this.dataSize = j;
    }

    public void setDataType(int i) {
        this.dataType = i;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setHandleResult(int i) {
        this.handleResult = i;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setJsonText(String str) {
        this.jsonText = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnline(boolean z) {
        this.isOnline = z;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRead(boolean z) {
        this.isRead = z;
    }

    public void setTime(Date date) {
        this.time = date;
    }

    public void setTranslate(String str) {
        this.translate = str;
    }

    public void setUnreadCount(int i) {
        this.unreadCount = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImChatModel{userId='");
        sb.append(this.userId);
        sb.append("', iconUrl='");
        sb.append(this.iconUrl);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', message='");
        sb.append(this.message);
        sb.append("', translate='");
        sb.append(this.translate);
        sb.append("', time='");
        Date date = this.time;
        sb.append(date == null ? "" : g85.a.format(date));
        sb.append("', isRead=");
        sb.append(this.isRead);
        sb.append(", isOnline=");
        sb.append(this.isOnline);
        sb.append(", dataType=");
        sb.append(this.dataType);
        sb.append(", handleResult=");
        sb.append(this.handleResult);
        sb.append(", unreadCount=");
        sb.append(this.unreadCount);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", dataSize=");
        sb.append(this.dataSize);
        sb.append(", phone='");
        sb.append(this.phone);
        sb.append("', email='");
        sb.append(this.email);
        sb.append("', jsonText='");
        sb.append(this.jsonText);
        sb.append("'}");
        return sb.toString();
    }
}
