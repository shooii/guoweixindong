package com.alibaba.fastjson.serializer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Labels {
    public static LabelFilter excludes(String... strArr) {
        return new Labels$DefaultLabelFilter(null, strArr);
    }

    public static LabelFilter includes(String... strArr) {
        return new Labels$DefaultLabelFilter(strArr, null);
    }
}
