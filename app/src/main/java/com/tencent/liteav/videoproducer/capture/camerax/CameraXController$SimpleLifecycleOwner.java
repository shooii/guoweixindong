package com.tencent.liteav.videoproducer.capture.camerax;

import androidx.lifecycle.g;
import androidx.lifecycle.g$b;
import androidx.lifecycle.j;
import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CameraXController$SimpleLifecycleOwner implements uk2 {
    private final j mRegistry;

    public CameraXController$SimpleLifecycleOwner() {
        j jVar = new j(this);
        this.mRegistry = jVar;
        jVar.m(g$b.CREATED);
    }

    public void destroy() {
        this.mRegistry.m(g$b.DESTROYED);
    }

    @Override // defpackage.uk2
    public g getLifecycle() {
        return this.mRegistry;
    }

    public void start() {
        this.mRegistry.m(g$b.STARTED);
    }
}
