package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AudioHistoryModel implements Serializable {
    private static final long serialVersionUID = 1;
    private int duration;
    private String fileName;
    private int id;
    private long recordTime;

    public AudioHistoryModel(String str, long j, int i) {
        this.fileName = str;
        this.recordTime = j;
        this.duration = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getId() {
        return this.id;
    }

    public long getRecordTime() {
        return this.recordTime;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setRecordTime(long j) {
        this.recordTime = j;
    }

    public String toString() {
        return "AudioHistoryModel{id=" + this.id + ", fileName='" + this.fileName + "', recordTime=" + this.recordTime + ", duration=" + this.duration + '}';
    }

    public AudioHistoryModel() {
    }
}
