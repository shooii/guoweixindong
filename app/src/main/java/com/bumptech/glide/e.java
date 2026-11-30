package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a;
import com.bumptech.glide.load.data.c$a;
import defpackage.a65;
import defpackage.a74;
import defpackage.a75$a;
import defpackage.an4;
import defpackage.aw2$a;
import defpackage.b21;
import defpackage.b65$a;
import defpackage.bo4$a;
import defpackage.bo4$b;
import defpackage.bo4$c;
import defpackage.by1$b;
import defpackage.c74;
import defpackage.cn4;
import defpackage.da;
import defpackage.dr;
import defpackage.dy1;
import defpackage.ep1;
import defpackage.f74$a;
import defpackage.f74$b;
import defpackage.f74$c;
import defpackage.h95;
import defpackage.hp1$b;
import defpackage.hp1$e;
import defpackage.i03;
import defpackage.j74;
import defpackage.kx1;
import defpackage.l31;
import defpackage.l42$a;
import defpackage.lp3;
import defpackage.lx1;
import defpackage.m31;
import defpackage.mx1;
import defpackage.nu$a;
import defpackage.nu$d;
import defpackage.nx1;
import defpackage.od;
import defpackage.oe$b;
import defpackage.oe$c;
import defpackage.pa1;
import defpackage.pz3$b;
import defpackage.pz3$c;
import defpackage.q92;
import defpackage.qu;
import defpackage.ru;
import defpackage.su;
import defpackage.sx1;
import defpackage.tq;
import defpackage.tt0;
import defpackage.tu$b;
import defpackage.uc;
import defpackage.uq;
import defpackage.uu;
import defpackage.v64;
import defpackage.vn0$c;
import defpackage.vq;
import defpackage.vu$a;
import defpackage.wm4;
import defpackage.wq;
import defpackage.x65$a;
import defpackage.x65$b;
import defpackage.x65$d;
import defpackage.xv2$a;
import defpackage.yq;
import defpackage.yv2$a;
import defpackage.z44;
import defpackage.z55;
import defpackage.z65$a;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e {
    public static z44 a(a aVar, List list, uc ucVar) {
        dr drVarF = aVar.f();
        od odVarE = aVar.e();
        Context applicationContext = aVar.i().getApplicationContext();
        d dVarG = aVar.i().g();
        z44 z44Var = new z44();
        b(applicationContext, z44Var, drVarF, odVarE, dVarG);
        c(applicationContext, aVar, z44Var, list, ucVar);
        return z44Var;
    }

    public static void b(Context context, z44 z44Var, dr drVar, od odVar, d dVar) {
        a74 quVar;
        a74 wm4Var;
        z44 z44Var2;
        z44Var.o(new tt0());
        z44Var.o(new pa1());
        Resources resources = context.getResources();
        List listG = z44Var.g();
        uu uuVar = new uu(context, listG, drVar, odVar);
        a74 a74VarM = h95.m(drVar);
        l31 l31Var = new l31(z44Var.g(), resources.getDisplayMetrics(), drVar, odVar);
        if (dVar.a(b$b.class)) {
            wm4Var = new q92();
            quVar = new ru();
        } else {
            quVar = new qu(l31Var);
            wm4Var = new wm4(l31Var, odVar);
        }
        z44Var.e("Animation", InputStream.class, Drawable.class, da.f(listG, odVar));
        z44Var.e("Animation", ByteBuffer.class, Drawable.class, da.a(listG, odVar));
        c74 c74Var = new c74(context);
        yq yqVar = new yq(odVar);
        tq tqVar = new tq();
        mx1 mx1Var = new mx1();
        ContentResolver contentResolver = context.getContentResolver();
        z44Var.a(ByteBuffer.class, new su()).a(InputStream.class, new an4(odVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, quVar).e("Bitmap", InputStream.class, Bitmap.class, wm4Var);
        if (ParcelFileDescriptorRewinder.c()) {
            z44Var.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new lp3(l31Var));
        }
        z44Var.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, a74VarM).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, h95.c(drVar)).c(Bitmap.class, Bitmap.class, b65$a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new z55()).b(Bitmap.class, yqVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new uq(resources, quVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new uq(resources, wm4Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new uq(resources, a74VarM)).b(BitmapDrawable.class, new vq(drVar, yqVar)).e("Animation", InputStream.class, lx1.class, new cn4(listG, uuVar, odVar)).e("Animation", ByteBuffer.class, lx1.class, uuVar).b(lx1.class, new nx1()).c(kx1.class, kx1.class, b65$a.a()).e("Bitmap", kx1.class, Bitmap.class, new sx1(drVar)).d(Uri.class, Drawable.class, c74Var).d(Uri.class, Bitmap.class, new v64(c74Var, drVar)).p(new vu$a()).c(File.class, ByteBuffer.class, new tu$b()).c(File.class, InputStream.class, new hp1$e()).d(File.class, File.class, new ep1()).c(File.class, ParcelFileDescriptor.class, new hp1$b()).c(File.class, File.class, b65$a.a()).p(new c$a(odVar));
        if (ParcelFileDescriptorRewinder.c()) {
            z44Var2 = z44Var;
            z44Var2.p(new ParcelFileDescriptorRewinder$a());
        } else {
            z44Var2 = z44Var;
        }
        i03 i03VarG = b21.g(context);
        i03 i03VarC = b21.c(context);
        i03 i03VarE = b21.e(context);
        Class cls = Integer.TYPE;
        z44Var2.c(cls, InputStream.class, i03VarG).c(Integer.class, InputStream.class, i03VarG).c(cls, AssetFileDescriptor.class, i03VarC).c(Integer.class, AssetFileDescriptor.class, i03VarC).c(cls, Drawable.class, i03VarE).c(Integer.class, Drawable.class, i03VarE).c(Uri.class, InputStream.class, j74.f(context)).c(Uri.class, AssetFileDescriptor.class, j74.e(context));
        f74$c f74_c = new f74$c(resources);
        f74$a f74_a = new f74$a(resources);
        f74$b f74_b = new f74$b(resources);
        z44Var2.c(Integer.class, Uri.class, f74_c).c(cls, Uri.class, f74_c).c(Integer.class, AssetFileDescriptor.class, f74_a).c(cls, AssetFileDescriptor.class, f74_a).c(Integer.class, InputStream.class, f74_b).c(cls, InputStream.class, f74_b);
        z44Var2.c(String.class, InputStream.class, new vn0$c()).c(Uri.class, InputStream.class, new vn0$c()).c(String.class, InputStream.class, new bo4$c()).c(String.class, ParcelFileDescriptor.class, new bo4$b()).c(String.class, AssetFileDescriptor.class, new bo4$a()).c(Uri.class, InputStream.class, new oe$c(context.getAssets())).c(Uri.class, AssetFileDescriptor.class, new oe$b(context.getAssets())).c(Uri.class, InputStream.class, new yv2$a(context)).c(Uri.class, InputStream.class, new aw2$a(context));
        z44Var2.c(Uri.class, InputStream.class, new pz3$c(context));
        z44Var2.c(Uri.class, ParcelFileDescriptor.class, new pz3$b(context));
        z44Var2.c(Uri.class, InputStream.class, new x65$d(contentResolver)).c(Uri.class, ParcelFileDescriptor.class, new x65$b(contentResolver)).c(Uri.class, AssetFileDescriptor.class, new x65$a(contentResolver)).c(Uri.class, InputStream.class, new a75$a()).c(URL.class, InputStream.class, new z65$a()).c(Uri.class, File.class, new xv2$a(context)).c(dy1.class, InputStream.class, new l42$a()).c(byte[].class, ByteBuffer.class, new nu$a()).c(byte[].class, InputStream.class, new nu$d()).c(Uri.class, Uri.class, b65$a.a()).c(Drawable.class, Drawable.class, b65$a.a()).d(Drawable.class, Drawable.class, new a65()).q(Bitmap.class, BitmapDrawable.class, new wq(resources)).q(Bitmap.class, byte[].class, tqVar).q(Drawable.class, byte[].class, new m31(drVar, tqVar, mx1Var)).q(lx1.class, byte[].class, mx1Var);
        a74 a74VarD = h95.d(drVar);
        z44Var2.d(ByteBuffer.class, Bitmap.class, a74VarD);
        z44Var2.d(ByteBuffer.class, BitmapDrawable.class, new uq(resources, a74VarD));
    }

    public static void c(Context context, a aVar, z44 z44Var, List list, uc ucVar) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
        if (ucVar != null) {
            ucVar.a(context, aVar, z44Var);
        }
    }

    public static by1$b d(a aVar, List list, uc ucVar) {
        return new e$a(aVar, list, ucVar);
    }
}
