package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum e43$c {
    MOBILE(0),
    WIFI(1),
    MOBILE_MMS(2),
    MOBILE_SUPL(3),
    MOBILE_DUN(4),
    MOBILE_HIPRI(5),
    WIMAX(6),
    BLUETOOTH(7),
    DUMMY(8),
    ETHERNET(9),
    MOBILE_FOTA(10),
    MOBILE_IMS(11),
    MOBILE_CBS(12),
    WIFI_P2P(13),
    MOBILE_IA(14),
    MOBILE_EMERGENCY(15),
    PROXY(16),
    VPN(17),
    NONE(-1);

    private static final SparseArray<e43$c> valueMap;
    private final int value;

    static {
        e43$c e43_c = MOBILE;
        e43$c e43_c2 = WIFI;
        e43$c e43_c3 = MOBILE_MMS;
        e43$c e43_c4 = MOBILE_SUPL;
        e43$c e43_c5 = MOBILE_DUN;
        e43$c e43_c6 = MOBILE_HIPRI;
        e43$c e43_c7 = WIMAX;
        e43$c e43_c8 = BLUETOOTH;
        e43$c e43_c9 = DUMMY;
        e43$c e43_c10 = ETHERNET;
        e43$c e43_c11 = MOBILE_FOTA;
        e43$c e43_c12 = MOBILE_IMS;
        e43$c e43_c13 = MOBILE_CBS;
        e43$c e43_c14 = WIFI_P2P;
        e43$c e43_c15 = MOBILE_IA;
        e43$c e43_c16 = MOBILE_EMERGENCY;
        e43$c e43_c17 = PROXY;
        e43$c e43_c18 = VPN;
        e43$c e43_c19 = NONE;
        SparseArray<e43$c> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, e43_c);
        sparseArray.put(1, e43_c2);
        sparseArray.put(2, e43_c3);
        sparseArray.put(3, e43_c4);
        sparseArray.put(4, e43_c5);
        sparseArray.put(5, e43_c6);
        sparseArray.put(6, e43_c7);
        sparseArray.put(7, e43_c8);
        sparseArray.put(8, e43_c9);
        sparseArray.put(9, e43_c10);
        sparseArray.put(10, e43_c11);
        sparseArray.put(11, e43_c12);
        sparseArray.put(12, e43_c13);
        sparseArray.put(13, e43_c14);
        sparseArray.put(14, e43_c15);
        sparseArray.put(15, e43_c16);
        sparseArray.put(16, e43_c17);
        sparseArray.put(17, e43_c18);
        sparseArray.put(-1, e43_c19);
    }

    e43$c(int i) {
        this.value = i;
    }

    public static e43$c forNumber(int i) {
        return valueMap.get(i);
    }

    public int getValue() {
        return this.value;
    }
}
