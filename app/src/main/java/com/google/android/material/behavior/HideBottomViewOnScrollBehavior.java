package com.google.android.material.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import defpackage.i04;
import defpackage.vk0;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends vk0 {
    public static final int e = i04.t;
    public static final int f = i04.u;
    public static final int g = i04.v;
    public final LinkedHashSet a;
    public int b;
    public int c;
    public int d;

    public HideBottomViewOnScrollBehavior() {
        this.a = new LinkedHashSet();
        this.b = 0;
        this.c = 2;
        this.d = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new LinkedHashSet();
        this.b = 0;
        this.c = 2;
        this.d = 0;
    }
}
