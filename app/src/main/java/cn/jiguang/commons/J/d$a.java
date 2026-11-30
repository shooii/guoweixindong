package cn.jiguang.commons.J;

import com.amap.api.services.core.AMapException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$a implements a$f {
    final /* synthetic */ f a;
    final /* synthetic */ boolean b;
    final /* synthetic */ d c;

    public d$a(d dVar, f fVar, boolean z) {
        this.c = dVar;
        this.a = fVar;
        this.b = z;
    }

    @Override // cn.jiguang.commons.J.a$f
    public void a(String str) {
        cn.jiguang.commons.w.a.f("JLocationv2", "gps data failed:" + str);
        cn.jiguang.commons.A.a.f().i(3001);
        d.a(this.c, 2, this.b, this.a);
    }

    @Override // cn.jiguang.commons.J.a$f
    public void c(String str) {
        this.a.c(str);
        cn.jiguang.commons.w.a.a("JLocationv2", "gps data ok");
        cn.jiguang.commons.A.a.f().i(Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE));
        d.a(this.c, 2, this.b, this.a);
    }
}
