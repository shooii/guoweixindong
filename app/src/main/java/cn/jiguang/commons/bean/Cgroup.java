package cn.jiguang.commons.bean;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Cgroup extends ProcFile {
    public static final Parcelable$Creator<Cgroup> CREATOR = new Cgroup$a();
    public final ArrayList c;

    private Cgroup(String str) {
        super(str);
        String[] strArrSplit = this.a.split("\n");
        this.c = new ArrayList();
        for (String str2 : strArrSplit) {
            try {
                this.c.add(new ControlGroup(str2));
            } catch (Exception unused) {
            }
        }
    }

    public static Cgroup a(int i) {
        return new Cgroup(String.format(Locale.ENGLISH, "/proc/%d/cgroup", Integer.valueOf(i)));
    }

    public ControlGroup c(String str) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ControlGroup controlGroup = (ControlGroup) obj;
            for (String str2 : controlGroup.c.split(",")) {
                if (str2.equals(str)) {
                    return controlGroup;
                }
            }
        }
        return null;
    }

    @Override // cn.jiguang.commons.bean.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.c);
    }

    public /* synthetic */ Cgroup(Parcel parcel, Cgroup$a cgroup$a) {
        this(parcel);
    }

    private Cgroup(Parcel parcel) {
        super(parcel);
        this.c = parcel.createTypedArrayList(ControlGroup.CREATOR);
    }
}
