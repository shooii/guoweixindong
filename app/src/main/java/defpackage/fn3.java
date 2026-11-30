package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.DynamiteModule$a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class fn3 {
    public static final zx5 A;
    public static final zx5 B;
    public static final uh1[] a = new uh1[0];
    public static final uh1 b;
    public static final uh1 c;
    public static final uh1 d;
    public static final uh1 e;
    public static final uh1 f;
    public static final uh1 g;
    public static final uh1 h;
    public static final uh1 i;
    public static final uh1 j;
    public static final uh1 k;
    public static final uh1 l;
    public static final uh1 m;
    public static final uh1 n;
    public static final uh1 o;
    public static final uh1 p;
    public static final uh1 q;
    public static final uh1 r;
    public static final uh1 s;
    public static final uh1 t;
    public static final uh1 u;
    public static final uh1 v;
    public static final uh1 w;
    public static final uh1 x;
    public static final uh1 y;
    public static final uh1 z;

    static {
        uh1 uh1Var = new uh1("vision.barcode", 1L);
        b = uh1Var;
        uh1 uh1Var2 = new uh1("vision.custom.ica", 1L);
        c = uh1Var2;
        uh1 uh1Var3 = new uh1("vision.face", 1L);
        d = uh1Var3;
        uh1 uh1Var4 = new uh1("vision.ica", 1L);
        e = uh1Var4;
        uh1 uh1Var5 = new uh1("vision.ocr", 1L);
        f = uh1Var5;
        g = new uh1("mlkit.ocr.chinese", 1L);
        h = new uh1("mlkit.ocr.common", 1L);
        i = new uh1("mlkit.ocr.devanagari", 1L);
        j = new uh1("mlkit.ocr.japanese", 1L);
        k = new uh1("mlkit.ocr.korean", 1L);
        uh1 uh1Var6 = new uh1("mlkit.langid", 1L);
        l = uh1Var6;
        uh1 uh1Var7 = new uh1("mlkit.nlclassifier", 1L);
        m = uh1Var7;
        uh1 uh1Var8 = new uh1("tflite_dynamite", 1L);
        n = uh1Var8;
        uh1 uh1Var9 = new uh1("mlkit.barcode.ui", 1L);
        o = uh1Var9;
        uh1 uh1Var10 = new uh1("mlkit.smartreply", 1L);
        p = uh1Var10;
        q = new uh1("mlkit.image.caption", 1L);
        r = new uh1("mlkit.docscan.detect", 1L);
        s = new uh1("mlkit.docscan.crop", 1L);
        t = new uh1("mlkit.docscan.enhance", 1L);
        u = new uh1("mlkit.docscan.ui", 1L);
        v = new uh1("mlkit.docscan.stain", 1L);
        w = new uh1("mlkit.docscan.shadow", 1L);
        x = new uh1("mlkit.quality.aesthetic", 1L);
        y = new uh1("mlkit.quality.technical", 1L);
        z = new uh1("mlkit.segmentation.subject", 1L);
        tx5 tx5Var = new tx5();
        tx5Var.a("barcode", uh1Var);
        tx5Var.a("custom_ica", uh1Var2);
        tx5Var.a("face", uh1Var3);
        tx5Var.a("ica", uh1Var4);
        tx5Var.a("ocr", uh1Var5);
        tx5Var.a("langid", uh1Var6);
        tx5Var.a("nlclassifier", uh1Var7);
        tx5Var.a("tflite_dynamite", uh1Var8);
        tx5Var.a("barcode_ui", uh1Var9);
        tx5Var.a("smart_reply", uh1Var10);
        A = tx5Var.b();
        tx5 tx5Var2 = new tx5();
        tx5Var2.a("com.google.android.gms.vision.barcode", uh1Var);
        tx5Var2.a("com.google.android.gms.vision.custom.ica", uh1Var2);
        tx5Var2.a("com.google.android.gms.vision.face", uh1Var3);
        tx5Var2.a("com.google.android.gms.vision.ica", uh1Var4);
        tx5Var2.a("com.google.android.gms.vision.ocr", uh1Var5);
        tx5Var2.a("com.google.android.gms.mlkit.langid", uh1Var6);
        tx5Var2.a("com.google.android.gms.mlkit.nlclassifier", uh1Var7);
        tx5Var2.a("com.google.android.gms.tflite_dynamite", uh1Var8);
        tx5Var2.a("com.google.android.gms.mlkit_smartreply", uh1Var10);
        B = tx5Var2.b();
    }

    public static boolean a(Context context, List list) throws Throwable {
        if (ly1.f().a(context) >= 221500000) {
            return b(context, f(B, list));
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.d(context, DynamiteModule.b, (String) it.next());
            }
            return true;
        } catch (DynamiteModule$a unused) {
            return false;
        }
    }

    public static boolean b(Context context, uh1[] uh1VarArr) {
        try {
            return ((m03) sw4.a(n03.a(context).b(new h57(uh1VarArr)).d(new r67()))).a();
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e2);
            return false;
        }
    }

    public static void c(Context context, String str) {
        d(context, nx5.zzh(str));
    }

    public static void d(Context context, List list) {
        if (ly1.f().a(context) >= 221500000) {
            e(context, f(A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void e(Context context, uh1[] uh1VarArr) {
        n03.a(context).c(q03.d().a(new n27(uh1VarArr)).b()).d(new x37());
    }

    public static uh1[] f(Map map, List list) {
        uh1[] uh1VarArr = new uh1[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            uh1VarArr[i2] = (uh1) ew3.k((uh1) map.get(list.get(i2)));
        }
        return uh1VarArr;
    }
}
