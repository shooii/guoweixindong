package com.tencent.liteav.videobase.utils;

import android.content.Intent;
import com.tencent.liteav.base.util.LiteavLog;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class d {
    private static final com.tencent.liteav.base.b.a a = new com.tencent.liteav.base.b.a(1000);

    private static synchronized void a(String str) {
        if (a.a()) {
            LiteavLog.e("MemoryAllocator", "allocate buffer failed with oom error, msg:".concat(String.valueOf(str)));
            c.a().a(new Intent("com.tencent.liteav.video.action.OUT_OF_MEMORY"));
        }
    }

    public static ByteBuffer b(int i) {
        try {
            return ByteBuffer.allocateDirect(i);
        } catch (OutOfMemoryError e) {
            a(e.getMessage());
            return null;
        }
    }

    public static byte[] a(int i) {
        try {
            return new byte[i];
        } catch (OutOfMemoryError e) {
            a(e.getMessage());
            return null;
        }
    }
}
