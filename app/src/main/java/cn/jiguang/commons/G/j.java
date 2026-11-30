package cn.jiguang.commons.G;

import android.text.TextUtils;
import cn.jiguang.commons.bean.EddystoneData;
import cn.jiguang.commons.bean.IBeaconData;
import cn.jiguang.commons.bean.Peripheral;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class j {
    private static void a(EddystoneData eddystoneData, EddystoneData eddystoneData2) {
        if (eddystoneData2.a() != -1) {
            eddystoneData.a(eddystoneData2.a());
        }
        if (!TextUtils.isEmpty(eddystoneData2.c())) {
            eddystoneData.a(eddystoneData2.c());
        }
        if (!eddystoneData2.e().isEmpty()) {
            eddystoneData.a(eddystoneData2.e());
        }
        if (!TextUtils.isEmpty(eddystoneData2.i())) {
            eddystoneData.c(eddystoneData2.i());
        }
        if (!eddystoneData2.j().isEmpty()) {
            eddystoneData.d(eddystoneData2.j());
        }
        if (eddystoneData2.l() != 0) {
            eddystoneData.g(eddystoneData2.l());
        }
        if (eddystoneData2.k() != 0) {
            eddystoneData.f(eddystoneData2.k());
        }
        if (eddystoneData2.g() != 0) {
            eddystoneData.d(eddystoneData2.g());
        }
        if (eddystoneData2.h() != 0) {
            eddystoneData.e(eddystoneData2.h());
        }
        if (eddystoneData2.d() != 0) {
            eddystoneData.c(eddystoneData2.d());
        }
        List listF = eddystoneData2.f();
        if (listF != null && !listF.isEmpty()) {
            eddystoneData.c(listF);
        }
        List listJ = eddystoneData2.j();
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        eddystoneData.d(listJ);
    }

    private static void c(Peripheral peripheral, Peripheral peripheral2) {
        if (peripheral2.i() > 0) {
            peripheral.e(peripheral2.i());
        }
        if (peripheral2.d() > 0) {
            peripheral.c(peripheral2.d());
        }
        if (peripheral2.g() != null && !peripheral2.g().isEmpty()) {
            peripheral.d(peripheral2.g());
        }
        if (peripheral2.c() != 0) {
            peripheral.a(peripheral2.c());
        }
        if (Math.abs(peripheral2.h()) < Math.abs(peripheral.h())) {
            peripheral.d(peripheral2.h());
        }
    }

    private static void d(Peripheral peripheral, Peripheral peripheral2) {
        if (peripheral2.e() != null) {
            EddystoneData eddystoneDataE = peripheral.e();
            EddystoneData eddystoneDataE2 = peripheral2.e();
            if (eddystoneDataE == null) {
                peripheral.a(eddystoneDataE2);
            } else {
                a(eddystoneDataE, eddystoneDataE2);
            }
        }
    }

    private static void e(Peripheral peripheral, Peripheral peripheral2) {
        if (peripheral2.f() != null) {
            IBeaconData iBeaconDataF = peripheral.f();
            IBeaconData iBeaconDataF2 = peripheral2.f();
            if (iBeaconDataF == null) {
                peripheral.a(iBeaconDataF2);
            } else {
                a(iBeaconDataF, iBeaconDataF2);
            }
        }
    }

    private static void f(Peripheral peripheral, Peripheral peripheral2) {
        if (peripheral2.j() == null || peripheral2.j().isEmpty()) {
            return;
        }
        for (String str : peripheral2.j()) {
            if (!peripheral.j().contains(str)) {
                peripheral.a(str);
            }
        }
    }

    private static void a(IBeaconData iBeaconData, IBeaconData iBeaconData2) {
        if (!TextUtils.isEmpty(iBeaconData2.e())) {
            iBeaconData.a(iBeaconData2.e());
        }
        if (iBeaconData2.a() != 0) {
            iBeaconData.a(iBeaconData2.a());
        }
        if (iBeaconData2.d() != 0) {
            iBeaconData.d(iBeaconData2.d());
        }
        if (iBeaconData2.c() != 0) {
            iBeaconData.c(iBeaconData2.c());
        }
    }

    public static void a(Peripheral peripheral, Peripheral peripheral2) {
        if (peripheral == null || peripheral2 == null) {
            cn.jiguang.commons.w.a.f("PeripheralMerger", "mergePeripheralInfo: target or source is null");
            return;
        }
        cn.jiguang.commons.w.a.a("PeripheralMerger", String.format("merging device info: address=%s, target_type=%d, source_type=%d", peripheral.a(), Integer.valueOf(peripheral.i()), Integer.valueOf(peripheral2.i())));
        c(peripheral, peripheral2);
        f(peripheral, peripheral2);
        d(peripheral, peripheral2);
        e(peripheral, peripheral2);
    }
}
