package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$d implements Runnable {
    public final /* synthetic */ ob a;

    public ob$d(ob obVar) {
        this.a = obVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ob obVar = this.a;
        obVar.w.showAtLocation(obVar.v, 55, 0, 0);
        this.a.h0();
        boolean zS0 = this.a.S0();
        ob obVar2 = this.a;
        if (!zS0) {
            obVar2.v.setAlpha(1.0f);
            this.a.v.setVisibility(0);
        } else {
            obVar2.v.setAlpha(BitmapDescriptorFactory.HUE_RED);
            ob obVar3 = this.a;
            obVar3.y = va5.e(obVar3.v).b(1.0f);
            this.a.y.g(new ob$d$a(this));
        }
    }
}
