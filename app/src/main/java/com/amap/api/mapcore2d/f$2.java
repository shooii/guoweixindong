package com.amap.api.mapcore2d;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$2 implements Runnable {
    final /* synthetic */ f a;

    public f$2(f fVar) {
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
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != null) {
            threadCurrentThread.setName("TaskRunCach");
        }
        try {
            if (f.a(this.a) != null && threadCurrentThread != null) {
                f.a(this.a).add(threadCurrentThread);
            }
            ArrayList arrayListA = null;
            ArrayList arrayListB = null;
            while (f.b(this.a) && !Thread.interrupted()) {
                f fVar = this.a;
                if (fVar.b == null) {
                    f.a(fVar, false);
                } else {
                    bo<T> boVar = fVar.a;
                    if (boVar != 0) {
                        arrayListA = boVar.a(fVar.g(), true);
                    }
                    if (arrayListA == null || arrayListA.size() != 0) {
                        if (!f.b(this.a)) {
                            return;
                        }
                        try {
                            arrayListB = this.a.b(arrayListA);
                        } catch (Throwable th) {
                            cm.a(th, "AsyncServer", "run");
                        }
                        if (arrayListB != null && this.a.a != null && cm.a(ar.a)) {
                            this.a.a.a((List) arrayListB, false);
                        }
                        if (f.b(this.a) && !Thread.interrupted()) {
                            try {
                                try {
                                    Thread.sleep(50L);
                                } catch (Throwable th2) {
                                    cm.a(th2, "AsyncServer", "run");
                                }
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            cm.a(th3, "AsyncServer", "run");
        }
    }
}
