package com.huawei.hms.utils;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HMSPackageManager$PackagePriorityInfo implements Comparable<HMSPackageManager$PackagePriorityInfo> {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private Long f;

    public HMSPackageManager$PackagePriorityInfo(String str, String str2, String str3, String str4, String str5, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = Long.valueOf(j);
    }

    public static /* synthetic */ String a(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return hMSPackageManager$PackagePriorityInfo.a;
    }

    public static /* synthetic */ String b(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return hMSPackageManager$PackagePriorityInfo.b;
    }

    public static /* synthetic */ String c(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return hMSPackageManager$PackagePriorityInfo.c;
    }

    public static /* synthetic */ String d(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return hMSPackageManager$PackagePriorityInfo.d;
    }

    public static /* synthetic */ Long e(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return hMSPackageManager$PackagePriorityInfo.f;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return TextUtils.equals(this.e, hMSPackageManager$PackagePriorityInfo.e) ? this.f.compareTo(hMSPackageManager$PackagePriorityInfo.f) : this.e.compareTo(hMSPackageManager$PackagePriorityInfo.e);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(HMSPackageManager$PackagePriorityInfo hMSPackageManager$PackagePriorityInfo) {
        return compareTo2(hMSPackageManager$PackagePriorityInfo);
    }
}
