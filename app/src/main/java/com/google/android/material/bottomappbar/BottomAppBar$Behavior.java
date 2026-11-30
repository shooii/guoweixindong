package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View$OnLayoutChangeListener;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BottomAppBar$Behavior extends HideBottomViewOnScrollBehavior<Object> {
    public final Rect h;
    public WeakReference i;
    public final View$OnLayoutChangeListener j;

    public BottomAppBar$Behavior() {
        this.j = new BottomAppBar$Behavior$a(this);
        this.h = new Rect();
    }

    public static /* synthetic */ WeakReference a(BottomAppBar$Behavior bottomAppBar$Behavior) {
        return bottomAppBar$Behavior.i;
    }

    public BottomAppBar$Behavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new BottomAppBar$Behavior$a(this);
        this.h = new Rect();
    }
}
