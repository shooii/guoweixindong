package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.app.AlertDialog$Builder;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.umeng.analytics.pro.bc;
import defpackage.cn;
import defpackage.i24;
import defpackage.q70;
import defpackage.r70;
import defpackage.r82;
import defpackage.s70;
import defpackage.t70;
import defpackage.y74;
import defpackage.zm;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b {
    public static final String o = "b";
    public static int p = 250;
    public Activity a;
    public DecoratedBarcodeView b;
    public r82 h;
    public aq i;
    public Handler j;
    public final a$f m;
    public boolean n;
    public int c = -1;
    public boolean d = false;
    public boolean e = true;
    public String f = "";
    public boolean g = false;
    public boolean k = false;
    public zm l = new b$a(this);

    public b(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        b$b b_b = new b$b(this);
        this.m = b_b;
        this.n = false;
        this.a = activity;
        this.b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().i(b_b);
        this.j = new Handler();
        this.h = new r82(activity, new q70(this));
        this.i = new aq(activity);
    }

    public static /* synthetic */ void a(b bVar, DialogInterface dialogInterface, int i) {
        bVar.n();
    }

    public static /* synthetic */ void b(b bVar, DialogInterface dialogInterface) {
        bVar.n();
    }

    public static /* synthetic */ void c(b bVar) {
        bVar.n();
    }

    public static /* synthetic */ DecoratedBarcodeView d(b bVar) {
        return bVar.b;
    }

    public static /* synthetic */ aq e(b bVar) {
        return bVar.i;
    }

    public static /* synthetic */ Handler f(b bVar) {
        return bVar.j;
    }

    public static /* synthetic */ Activity g(b bVar) {
        return bVar.a;
    }

    public static /* synthetic */ boolean h(b bVar) {
        return bVar.k;
    }

    public static /* synthetic */ String i() {
        return o;
    }

    public static /* synthetic */ void j(b bVar) {
        bVar.n();
    }

    public static Intent x(cn cnVar, String str) {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.addFlags(524288);
        intent.putExtra("SCAN_RESULT", cnVar.toString());
        intent.putExtra("SCAN_RESULT_FORMAT", cnVar.a().toString());
        byte[] bArrC = cnVar.c();
        if (bArrC != null && bArrC.length > 0) {
            intent.putExtra("SCAN_RESULT_BYTES", bArrC);
        }
        Map mapD = cnVar.d();
        if (mapD != null) {
            y74 y74Var = y74.UPC_EAN_EXTENSION;
            if (mapD.containsKey(y74Var)) {
                intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", mapD.get(y74Var).toString());
            }
            Number number = (Number) mapD.get(y74.ORIENTATION);
            if (number != null) {
                intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
            }
            String str2 = (String) mapD.get(y74.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
            }
            Iterable iterable = (Iterable) mapD.get(y74.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i = 0;
                while (it.hasNext()) {
                    intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i, (byte[]) it.next());
                    i++;
                }
            }
        }
        if (str != null) {
            intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
        }
        return intent;
    }

    public final void A() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("MISSING_CAMERA_PERMISSION", true);
        this.a.setResult(0, intent);
    }

    public void B(boolean z, String str) {
        this.e = z;
        if (str == null) {
            str = "";
        }
        this.f = str;
    }

    public void k() {
        if (this.b.getBarcodeView().s()) {
            n();
        } else {
            this.k = true;
        }
        this.b.g();
        this.h.d();
    }

    public void l() {
        this.b.c(this.l);
    }

    public void m(String str) {
        if (this.a.isFinishing() || this.g || this.k) {
            return;
        }
        if (str.isEmpty()) {
            str = this.a.getString(i24.c);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.a);
        alertDialog$Builder.setTitle(this.a.getString(i24.a));
        alertDialog$Builder.setMessage(str);
        alertDialog$Builder.setPositiveButton(i24.b, new s70(this));
        alertDialog$Builder.setOnCancelListener(new t70(this));
        alertDialog$Builder.show();
    }

    public final void n() {
        this.a.finish();
    }

    public final String o(cn cnVar) {
        if (!this.d) {
            return null;
        }
        Bitmap bitmapB = cnVar.b();
        try {
            File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.a.getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmapB.compress(Bitmap$CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (IOException e) {
            Log.w(o, "Unable to create temporary file and store bitmap! " + e);
            return null;
        }
    }

    public void p(Intent intent, Bundle bundle) {
        this.a.getWindow().addFlags(bc.d);
        if (bundle != null) {
            this.c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                q();
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                this.b.f(intent);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                this.i.e(false);
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                B(intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true), intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE"));
            }
            if (intent.hasExtra("TIMEOUT")) {
                this.j.postDelayed(new r70(this), intent.getLongExtra("TIMEOUT", 0L));
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                this.d = true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    public void q() {
        int i = this.c;
        if (i == -1) {
            int rotation = this.a.getWindowManager().getDefaultDisplay().getRotation();
            int i2 = this.a.getResources().getConfiguration().orientation;
            if (i2 == 2) {
                if (rotation == 0 || rotation == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
            } else if (i2 == 1) {
                i = (rotation == 0 || rotation == 3) ? 1 : 9;
            } else {
                i = 0;
            }
            this.c = i;
        }
        this.a.setRequestedOrientation(i);
    }

    public void r() {
        this.g = true;
        this.h.d();
        this.j.removeCallbacksAndMessages(null);
    }

    public void s() {
        this.h.d();
        this.b.h();
    }

    public void t(int i, String[] strArr, int[] iArr) {
        if (i == p) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.b.i();
                return;
            }
            A();
            if (this.e) {
                m(this.f);
            } else {
                k();
            }
        }
    }

    public void u() {
        w();
        this.h.h();
    }

    public void v(Bundle bundle) {
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.c);
    }

    public final void w() {
        if (mk0.a(this.a, "android.permission.CAMERA") == 0) {
            this.b.i();
        } else {
            if (this.n) {
                return;
            }
            s2.l(this.a, new String[]{"android.permission.CAMERA"}, p);
            this.n = true;
        }
    }

    public void y(cn cnVar) {
        this.a.setResult(-1, x(cnVar, o(cnVar)));
        k();
    }

    public void z() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("TIMEOUT", true);
        this.a.setResult(0, intent);
        k();
    }
}
