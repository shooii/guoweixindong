package com.tencent.liteav.base.http;

import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum HttpClientAndroid$d {
    DEFAULT(0),
    WIFI(1),
    CELLULAR(2);

    int nativeValue;

    HttpClientAndroid$d(int i) {
        this.nativeValue = i;
    }

    public static HttpClientAndroid$d a(int i) {
        for (HttpClientAndroid$d httpClientAndroid$d : values()) {
            if (httpClientAndroid$d.nativeValue == i) {
                return httpClientAndroid$d;
            }
        }
        LiteavLog.i("HttpClientAndroid", "Invalid value:".concat(String.valueOf(i)));
        return DEFAULT;
    }
}
