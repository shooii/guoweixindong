package com.iflytek.sparkchain.core.ast;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AST$a implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ AST b;

    public AST$a(AST ast, int i) {
        this.b = ast;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.v("AST", "astDestroy:index:" + this.a);
        AST.access$000(this.b, this.a);
    }
}
