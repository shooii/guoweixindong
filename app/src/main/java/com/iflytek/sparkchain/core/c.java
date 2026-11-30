package com.iflytek.sparkchain.core;

import defpackage.xm5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum c implements Const {
    TEXT(0),
    AUDIO(1),
    IMAGE(2),
    VIDEO(3),
    PER(4),
    OTHER(-1);

    private final int a;

    c(int i) {
        this.a = i;
    }

    public static c a(int i) {
        c cVar = TEXT;
        if (i == cVar.a) {
            return cVar;
        }
        c cVar2 = AUDIO;
        if (i == cVar2.a) {
            return cVar2;
        }
        c cVar3 = IMAGE;
        if (i == cVar3.a) {
            return cVar3;
        }
        c cVar4 = VIDEO;
        if (i == cVar4.a) {
            return cVar4;
        }
        c cVar5 = PER;
        if (i == cVar5.a) {
            return cVar5;
        }
        c cVar6 = OTHER;
        if (i == cVar6.a) {
            return cVar6;
        }
        xm5.a("type not supported");
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.a;
    }
}
