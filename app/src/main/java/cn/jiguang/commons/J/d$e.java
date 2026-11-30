package cn.jiguang.commons.J;

import android.net.wifi.ScanResult;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$e implements Comparator {
    final /* synthetic */ d a;

    private d$e(d dVar) {
        this.a = dVar;
    }

    public int a(ScanResult scanResult, ScanResult scanResult2) {
        return scanResult2.level - scanResult.level;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(Object obj, Object obj2) {
        return a((ScanResult) obj, (ScanResult) obj2);
    }

    public /* synthetic */ d$e(d dVar, d$a d_a) {
        this(dVar);
    }
}
