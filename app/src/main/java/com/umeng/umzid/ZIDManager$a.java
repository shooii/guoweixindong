package com.umeng.umzid;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ZIDManager$a implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ IZIDCompletionCallback b;
    public final /* synthetic */ ZIDManager c;

    public ZIDManager$a(ZIDManager zIDManager, Context context, IZIDCompletionCallback iZIDCompletionCallback) {
        this.c = zIDManager;
        this.a = context;
        this.b = iZIDCompletionCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA = ZIDManager.a(this.c, this.a);
        boolean zIsEmpty = TextUtils.isEmpty(strA);
        IZIDCompletionCallback iZIDCompletionCallback = this.b;
        if (zIsEmpty) {
            if (iZIDCompletionCallback != null) {
                iZIDCompletionCallback.onFailure("1002", "获取zid失败");
            }
        } else if (iZIDCompletionCallback != null) {
            iZIDCompletionCallback.onSuccess(strA);
        }
    }
}
