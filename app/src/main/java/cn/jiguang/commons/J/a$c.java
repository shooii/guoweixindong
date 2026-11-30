package cn.jiguang.commons.J;

import android.location.GpsStatus$Listener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$c implements GpsStatus$Listener {
    final /* synthetic */ a$f a;
    final /* synthetic */ a b;

    public a$c(a aVar, a$f a_f) {
        this.b = aVar;
        this.a = a_f;
    }

    @Override // android.location.GpsStatus$Listener
    public void onGpsStatusChanged(int i) {
        if (i == 4) {
            a.a(this.b, this.a);
        }
    }
}
