package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Stat extends ProcFile {
    public static final Parcelable$Creator<Stat> CREATOR = new Stat$a();
    private final String[] c;

    private Stat(String str) {
        super(str);
        this.c = this.a.split("\\s+");
    }

    public static Stat a(int i) {
        return new Stat(String.format(Locale.ENGLISH, "/proc/%d/stat", Integer.valueOf(i)));
    }

    public long c() {
        return Long.parseLong(this.c[15]);
    }

    public String d() {
        return this.c[1].replace("(", "").replace(")", "");
    }

    public long e() {
        return Long.parseLong(this.c[19]);
    }

    public int f() {
        return Integer.parseInt(this.c[40]);
    }

    public long g() {
        return Long.parseLong(this.c[17]);
    }

    public int h() {
        return Integer.parseInt(this.c[39]);
    }

    public long i() {
        return Long.parseLong(this.c[21]);
    }

    public char j() {
        return this.c[2].charAt(0);
    }

    public long k() {
        return Long.parseLong(this.c[14]);
    }

    public int l() {
        return Integer.parseInt(this.c[7]);
    }

    public long m() {
        return Long.parseLong(this.c[13]);
    }

    public long n() {
        return Long.parseLong(this.c[22]);
    }

    @Override // cn.jiguang.commons.bean.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringArray(this.c);
    }

    public /* synthetic */ Stat(Parcel parcel, Stat$a stat$a) {
        this(parcel);
    }

    private Stat(Parcel parcel) {
        super(parcel);
        this.c = parcel.createStringArray();
    }

    public long a() {
        return Long.parseLong(this.c[16]);
    }
}
