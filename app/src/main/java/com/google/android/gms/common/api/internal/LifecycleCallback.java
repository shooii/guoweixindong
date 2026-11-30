package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import defpackage.b86;
import defpackage.ew3;
import defpackage.ik2;
import defpackage.qk2;
import defpackage.xm5;
import defpackage.z06;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LifecycleCallback {
    public final qk2 a;

    public LifecycleCallback(qk2 qk2Var) {
        this.a = qk2Var;
    }

    public static qk2 c(ik2 ik2Var) {
        if (ik2Var.d()) {
            return b86.Q1(ik2Var.b());
        }
        if (ik2Var.c()) {
            return z06.f(ik2Var.a());
        }
        xm5.a("Can't get fragment for unexpected activity.");
        return null;
    }

    public static qk2 d(Activity activity) {
        return c(new ik2(activity));
    }

    private static qk2 getChimeraLifecycleFragmentImpl(ik2 ik2Var) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public Activity b() {
        Activity activityC = this.a.c();
        ew3.k(activityC);
        return activityC;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void e(int i, int i2, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
