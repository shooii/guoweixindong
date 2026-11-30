package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import com.amap.api.maps2d.MapsInitializer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$1 implements Runnable {
    final /* synthetic */ f a;

    public f$1(f fVar) {
        this.a = fVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public void run() {
        bo<T> boVar;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != null) {
            threadCurrentThread.setName("TaskRunDownLoad");
        }
        try {
            if (f.a(this.a) != null) {
                f.a(this.a).add(threadCurrentThread);
            }
            ArrayList arrayListA = null;
            ArrayList arrayListA2 = null;
            while (f.b(this.a) && !Thread.interrupted()) {
                f fVar = this.a;
                if (fVar.b == null) {
                    f.a(fVar, false);
                } else if (MapsInitializer.getNetworkEnable()) {
                    f fVar2 = this.a;
                    bo<T> boVar2 = fVar2.a;
                    if (boVar2 != 0) {
                        arrayListA = boVar2.a(fVar2.g(), false);
                    }
                    if (arrayListA == null || arrayListA.size() != 0) {
                        if (!f.b(this.a)) {
                            return;
                        }
                        if (arrayListA != null) {
                            if (!f.b(this.a)) {
                                return;
                            }
                            f fVar3 = this.a;
                            if (fVar3.b != null) {
                                try {
                                    arrayListA2 = fVar3.a(arrayListA);
                                } catch (AMapException e) {
                                    cm.a(e, "AsyncServer", "run");
                                }
                                if (arrayListA2 != null && (boVar = this.a.a) != 0) {
                                    boVar.a((List) arrayListA2, false);
                                }
                            }
                        }
                        if (f.b(this.a) && !Thread.interrupted()) {
                            try {
                                try {
                                    Thread.sleep(50L);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                }
                            } catch (Exception e2) {
                                cm.a(e2, "AsyncServer", "run");
                            }
                        }
                    }
                } else {
                    try {
                        try {
                            if (!Thread.interrupted()) {
                                Thread.sleep(200L);
                            }
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Exception e3) {
                        cm.a(e3, "AsyncServer", "run");
                        Thread.currentThread().interrupt();
                    }
                }
            }
        } catch (Throwable th) {
            cm.a(th, "AsyncServer", "run");
        }
    }
}
