package com.huawei.hms.framework.common;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AssetsUtil$1 implements Callable<String[]> {
    final /* synthetic */ Context val$context;
    final /* synthetic */ String val$path;

    public AssetsUtil$1(Context context, String str) {
        this.val$context = context;
        this.val$path = str;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public String[] call2() throws Exception {
        return this.val$context.getAssets().list(this.val$path);
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ String[] call() throws Exception {
        return call2();
    }
}
