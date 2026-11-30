package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class JSON$1 {
    static final /* synthetic */ int[] $SwitchMap$com$alibaba$fastjson$parser$Feature;

    static {
        int[] iArr = new int[Feature.values().length];
        $SwitchMap$com$alibaba$fastjson$parser$Feature = iArr;
        try {
            iArr[Feature.SupportArrayToBean.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$com$alibaba$fastjson$parser$Feature[Feature.SupportAutoType.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$com$alibaba$fastjson$parser$Feature[Feature.ErrorOnEnumNotMatch.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$com$alibaba$fastjson$parser$Feature[Feature.SupportNonPublicField.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
