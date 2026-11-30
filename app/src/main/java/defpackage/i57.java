package defpackage;

import android.content.Context;
import android.media.Image$Plane;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.DynamiteModule$a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i57 implements yy6 {
    public boolean a;
    public final Context b;
    public final ux5 c;
    public final se7 d;
    public gy5 e;

    public i57(Context context, en enVar, se7 se7Var) {
        ux5 ux5Var = new ux5();
        this.c = ux5Var;
        this.b = context;
        ux5Var.a = enVar.a();
        this.d = se7Var;
    }

    @Override // defpackage.yy6
    public final List a(p92 p92Var) throws zz2 {
        ib7[] ib7VarArrC;
        if (this.e == null) {
            e();
        }
        gy5 gy5Var = this.e;
        if (gy5Var == null) {
            throw new zz2("Error initializing the legacy barcode scanner.", 14);
        }
        gy5 gy5Var2 = (gy5) ew3.k(gy5Var);
        az5 az5Var = new az5(p92Var.j(), p92Var.f(), 0, 0L, yf0.a(p92Var.i()));
        try {
            int iE = p92Var.e();
            if (iE == -1) {
                ib7VarArrC = gy5Var2.C(od3.z(p92Var.b()), az5Var);
            } else if (iE == 17) {
                ib7VarArrC = gy5Var2.B(od3.z(p92Var.c()), az5Var);
            } else if (iE == 35) {
                Image$Plane[] image$PlaneArr = (Image$Plane[]) ew3.k(p92Var.h());
                az5Var.a = image$PlaneArr[0].getRowStride();
                ib7VarArrC = gy5Var2.B(od3.z(image$PlaneArr[0].getBuffer()), az5Var);
            } else {
                if (iE != 842094169) {
                    throw new zz2("Unsupported image format: " + p92Var.e(), 3);
                }
                ib7VarArrC = gy5Var2.B(od3.z(p62.c().b(p92Var, false)), az5Var);
            }
            ArrayList arrayList = new ArrayList();
            for (ib7 ib7Var : ib7VarArrC) {
                arrayList.add(new ym(new y37(ib7Var), p92Var.d()));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new zz2("Failed to detect with legacy barcode detector", 13, e);
        }
    }

    @Override // defpackage.yy6
    public final boolean e() throws zz2 {
        if (this.e != null) {
            return false;
        }
        try {
            gy5 gy5VarW = qy5.a(DynamiteModule.d(this.b, DynamiteModule.b, "com.google.android.gms.vision.dynamite").c("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).w(od3.z(this.b), this.c);
            this.e = gy5VarW;
            if (gy5VarW == null && !this.a) {
                fn3.c(this.b, "barcode");
                this.a = true;
                v06.e(this.d, v67.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new zz2("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            v06.e(this.d, v67.NO_ERROR);
            return false;
        } catch (RemoteException e) {
            throw new zz2("Failed to create legacy barcode detector.", 13, e);
        } catch (DynamiteModule$a e2) {
            throw new zz2("Failed to load deprecated vision dynamite module.", 13, e2);
        }
    }

    @Override // defpackage.yy6
    public final void zzb() {
        gy5 gy5Var = this.e;
        if (gy5Var != null) {
            try {
                gy5Var.o();
            } catch (RemoteException e) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.e = null;
        }
    }
}
