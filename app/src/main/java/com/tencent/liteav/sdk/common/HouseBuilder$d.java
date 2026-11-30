package com.tencent.liteav.sdk.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum HouseBuilder$d {
    OK(0),
    ERROR_JSON_FORMAT(-1),
    ERROR_SIGNATURE(-2),
    ERROR_DECODE(-3),
    ERROR_PACKAGE(-4),
    ERROR_FEATURE(-5),
    ERROR_INNER_NOT_EXIST(-6),
    ERROR_LOCAL_NOT_EXIST(-7),
    ERROR_CONTENT_EMPTY(-8),
    ERROR_WRITE_HOUSE(-9),
    ERROR_WRITE_PITU_HOUSE(-10),
    ERROR_EXPIRED(-11),
    ERROR_DOWNLOAD(-12),
    ERROR_NO_AUTHORIZATION(-13),
    ERROR_UNKNOWN(-14);

    int value;

    HouseBuilder$d(int i) {
        this.value = i;
    }
}
