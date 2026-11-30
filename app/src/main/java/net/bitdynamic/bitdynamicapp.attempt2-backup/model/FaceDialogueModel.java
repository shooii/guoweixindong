package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceDialogueModel implements Serializable {
    private static final long serialVersionUID = 1;
    private int id;
    private int mode;
    private String originText;
    private long recordTime;
    private int side;
    private String translateText;

    public int getId() {
        return this.id;
    }

    public int getMode() {
        return this.mode;
    }

    public String getOriginText() {
        return this.originText;
    }

    public long getRecordTime() {
        return this.recordTime;
    }

    public int getSide() {
        return this.side;
    }

    public String getTranslateText() {
        return this.translateText;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public void setOriginText(String str) {
        this.originText = str;
    }

    public void setRecordTime(long j) {
        this.recordTime = j;
    }

    public void setSide(int i) {
        this.side = i;
    }

    public void setTranslateText(String str) {
        this.translateText = str;
    }

    public String toString() {
        return "FaceDialogueModel{id=" + this.id + ", mode=" + this.mode + ", side=" + this.side + ", originText='" + this.originText + "', translateText='" + this.translateText + "', recordTime=" + this.recordTime + '}';
    }
}
