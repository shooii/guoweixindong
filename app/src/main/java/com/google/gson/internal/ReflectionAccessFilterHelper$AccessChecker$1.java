package com.google.gson.internal;

import defpackage.uy4;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectionAccessFilterHelper$AccessChecker$1 extends ReflectionAccessFilterHelper$AccessChecker {
    final /* synthetic */ Method val$canAccessMethod;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectionAccessFilterHelper$AccessChecker$1(Method method) {
        super(null);
        this.val$canAccessMethod = method;
    }

    @Override // com.google.gson.internal.ReflectionAccessFilterHelper$AccessChecker
    public boolean canAccess(AccessibleObject accessibleObject, Object obj) {
        try {
            return ((Boolean) this.val$canAccessMethod.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e) {
            uy4.a("Failed invoking canAccess", e);
            return false;
        }
    }
}
