package com.iflytek.sparkchain.core.chain.qa;

import com.iflytek.sparkchain.core.Const;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum a implements Const {
    UNKNOWN_TYPE(-1),
    REFINE(2);

    private final int a;

    a(int i) {
        this.a = i;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.a;
    }
}
