package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DialRecentModel implements Serializable {
    private static final long serialVersionUID = 1;
    public int id;
    public String phone;
    private long recordTime;

    public int getId() {
        return this.id;
    }

    public String getPhone() {
        return this.phone;
    }

    public long getRecordTime() {
        return this.recordTime;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRecordTime(long j) {
        this.recordTime = j;
    }

    public String toString() {
        return "DialRecentModel{id=" + this.id + ", phone='" + this.phone + "', recordTime=" + this.recordTime + '}';
    }
}
