package defpackage;

import android.content.Context;
import android.media.Image$Plane;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.DynamiteModule$a;
import com.google.android.gms.dynamite.DynamiteModule$b;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class o27 implements yy6 {
    public static final v66 h = v66.zzh("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");
    public boolean a;
    public boolean b;
    public boolean c;
    public final Context d;
    public final en e;
    public final se7 f;
    public sg7 g;

    public o27(Context context, en enVar, se7 se7Var) {
        this.d = context;
        this.e = enVar;
        this.f = se7Var;
    }

    public static boolean b(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // defpackage.yy6
    public final List a(p92 p92Var) throws zz2 {
        if (this.g == null) {
            e();
        }
        sg7 sg7Var = (sg7) ew3.k(this.g);
        if (!this.a) {
            try {
                sg7Var.C();
                this.a = true;
            } catch (RemoteException e) {
                throw new zz2("Failed to init barcode scanner.", 13, e);
            }
        }
        int iJ = p92Var.j();
        if (p92Var.e() == 35) {
            iJ = ((Image$Plane[]) ew3.k(p92Var.h()))[0].getRowStride();
        }
        try {
            List listB = sg7Var.B(u72.b().a(p92Var), new bh7(p92Var.e(), iJ, p92Var.f(), yf0.a(p92Var.i()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(new ym(new g17((ig7) it.next()), p92Var.d()));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new zz2("Failed to run barcode scanner.", 13, e2);
        }
    }

    public final sg7 c(DynamiteModule$b dynamiteModule$b, String str, String str2) {
        boolean z;
        vg7 vg7VarA = ug7.a(DynamiteModule.d(this.d, dynamiteModule$b, str).c(str2));
        en enVar = this.e;
        i52 i52VarZ = od3.z(this.d);
        int iA = enVar.a();
        if (enVar.d()) {
            z = true;
        } else {
            this.e.b();
            z = false;
        }
        return vg7VarA.t(i52VarZ, new kg7(iA, z));
    }

    @Override // defpackage.yy6
    public final boolean e() throws zz2 {
        if (this.g != null) {
            return this.b;
        }
        if (b(this.d)) {
            this.b = true;
            try {
                this.g = c(DynamiteModule.c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new zz2("Failed to create thick barcode scanner.", 13, e);
            } catch (DynamiteModule$a e2) {
                throw new zz2("Failed to load the bundled barcode module.", 13, e2);
            }
        } else {
            this.b = false;
            if (!fn3.a(this.d, h)) {
                if (!this.c) {
                    fn3.d(this.d, v66.zzh("barcode", "tflite_dynamite"));
                    this.c = true;
                }
                v06.e(this.f, v67.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new zz2("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = c(DynamiteModule.b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule$a e3) {
                v06.e(this.f, v67.OPTIONAL_MODULE_INIT_ERROR);
                throw new zz2("Failed to create thin barcode scanner.", 13, e3);
            }
        }
        v06.e(this.f, v67.NO_ERROR);
        return this.b;
    }

    @Override // defpackage.yy6
    public final void zzb() {
        sg7 sg7Var = this.g;
        if (sg7Var != null) {
            try {
                sg7Var.p();
            } catch (RemoteException e) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.g = null;
            this.a = false;
        }
    }
}
