package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Status extends ProcFile {
    public static final Parcelable$Creator<Status> CREATOR = new Status$a();

    private Status(Parcel parcel) {
        super(parcel);
    }

    public int a() {
        try {
            return Integer.parseInt(c("Uid").split("\\s+")[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    public String c(String str) {
        for (String str2 : this.a.split("\n")) {
            if (str2.startsWith(str + ":")) {
                return str2.split(str + ":")[1].trim();
            }
        }
        return null;
    }

    public /* synthetic */ Status(Parcel parcel, Status$a status$a) {
        this(parcel);
    }

    private Status(String str) {
        super(str);
    }

    public static Status a(int i) {
        return new Status(String.format(Locale.ENGLISH, "/proc/%d/status", Integer.valueOf(i)));
    }
}
