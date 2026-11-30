package com.tencent.liteav.audio2;

import com.tencent.liteav.base.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$a implements InvocationHandler {
    private final WeakReference<e> a;

    public e$a(e eVar) {
        this.a = new WeakReference<>(eVar);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        e$b e_bC;
        try {
            if ("onModeChanged".equals(method.getName())) {
                int iIntValue = ((Integer) objArr[0]).intValue();
                e eVar = this.a.get();
                if (eVar != null && (e_bC = e.c(eVar)) != null) {
                    if (iIntValue == 2) {
                        e.a(eVar, true);
                        e_bC.onInterruptedByPhoneCall();
                        return obj;
                    }
                    if (e.d(eVar)) {
                        e.a(eVar, false);
                        e_bC.onResumedByPhoneCall();
                    }
                }
            }
            return obj;
        } catch (Throwable th) {
            Log.e("PhoneStateManager", "notify mode changed failed, " + th.getMessage(), new Object[0]);
            return obj;
        }
    }
}
