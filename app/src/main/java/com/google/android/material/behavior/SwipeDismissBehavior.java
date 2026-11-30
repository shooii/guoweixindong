package com.google.android.material.behavior;

import android.view.View;
import defpackage.ab5$a;
import defpackage.vk0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SwipeDismissBehavior<V extends View> extends vk0 {
    public float a = 0.0f;
    public int b = 2;
    public float c = 0.5f;
    public float d = 0.0f;
    public float e = 0.5f;
    public final ab5$a f = new SwipeDismissBehavior$a(this);

    public static float a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    public void b(float f) {
        this.e = a(0.0f, f, 1.0f);
    }

    public void c(float f) {
        this.d = a(0.0f, f, 1.0f);
    }

    public void d(int i) {
        this.b = i;
    }
}
