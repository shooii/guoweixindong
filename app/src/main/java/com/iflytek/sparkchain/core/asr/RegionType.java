package com.iflytek.sparkchain.core.asr;

import com.iflytek.sparkchain.core.Const;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum RegionType implements Const {
    DEFAULT_TYPE(0),
    SG_TYPE(1),
    EU_TYPE(2),
    CN_LLM_TYPE(3),
    MSFT_TYPE(4);

    private final int value;

    RegionType(int i) {
        this.value = i;
    }

    public static RegionType valueOf(int i) {
        for (RegionType regionType : values()) {
            if (regionType.value == i) {
                return regionType;
            }
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
