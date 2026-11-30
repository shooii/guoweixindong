package com.tencent.liteav.videobase.utils;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c$b {
    final IntentFilter a;
    final BroadcastReceiver b;
    boolean c;
    boolean d;

    public final String toString() {
        StringBuilder sb = new StringBuilder(bc.d);
        sb.append("Receiver{");
        sb.append(this.b);
        sb.append(" filter=");
        sb.append(this.a);
        if (this.d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
