package com.iflytek.sparkchain.core.media.player;

import com.iflytek.sparkchain.media.PcmPlayerHelper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public class IFlyPcmPlayerManager extends PcmPlayerHelper {
    private IFlyPcmPlayerManager() {
    }

    public static IFlyPcmPlayerManager getInst() {
        return IFlyPcmPlayerManager$Holder.access$100();
    }

    public /* synthetic */ IFlyPcmPlayerManager(IFlyPcmPlayerManager$1 iFlyPcmPlayerManager$1) {
        this();
    }
}
