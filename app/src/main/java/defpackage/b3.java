package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b3 extends x2 {
    public static final b3$a a = new b3$a(null);

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Intent a(Context context, Object obj) {
        return d(context, (String[]) obj);
    }

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ x2$a b(Context context, Object obj) {
        return e(context, (String[]) obj);
    }

    @Override // defpackage.x2
    public /* bridge */ /* synthetic */ Object c(int i, Intent intent) {
        return f(i, intent);
    }

    public Intent d(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        return a.a(strArr);
    }

    public x2$a e(Context context, String[] strArr) {
        context.getClass();
        strArr.getClass();
        if (strArr.length == 0) {
            return new x2$a(lr2.g());
        }
        for (String str : strArr) {
            if (mk0.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l34.b(kr2.d(strArr.length), 16));
        for (String str2 : strArr) {
            ep3 ep3VarA = q45.a(str2, Boolean.TRUE);
            linkedHashMap.put(ep3VarA.getFirst(), ep3VarA.getSecond());
        }
        return new x2$a(linkedHashMap);
    }

    public Map f(int i, Intent intent) {
        if (i != -1) {
            return lr2.g();
        }
        if (intent == null) {
            return lr2.g();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return lr2.g();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i2 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i2 == 0));
        }
        return lr2.n(pf0.o0(be.s(stringArrayExtra), arrayList));
    }
}
