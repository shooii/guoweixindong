package com.tencent.liteav.trtc;

import com.tencent.trtc.TXChorusMusicPlayer$TXChorusMusicTrack;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class TXChorusMusicPlayerImpl$1 {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[TXChorusMusicPlayer$TXChorusMusicTrack.values().length];
        b = iArr;
        try {
            iArr[TXChorusMusicPlayer$TXChorusMusicTrack.TXChorusAccompaniment.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[TXChorusMusicPlayer$TXChorusMusicTrack.TXChorusOriginalSong.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[TXChorusMusicPlayer$TXChorusRole.values().length];
        a = iArr2;
        try {
            iArr2[TXChorusMusicPlayer$TXChorusRole.TXChorusRoleLeadSinger.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[TXChorusMusicPlayer$TXChorusRole.TXChorusRoleBackSinger.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[TXChorusMusicPlayer$TXChorusRole.TXChorusRoleAnchor.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[TXChorusMusicPlayer$TXChorusRole.TXChorusRoleAudience.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
