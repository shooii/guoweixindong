package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.net.Uri$Builder;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qr1 {
    public static final Comparator a = new pr1();

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return b - b2;
            }
        }
        return 0;
    }

    public static List b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    public static boolean c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static List d(rr1 rr1Var, Resources resources) {
        return rr1Var.b() != null ? rr1Var.b() : ur1.c(resources, rr1Var.c());
    }

    public static vr1$a e(Context context, rr1 rr1Var, CancellationSignal cancellationSignal) throws PackageManager$NameNotFoundException {
        ProviderInfo providerInfoF = f(context.getPackageManager(), rr1Var, context.getResources());
        return providerInfoF == null ? vr1$a.a(1, null) : vr1$a.a(0, g(context, rr1Var, providerInfoF.authority, cancellationSignal));
    }

    public static ProviderInfo f(PackageManager packageManager, rr1 rr1Var, Resources resources) throws PackageManager$NameNotFoundException {
        String strE = rr1Var.e();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strE, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager$NameNotFoundException("No package found for authority: " + strE);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(rr1Var.f())) {
            throw new PackageManager$NameNotFoundException("Found content provider " + strE + ", but package was not " + rr1Var.f());
        }
        List listB = b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listB, a);
        List listD = d(rr1Var, resources);
        for (int i = 0; i < listD.size(); i++) {
            ArrayList arrayList = new ArrayList((Collection) listD.get(i));
            Collections.sort(arrayList, a);
            if (c(listB, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    public static vr1$b[] g(Context context, rr1 rr1Var, String str, CancellationSignal cancellationSignal) throws Throwable {
        qr1$a qr1_a;
        qr1$a qr1_a2;
        Uri uriWithAppendedId;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri$Builder().scheme("content").authority(str).build();
        Uri uriBuild2 = new Uri$Builder().scheme("content").authority(str).appendPath("file").build();
        qr1$a qr1_aA = qr1$a.a(context, uriBuild);
        Cursor cursorB = null;
        try {
            cursorB = qr1_aA.b(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{rr1Var.g()}, null, cancellationSignal);
            if (cursorB == null || cursorB.getCount() <= 0) {
                qr1_a2 = qr1_aA;
            } else {
                int columnIndex = cursorB.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursorB.getColumnIndex("_id");
                int columnIndex3 = cursorB.getColumnIndex("file_id");
                int columnIndex4 = cursorB.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorB.getColumnIndex("font_weight");
                int columnIndex6 = cursorB.getColumnIndex("font_italic");
                while (cursorB.moveToNext()) {
                    int i = columnIndex != -1 ? cursorB.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursorB.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        qr1_a = qr1_aA;
                        try {
                            uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorB.getLong(columnIndex2));
                        } catch (Throwable th) {
                            th = th;
                            if (cursorB != null) {
                                cursorB.close();
                            }
                            qr1_a.close();
                            throw th;
                        }
                    } else {
                        qr1_a = qr1_aA;
                        uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorB.getLong(columnIndex3));
                    }
                    int i3 = columnIndex5 != -1 ? cursorB.getInt(columnIndex5) : 400;
                    if (columnIndex6 != -1) {
                        z = true;
                        if (cursorB.getInt(columnIndex6) != 1) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    arrayList2.add(vr1$b.a(uriWithAppendedId, i2, i3, z, i));
                    qr1_aA = qr1_a;
                }
                qr1_a2 = qr1_aA;
                arrayList = arrayList2;
            }
            if (cursorB != null) {
                cursorB.close();
            }
            qr1_a2.close();
            return (vr1$b[]) arrayList.toArray(new vr1$b[0]);
        } catch (Throwable th2) {
            th = th2;
            qr1_a = qr1_aA;
        }
    }
}
