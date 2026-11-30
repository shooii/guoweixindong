package com.tencent.liteav.videobase.utils;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a {
    public final LinkedList<Runnable> a = new LinkedList<>();

    public final void a() {
        LinkedList linkedList;
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    linkedList = null;
                } else {
                    linkedList = new LinkedList(this.a);
                    this.a.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        while (linkedList != null && !linkedList.isEmpty()) {
            ((Runnable) linkedList.removeFirst()).run();
        }
    }
}
