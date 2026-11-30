package com.tencent.liteav.sdk.common;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.SoLoader;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::house")
public class HouseBuilder {
    private HouseBuilder$b mHouseBuilderListener;

    static {
        SoLoader.loadAllLibraries();
    }

    public static HouseBuilder getInstance() {
        return HouseBuilder$e.a;
    }

    private static native String nativeGetAppId();

    private static native String nativeGetHouse(int i);

    private static native String nativeGetKey(int i);

    private static native void nativeSetClient(HouseBuilder houseBuilder);

    private static native boolean nativeSetHouse(int i, String str, String str2);

    private static native int nativeValid(int i);

    public void OnResult(int i, String str) {
        HouseBuilder$b houseBuilder$b = this.mHouseBuilderListener;
        if (houseBuilder$b != null) {
            houseBuilder$b.a(i, str);
        }
    }

    public String getAppId() {
        return nativeGetAppId();
    }

    public String getHouse(HouseBuilder$c houseBuilder$c) {
        return nativeGetHouse(houseBuilder$c.ordinal());
    }

    public String getKey(HouseBuilder$c houseBuilder$c) {
        return nativeGetKey(houseBuilder$c.ordinal());
    }

    public boolean setHouse(HouseBuilder$c houseBuilder$c, String str, String str2) {
        return nativeSetHouse(houseBuilder$c.ordinal(), str, str2);
    }

    public void setListener(HouseBuilder$b houseBuilder$b) {
        this.mHouseBuilderListener = houseBuilder$b;
        if (houseBuilder$b != null) {
            nativeSetClient(this);
        }
    }

    public HouseBuilder$d valid(HouseBuilder$a houseBuilder$a) {
        int iNativeValid = nativeValid(houseBuilder$a.value);
        for (HouseBuilder$d houseBuilder$d : HouseBuilder$d.values()) {
            if (houseBuilder$d.value == iNativeValid) {
                return houseBuilder$d;
            }
        }
        return HouseBuilder$d.ERROR_UNKNOWN;
    }
}
