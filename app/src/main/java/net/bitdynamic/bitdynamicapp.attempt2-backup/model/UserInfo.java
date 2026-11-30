package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class UserInfo implements Serializable {
    public String accountNo;
    public String accountType;
    public int chatsNum;
    public int levelId;
    public String levelName;
    public int packageId;
    public String packageName;
    public int remainderChatsNum;
    public int remainderTranslateDuration;
    public int translateDuration;
    public int usedChatsNum;
    public int usedTranslateDuration;
    public String userID;

    public String getAccountNo() {
        return this.accountNo;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public int getChatsNum() {
        return this.chatsNum;
    }

    public int getLevelId() {
        return this.levelId;
    }

    public String getLevelName() {
        return this.levelName;
    }

    public int getPackageId() {
        return this.packageId;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getRemainderChatsNum() {
        return this.remainderChatsNum;
    }

    public int getRemainderTranslateDuration() {
        return this.remainderTranslateDuration;
    }

    public int getTranslateDuration() {
        return this.translateDuration;
    }

    public int getUsedChatsNum() {
        return this.usedChatsNum;
    }

    public int getUsedTranslateDuration() {
        return this.usedTranslateDuration;
    }

    public String getUserID() {
        return this.userID;
    }

    public void setAccountNo(String str) {
        this.accountNo = str;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setChatsNum(int i) {
        this.chatsNum = i;
    }

    public void setLevelId(int i) {
        this.levelId = i;
    }

    public void setLevelName(String str) {
        this.levelName = str;
    }

    public void setPackageId(int i) {
        this.packageId = i;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setRemainderChatsNum(int i) {
        this.remainderChatsNum = i;
    }

    public void setRemainderTranslateDuration(int i) {
        this.remainderTranslateDuration = i;
    }

    public void setTranslateDuration(int i) {
        this.translateDuration = i;
    }

    public void setUsedChatsNum(int i) {
        this.usedChatsNum = i;
    }

    public void setUsedTranslateDuration(int i) {
        this.usedTranslateDuration = i;
    }

    public void setUserID(String str) {
        this.userID = str;
    }

    public String toString() {
        return "UserInfo{userID='" + this.userID + "', accountNo='" + this.accountNo + "', accountType='" + this.accountType + "', remainderChatsNum=" + this.remainderChatsNum + ", chatsNum=" + this.chatsNum + ", usedChatsNum=" + this.usedChatsNum + ", remainderTranslateDuration=" + this.remainderTranslateDuration + ", translateDuration=" + this.translateDuration + ",usedTranslateDuration=" + this.usedTranslateDuration + ", levelId=" + this.levelId + ", levelName='" + this.levelName + "', packageId=" + this.packageId + ", packageName='" + this.packageName + "'}";
    }
}
