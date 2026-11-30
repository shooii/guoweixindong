package cn.jiguang.commons.G;

import cn.jiguang.commons.p005g.l;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h extends cn.jiguang.commons.p000a.c {
    private h() {
    }

    public static h c() {
        return h$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            if (l.a().a(2400, z)) {
                cn.jiguang.commons.L.e.f().a(new h$a(this));
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JBluetooth", "ble err: " + e.getMessage());
        }
    }

    public /* synthetic */ h(h$a h_a) {
        this();
    }

    public static /* synthetic */ void a(h hVar, String str) {
        super.d(str);
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JBluetooth";
    }
}
