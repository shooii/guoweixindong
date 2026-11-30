package com.amap.api.mapcore2d;

import android.content.Context;
import com.amap.api.maps2d.AMap$OnCacheRemoveListener;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$b implements Runnable {
    final /* synthetic */ b a;
    private Context b;
    private AMap$OnCacheRemoveListener c;

    public b$b(b bVar, Context context, AMap$OnCacheRemoveListener aMap$OnCacheRemoveListener) {
        this.a = bVar;
        this.b = context;
        this.c = aMap$OnCacheRemoveListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                cm.a(new File(cm.b(this.b)));
                AMap$OnCacheRemoveListener aMap$OnCacheRemoveListener = this.c;
                if (aMap$OnCacheRemoveListener != null) {
                    aMap$OnCacheRemoveListener.onRemoveCacheFinish(true);
                }
            } catch (Throwable th) {
                try {
                    Cdo.c(th, "AMapDelegateImpGLSurfaceView", "RemoveCacheRunnable");
                    AMap$OnCacheRemoveListener aMap$OnCacheRemoveListener2 = this.c;
                    if (aMap$OnCacheRemoveListener2 != null) {
                        aMap$OnCacheRemoveListener2.onRemoveCacheFinish(false);
                    }
                } catch (Throwable th2) {
                    try {
                        AMap$OnCacheRemoveListener aMap$OnCacheRemoveListener3 = this.c;
                        if (aMap$OnCacheRemoveListener3 != null) {
                            aMap$OnCacheRemoveListener3.onRemoveCacheFinish(true);
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }
}
