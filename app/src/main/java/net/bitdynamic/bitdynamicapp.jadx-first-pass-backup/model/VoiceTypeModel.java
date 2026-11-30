package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VoiceTypeModel implements Serializable {
    private List<VoiceTypeModel> childrens;
    private String createByName;
    private String updateByName;
    private String voiceTypeId;
    private String voiceTypeName;
    private String voiceTypePid;
    private String voiceTypeRemark;
    private String voiceTypeStatus;

    public List<VoiceTypeModel> getChildrens() {
        return this.childrens;
    }

    public String getCreateByName() {
        return this.createByName;
    }

    public String getUpdateByName() {
        return this.updateByName;
    }

    public String getVoiceTypeId() {
        return this.voiceTypeId;
    }

    public String getVoiceTypeName() {
        return this.voiceTypeName;
    }

    public String getVoiceTypePid() {
        return this.voiceTypePid;
    }

    public String getVoiceTypeRemark() {
        return this.voiceTypeRemark;
    }

    public String getVoiceTypeStatus() {
        return this.voiceTypeStatus;
    }

    public void setChildrens(List<VoiceTypeModel> list) {
        this.childrens = list;
    }

    public void setCreateByName(String str) {
        this.createByName = str;
    }

    public void setUpdateByName(String str) {
        this.updateByName = str;
    }

    public void setVoiceTypeId(String str) {
        this.voiceTypeId = str;
    }

    public void setVoiceTypeName(String str) {
        this.voiceTypeName = str;
    }

    public void setVoiceTypePid(String str) {
        this.voiceTypePid = str;
    }

    public void setVoiceTypeRemark(String str) {
        this.voiceTypeRemark = str;
    }

    public void setVoiceTypeStatus(String str) {
        this.voiceTypeStatus = str;
    }

    public String toString() {
        return "VoiceTypeModel{voiceTypeId='" + this.voiceTypeId + "', voiceTypePid='" + this.voiceTypePid + "', voiceTypeName='" + this.voiceTypeName + "', voiceTypeStatus='" + this.voiceTypeStatus + "', voiceTypeRemark='" + this.voiceTypeRemark + "', createByName='" + this.createByName + "', updateByName='" + this.updateByName + "'}";
    }
}
