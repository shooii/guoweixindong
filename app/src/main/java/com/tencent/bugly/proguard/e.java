package com.tencent.bugly.proguard;

import defpackage.xm5;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e extends d {
    static HashMap<String, byte[]> h;
    static HashMap<String, HashMap<String, byte[]>> i;
    protected g g;
    private int j;

    public e() {
        g gVar = new g();
        this.g = gVar;
        this.j = 0;
        gVar.a = (short) 2;
    }

    @Override // com.tencent.bugly.proguard.d, com.tencent.bugly.proguard.c
    public final byte[] a() {
        g gVar = this.g;
        if (gVar.a != 2) {
            if (gVar.e == null) {
                gVar.e = "";
            }
            if (gVar.f == null) {
                gVar.f = "";
            }
        } else {
            if (gVar.e.equals("")) {
                xm5.a("servantName can not is null");
                return null;
            }
            if (this.g.f.equals("")) {
                xm5.a("funcName can not is null");
                return null;
            }
        }
        l lVar = new l(0);
        lVar.a(this.c);
        if (this.g.a == 2) {
            lVar.a((Map) this.a, 0);
        } else {
            lVar.a((Map) ((d) this).e, 0);
        }
        this.g.g = n.a(lVar.a);
        l lVar2 = new l(0);
        lVar2.a(this.c);
        this.g.a(lVar2);
        byte[] bArrA = n.a(lVar2.a);
        int length = bArrA.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length).put(bArrA).flip();
        return byteBufferAllocate.array();
    }

    @Override // com.tencent.bugly.proguard.d
    public final void b() {
        super.b();
        this.g.a = (short) 3;
    }

    public final void c() {
        this.g.d = 1;
    }

    public final void c(String str) {
        this.g.f = str;
    }

    public final void b(String str) {
        this.g.e = str;
    }

    @Override // com.tencent.bugly.proguard.d, com.tencent.bugly.proguard.c
    public final <T> void a(String str, T t) {
        if (!str.startsWith(".")) {
            super.a(str, t);
        } else {
            xm5.a("put name can not startwith . , now is ".concat(str));
        }
    }

    @Override // com.tencent.bugly.proguard.d, com.tencent.bugly.proguard.c
    public final void a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                k kVar = new k(bArr, (byte) 0);
                kVar.a(this.c);
                this.g.a(kVar);
                g gVar = this.g;
                if (gVar.a == 3) {
                    k kVar2 = new k(gVar.g);
                    kVar2.a(this.c);
                    if (h == null) {
                        HashMap<String, byte[]> map = new HashMap<>();
                        h = map;
                        map.put("", new byte[0]);
                    }
                    ((d) this).e = kVar2.a((Map) h, 0, false);
                    return;
                }
                k kVar3 = new k(gVar.g);
                kVar3.a(this.c);
                if (i == null) {
                    i = new HashMap<>();
                    HashMap<String, byte[]> map2 = new HashMap<>();
                    map2.put("", new byte[0]);
                    i.put("", map2);
                }
                this.a = kVar3.a((Map) i, 0, false);
                this.b = new HashMap<>();
                return;
            } catch (Exception e) {
                t42.a(e);
                return;
            }
        }
        xm5.a("decode package must include size head");
    }
}
