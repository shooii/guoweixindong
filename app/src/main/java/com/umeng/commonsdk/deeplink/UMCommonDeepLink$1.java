package com.umeng.commonsdk.deeplink;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMCommonDeepLink$1 implements Runnable {
    final /* synthetic */ UMCommonDeepLinkCallback a;
    final /* synthetic */ Map b;
    final /* synthetic */ UMCommonDeepLink c;

    public UMCommonDeepLink$1(UMCommonDeepLink uMCommonDeepLink, UMCommonDeepLinkCallback uMCommonDeepLinkCallback, Map map) {
        this.c = uMCommonDeepLink;
        this.a = uMCommonDeepLinkCallback;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.onResolveDeepLink(this.b);
        } catch (Throwable unused) {
        }
    }
}
