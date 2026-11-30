package com.google.android.material.bottomappbar;

import android.view.View;
import android.view.View$OnLayoutChangeListener;
import defpackage.ch5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BottomAppBar$Behavior$a implements View$OnLayoutChangeListener {
    public final /* synthetic */ BottomAppBar$Behavior a;

    public BottomAppBar$Behavior$a(BottomAppBar$Behavior bottomAppBar$Behavior) {
        this.a = bottomAppBar$Behavior;
    }

    @Override // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ch5.a(BottomAppBar$Behavior.a(this.a).get());
        view.removeOnLayoutChangeListener(this);
    }
}
