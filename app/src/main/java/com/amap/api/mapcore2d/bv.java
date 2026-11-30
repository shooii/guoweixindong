package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import com.amap.api.maps2d.MapsInitializer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bv extends f<bs, bs> implements cc {
    private an c;
    private am d;

    public bv(az azVar, an anVar) {
        super(azVar);
        this.d = new am();
        this.c = anVar;
        this.a = new br();
        this.b.c.a(this);
        a();
    }

    private ArrayList<bs> a(ArrayList<bs> arrayList, an anVar, float f, boolean z) {
        bn<bs> bnVar;
        int size;
        ArrayList<bs> arrayList2 = new ArrayList<>();
        if (arrayList == null || anVar == null || !anVar.a() || (bnVar = anVar.p) == null) {
            return null;
        }
        bnVar.clear();
        if (f > anVar.c || f < anVar.d || (size = arrayList.size()) <= 0) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            try {
                bs bsVar = arrayList.get(i);
                if (bsVar != null) {
                    int iA = anVar.n.a(bsVar.c());
                    bs bsVar2 = new bs(bsVar.b, bsVar.c, bsVar.d, anVar.l);
                    bsVar2.h = iA;
                    bsVar2.g = bsVar.g;
                    anVar.p.add(bsVar2);
                    if (a(bsVar2) && !z && !this.d.contains(bsVar2)) {
                        if (!anVar.f) {
                            bsVar2.a = -1;
                        }
                        arrayList2.add(bsVar2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList2;
    }

    private void c(ArrayList<bs> arrayList) {
        int size;
        if (arrayList == null || this.d == null || (size = arrayList.size()) == 0) {
            return;
        }
        for (int i = 0; i < size; i++) {
            this.d.a(arrayList.get(i));
        }
    }

    private boolean j() {
        az$a az_a;
        bn<an> bnVar;
        az azVar = this.b;
        if (azVar == null || (az_a = azVar.e) == null || (bnVar = az_a.a) == null || bnVar.size() <= 0) {
            return false;
        }
        return this.c.a();
    }

    @Override // com.amap.api.mapcore2d.f
    public ArrayList<bs> b(ArrayList<bs> arrayList) {
        int size;
        az$a az_a;
        bn<an> bnVar;
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return null;
        }
        int i = 0;
        ArrayList<bs> arrayList2 = null;
        int iA = -1;
        while (i < size) {
            try {
                bs bsVar = arrayList.get(i);
                if (bsVar != null) {
                    az azVar = this.b;
                    if (azVar != null && (az_a = azVar.e) != null && (bnVar = az_a.a) != null) {
                        bnVar.size();
                        if (this.c.f) {
                            try {
                                iA = (MapsInitializer.getUpdateDataActiveEnable() && q.b()) ? -1 : this.c.o.a(bsVar);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            if (iA >= 0) {
                                arrayList.remove(i);
                                size--;
                                i--;
                                bn<bs> bnVar2 = this.c.p;
                                if (bnVar2 != null) {
                                    synchronized (bnVar2) {
                                        try {
                                            for (bs bsVar2 : bnVar2) {
                                                if (bsVar2 != null && bsVar2.equals(bsVar)) {
                                                    bsVar2.h = iA;
                                                    this.b.e.b();
                                                    break;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } else {
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList<>();
                                }
                                bs bsVar3 = new bs(bsVar);
                                bsVar3.a = -1;
                                arrayList2.add(bsVar3);
                            }
                        } else {
                            continue;
                        }
                    }
                    return null;
                }
                i++;
            } catch (Throwable unused) {
            }
        }
        return arrayList2;
    }

    @Override // com.amap.api.mapcore2d.f
    public int f() {
        return 4;
    }

    @Override // com.amap.api.mapcore2d.f
    public int g() {
        return 1;
    }

    @Override // com.amap.api.mapcore2d.aw
    public void i() {
        a(false, false);
    }

    public void a(List<bs> list) {
        int size;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        int i = 0;
        while (i < size) {
            if (!this.d.b(list.get(i))) {
                list.remove(i);
                i--;
                size--;
            }
            i++;
        }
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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v1 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    private void a(java.util.ArrayList<com.amap.api.mapcore2d.bs> r2, boolean r3) {
        /*
            r1 = this;
            com.amap.api.mapcore2d.bo<T> r0 = r1.a
            if (r0 == 0) goto L12
            if (r2 != 0) goto L7
            goto L12
        L7:
            int r0 = r2.size()
            if (r0 == 0) goto L12
            com.amap.api.mapcore2d.bo<T> r1 = r1.a
            r1.a(r2, r3)
        L12:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.bv.a(java.util.ArrayList, boolean):void");
    }

    @Override // com.amap.api.mapcore2d.f
    public ArrayList<bs> a(ArrayList<bs> arrayList) throws AMapException {
        az azVar;
        az$a az_a;
        az$a az_a2;
        ArrayList<bs> arrayList2 = null;
        if (arrayList != null && arrayList.size() != 0 && (azVar = this.b) != null && (az_a = azVar.e) != null && az_a.a != null) {
            a((List<bs>) arrayList);
            if (arrayList.size() == 0) {
                return null;
            }
            an anVar = this.c;
            if (anVar.j != null || anVar.k != null) {
                bw bwVar = new bw(arrayList, anVar.k);
                bwVar.a(this.c);
                ArrayList<bs> arrayListA = bwVar.a();
                bwVar.a((an) null);
                arrayList2 = arrayListA;
            }
            c(arrayList);
            az azVar2 = this.b;
            if (azVar2 != null && (az_a2 = azVar2.e) != null) {
                az_a2.b();
            }
        }
        return arrayList2;
    }

    @Override // com.amap.api.mapcore2d.cc
    public void a(boolean z, boolean z2) {
        try {
            if (j()) {
                av avVar = this.b.h;
                ArrayList<bs> arrayListA = avVar.a(avVar.l, avVar.b(), this.b.c.c(), this.b.c.d());
                if (arrayListA != null && arrayListA.size() > 0) {
                    ArrayList<bs> arrayListA2 = a(arrayListA, this.c, this.b.c.e(), z2);
                    if (arrayListA2 != null) {
                        a(arrayListA2, true);
                        arrayListA2.clear();
                    }
                    arrayListA.clear();
                    this.b.c.g().invalidate();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean a(bs bsVar) {
        return bsVar == null || bsVar.h < 0;
    }

    @Override // com.amap.api.mapcore2d.f, com.amap.api.mapcore2d.aw
    public void b() {
        az$c az_c;
        super.b();
        this.d.clear();
        az azVar = this.b;
        if (azVar != null && (az_c = azVar.c) != null) {
            az_c.b(this);
        }
        this.b = null;
    }
}
