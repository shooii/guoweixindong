package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AndroidProcess implements Parcelable {
    public static final Parcelable$Creator<AndroidProcess> CREATOR = new AndroidProcess$a();
    public final String a;
    public final int c;

    public AndroidProcess(Parcel parcel) {
        this.a = parcel.readString();
        this.c = parcel.readInt();
    }

    private String a(int i) {
        String strTrim;
        try {
            strTrim = ProcFile.a(String.format(Locale.ENGLISH, "/proc/%d/cmdline", Integer.valueOf(i))).trim();
        } catch (IOException unused) {
            strTrim = null;
        }
        if (!TextUtils.isEmpty(strTrim)) {
            return strTrim;
        }
        try {
            return Stat.a(i).d();
        } catch (Exception unused2) {
            sk5.a(String.format(Locale.ENGLISH, "Error reading /proc/%d/stat", Integer.valueOf(i)));
            return null;
        }
    }

    public int c() {
        return Integer.parseInt(a("oom_adj"));
    }

    public int d() {
        return Integer.parseInt(a("oom_score"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return Integer.parseInt(a("oom_score_adj"));
    }

    public Stat f() {
        return Stat.a(this.c);
    }

    public Status g() {
        return Status.a(this.c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.c);
    }

    public AndroidProcess(int i) {
        this.c = i;
        this.a = a(i);
    }

    public Cgroup a() {
        return Cgroup.a(this.c);
    }

    public String a(String str) {
        return ProcFile.a(String.format(Locale.ENGLISH, "/proc/%d/%s", Integer.valueOf(this.c), str));
    }
}
