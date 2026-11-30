package cn.jiguang.n;

import android.content.Intent;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public String a;
    public String b;
    public int c;
    public String d;
    public Intent e;
    public Intent f;
    public String h;
    public String i;
    public int j;
    public String l;
    public int g = 0;
    public int k = 0;

    public c(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            String str = this.a;
            String str2 = ((c) obj).a;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "JWakeTargetInfo{packageName='" + this.a + "', serviceName='" + this.b + "', targetVersion=" + this.c + ", providerAuthority='" + this.d + "', activityIntent=" + this.e + ", activityIntentBackup=" + this.f + ", wakeType=" + this.g + ", authenType=" + this.h + ", instrumentationName=" + this.i + ", cmd=" + this.j + ", delaySecTime=" + this.k + ", uExtra=" + this.l + '}';
    }

    public c() {
    }
}
