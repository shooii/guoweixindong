package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VoiceModel implements Serializable {
    private String voiceFileId;
    private String voiceMgrId;
    private String voiceMgrImage;
    private int voiceMgrPlayNum;
    private String voiceMgrTitle;

    public String getVoiceFileId() {
        return this.voiceFileId;
    }

    public String getVoiceMgrId() {
        return this.voiceMgrId;
    }

    public String getVoiceMgrImage() {
        return this.voiceMgrImage;
    }

    public int getVoiceMgrPlayNum() {
        return this.voiceMgrPlayNum;
    }

    public String getVoiceMgrTitle() {
        return this.voiceMgrTitle;
    }

    public boolean isValid() {
        return (this.voiceMgrId == null || this.voiceFileId == null || this.voiceMgrTitle == null || this.voiceMgrImage == null) ? false : true;
    }

    public void setVoiceFileId(String str) {
        this.voiceFileId = str;
    }

    public void setVoiceMgrId(String str) {
        this.voiceMgrId = str;
    }

    public void setVoiceMgrImage(String str) {
        this.voiceMgrImage = str;
    }

    public void setVoiceMgrPlayNum(int i) {
        this.voiceMgrPlayNum = i;
    }

    public void setVoiceMgrTitle(String str) {
        this.voiceMgrTitle = str;
    }

    public String toString() {
        return "VoiceModel{voiceMgrId='" + this.voiceMgrId + "', voiceFileId='" + this.voiceFileId + "', voiceMgrTitle='" + this.voiceMgrTitle + "', voiceMgrImage='" + this.voiceMgrImage + "', voiceMgrPlayNum=" + this.voiceMgrPlayNum + '}';
    }
}
