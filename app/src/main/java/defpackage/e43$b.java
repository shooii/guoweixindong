package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum e43$b {
    UNKNOWN_MOBILE_SUBTYPE(0),
    GPRS(1),
    EDGE(2),
    UMTS(3),
    CDMA(4),
    EVDO_0(5),
    EVDO_A(6),
    RTT(7),
    HSDPA(8),
    HSUPA(9),
    HSPA(10),
    IDEN(11),
    EVDO_B(12),
    LTE(13),
    EHRPD(14),
    HSPAP(15),
    GSM(16),
    TD_SCDMA(17),
    IWLAN(18),
    LTE_CA(19),
    COMBINED(100);

    private static final SparseArray<e43$b> valueMap;
    private final int value;

    static {
        e43$b e43_b = UNKNOWN_MOBILE_SUBTYPE;
        e43$b e43_b2 = GPRS;
        e43$b e43_b3 = EDGE;
        e43$b e43_b4 = UMTS;
        e43$b e43_b5 = CDMA;
        e43$b e43_b6 = EVDO_0;
        e43$b e43_b7 = EVDO_A;
        e43$b e43_b8 = RTT;
        e43$b e43_b9 = HSDPA;
        e43$b e43_b10 = HSUPA;
        e43$b e43_b11 = HSPA;
        e43$b e43_b12 = IDEN;
        e43$b e43_b13 = EVDO_B;
        e43$b e43_b14 = LTE;
        e43$b e43_b15 = EHRPD;
        e43$b e43_b16 = HSPAP;
        e43$b e43_b17 = GSM;
        e43$b e43_b18 = TD_SCDMA;
        e43$b e43_b19 = IWLAN;
        e43$b e43_b20 = LTE_CA;
        SparseArray<e43$b> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, e43_b);
        sparseArray.put(1, e43_b2);
        sparseArray.put(2, e43_b3);
        sparseArray.put(3, e43_b4);
        sparseArray.put(4, e43_b5);
        sparseArray.put(5, e43_b6);
        sparseArray.put(6, e43_b7);
        sparseArray.put(7, e43_b8);
        sparseArray.put(8, e43_b9);
        sparseArray.put(9, e43_b10);
        sparseArray.put(10, e43_b11);
        sparseArray.put(11, e43_b12);
        sparseArray.put(12, e43_b13);
        sparseArray.put(13, e43_b14);
        sparseArray.put(14, e43_b15);
        sparseArray.put(15, e43_b16);
        sparseArray.put(16, e43_b17);
        sparseArray.put(17, e43_b18);
        sparseArray.put(18, e43_b19);
        sparseArray.put(19, e43_b20);
    }

    e43$b(int i) {
        this.value = i;
    }

    public static e43$b forNumber(int i) {
        return valueMap.get(i);
    }

    public int getValue() {
        return this.value;
    }
}
