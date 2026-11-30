package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qu0 extends sk4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0(ViewGroup viewGroup) {
        super(viewGroup);
        viewGroup.getClass();
    }

    public static void A(gu1 gu1Var, View view, Rect rect) {
        gu1Var.getClass();
        rect.getClass();
        gu1Var.h(view, rect);
    }

    public static void u(List list, sk4$c sk4_c, qu0 qu0Var) {
        list.getClass();
        sk4_c.getClass();
        qu0Var.getClass();
        if (list.contains(sk4_c)) {
            list.remove(sk4_c);
            qu0Var.B(sk4_c);
        }
    }

    public static void v(sk4$c sk4_c, sk4$c sk4_c2, boolean z, nd ndVar) {
        ndVar.getClass();
        eu1.a(sk4_c.g(), sk4_c2.g(), z, ndVar, false);
    }

    public static void w(Animator animator, sk4$c sk4_c) {
        sk4_c.getClass();
        animator.end();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Animator from operation " + sk4_c + " has been canceled.");
        }
    }

    public static void x(View view, qu0 qu0Var, qu0$a qu0_a, sk4$c sk4_c) {
        qu0Var.getClass();
        qu0_a.getClass();
        sk4_c.getClass();
        view.clearAnimation();
        qu0Var.o().endViewTransition(view);
        qu0_a.a();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Animation from operation " + sk4_c + " has been cancelled.");
        }
    }

    public static void y(ArrayList arrayList) {
        arrayList.getClass();
        eu1.d(arrayList, 4);
    }

    public static void z(qu0$c qu0_c, sk4$c sk4_c) {
        qu0_c.getClass();
        sk4_c.getClass();
        qu0_c.a();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Transition for operation " + sk4_c + " has completed");
        }
    }

    public final void B(sk4$c sk4_c) {
        View view = sk4_c.g().I;
        sk4$c$b sk4_c_bF = sk4_c.f();
        view.getClass();
        sk4_c_bF.applyState(view);
    }

    public final void C(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (bb5.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                C(arrayList, childAt);
            }
        }
    }

    public final void D(Map map, View view) {
        String strF = va5.F(view);
        if (strF != null) {
            map.put(strF, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    D(map, childAt);
                }
            }
        }
    }

    public final void E(nd ndVar, Collection collection) {
        Set setEntrySet = ndVar.entrySet();
        setEntrySet.getClass();
        mf0.E(setEntrySet, new qu0$d(collection));
    }

    public final void F(List list, List list2, boolean z, Map map) {
        Context context = o().getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        boolean z2 = false;
        while (it.hasNext()) {
            qu0$a qu0_a = (qu0$a) it.next();
            if (qu0_a.d()) {
                qu0_a.a();
            } else {
                context.getClass();
                ct1$a ct1_aE = qu0_a.e(context);
                if (ct1_aE == null) {
                    qu0_a.a();
                } else {
                    Animator animator = ct1_aE.b;
                    if (animator == null) {
                        arrayList.add(qu0_a);
                    } else {
                        sk4$c sk4_cB = qu0_a.b();
                        ws1 ws1VarG = sk4_cB.g();
                        if (nc2.a(map.get(sk4_cB), Boolean.TRUE)) {
                            if (qt1.G0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + ws1VarG + " as this Fragment was involved in a Transition.");
                            }
                            qu0_a.a();
                        } else {
                            boolean z3 = sk4_cB.f() == sk4$c$b.GONE;
                            if (z3) {
                                list2.remove(sk4_cB);
                            }
                            View view = ws1VarG.I;
                            o().startViewTransition(view);
                            animator.addListener(new qu0$e(this, view, z3, sk4_cB, qu0_a));
                            animator.setTarget(view);
                            animator.start();
                            if (qt1.G0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + sk4_cB + " has started.");
                            }
                            qu0_a.c().b(new ku0(animator, sk4_cB));
                            z2 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qu0$a qu0_a2 = (qu0$a) obj;
            sk4$c sk4_cB2 = qu0_a2.b();
            ws1 ws1VarG2 = sk4_cB2.g();
            if (z) {
                if (qt1.G0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + ws1VarG2 + " as Animations cannot run alongside Transitions.");
                }
                qu0_a2.a();
            } else if (z2) {
                if (qt1.G0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + ws1VarG2 + " as Animations cannot run alongside Animators.");
                }
                qu0_a2.a();
            } else {
                View view2 = ws1VarG2.I;
                context.getClass();
                ct1$a ct1_aE2 = qu0_a2.e(context);
                if (ct1_aE2 == null) {
                    uk5.a("Required value was null.");
                    return;
                }
                Animation animation = ct1_aE2.a;
                if (animation == null) {
                    uk5.a("Required value was null.");
                    return;
                }
                if (sk4_cB2.f() != sk4$c$b.REMOVED) {
                    view2.startAnimation(animation);
                    qu0_a2.a();
                } else {
                    o().startViewTransition(view2);
                    ct1$b ct1_b = new ct1$b(animation, o(), view2);
                    ct1_b.setAnimationListener(new qu0$f(sk4_cB2, this, view2, qu0_a2));
                    view2.startAnimation(ct1_b);
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + sk4_cB2 + " has started.");
                    }
                }
                qu0_a2.c().b(new lu0(view2, this, qu0_a2, sk4_cB2));
            }
        }
    }

    public final Map G(List list, List list2, boolean z, sk4$c sk4_c, sk4$c sk4_c2) {
        Object obj;
        String str;
        View view;
        String str2;
        ArrayList arrayList;
        View view2;
        Object obj2;
        Object obj3;
        ArrayList arrayList2;
        Object obj4;
        sk4$c sk4_c3;
        ArrayList arrayList3;
        LinkedHashMap linkedHashMap;
        View view3;
        ep3 ep3VarA;
        int i;
        View view4;
        this = this;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : list) {
            if (!((qu0$c) obj5).d()) {
                arrayList4.add(obj5);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj6 = arrayList4.get(i2);
            i2++;
            if (((qu0$c) obj6).e() != null) {
                arrayList5.add(obj6);
            }
        }
        int size2 = arrayList5.size();
        gu1 gu1Var = null;
        int i3 = 0;
        while (i3 < size2) {
            Object obj7 = arrayList5.get(i3);
            i3++;
            qu0$c qu0_c = (qu0$c) obj7;
            gu1 gu1VarE = qu0_c.e();
            if (gu1Var != null && gu1VarE != gu1Var) {
                StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb.append(qu0_c.b().g());
                Object objH = qu0_c.h();
                sb.append(" returned Transition ");
                sb.append(objH);
                sb.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            gu1Var = gu1VarE;
        }
        if (gu1Var == null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qu0$c qu0_c2 = (qu0$c) it.next();
                linkedHashMap2.put(qu0_c2.b(), Boolean.FALSE);
                qu0_c2.a();
            }
        } else {
            View view5 = new View(this.o().getContext());
            Rect rect = new Rect();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            nd ndVar = new nd();
            Iterator it2 = list.iterator();
            Object obj8 = null;
            View view6 = null;
            boolean z2 = false;
            while (true) {
                obj = obj8;
                str = "FragmentManager";
                view = view6;
                if (!it2.hasNext()) {
                    break;
                }
                qu0$c qu0_c3 = (qu0$c) it2.next();
                if (!qu0_c3.i() || sk4_c == null || sk4_c2 == null) {
                    arrayList3 = arrayList7;
                    linkedHashMap = linkedHashMap2;
                    view3 = view5;
                    arrayList6 = arrayList6;
                    obj8 = obj;
                    view6 = view;
                    ndVar = ndVar;
                    view5 = view3;
                    linkedHashMap2 = linkedHashMap;
                    arrayList7 = arrayList3;
                } else {
                    Object objU = gu1Var.u(gu1Var.f(qu0_c3.g()));
                    ArrayList arrayListU = sk4_c2.g().U();
                    arrayListU.getClass();
                    ArrayList arrayListU2 = sk4_c.g().U();
                    arrayListU2.getClass();
                    ArrayList arrayListV = sk4_c.g().V();
                    arrayListV.getClass();
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    int size3 = arrayListV.size();
                    View view7 = view5;
                    int i4 = 0;
                    while (i4 < size3) {
                        int i5 = size3;
                        int iIndexOf = arrayListU.indexOf(arrayListV.get(i4));
                        ArrayList arrayList8 = arrayListV;
                        if (iIndexOf != -1) {
                            arrayListU.set(iIndexOf, arrayListU2.get(i4));
                        }
                        i4++;
                        size3 = i5;
                        arrayListV = arrayList8;
                    }
                    ArrayList arrayListV2 = sk4_c2.g().V();
                    arrayListV2.getClass();
                    if (z) {
                        sk4_c.g().y();
                        sk4_c2.g().B();
                        ep3VarA = q45.a((Object) null, (Object) null);
                    } else {
                        sk4_c.g().B();
                        sk4_c2.g().y();
                        ep3VarA = q45.a((Object) null, (Object) null);
                    }
                    ch5.a(ep3VarA.component1());
                    ch5.a(ep3VarA.component2());
                    int i6 = 0;
                    for (int size4 = arrayListU.size(); i6 < size4; size4 = size4) {
                        ndVar.put((String) arrayListU.get(i6), (String) arrayListV2.get(i6));
                        i6++;
                    }
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        int i7 = 0;
                        for (int size5 = arrayListV2.size(); i7 < size5; size5 = size5) {
                            Object obj9 = arrayListV2.get(i7);
                            Log.v("FragmentManager", "Name: " + ((String) obj9));
                            i7++;
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        int i8 = 0;
                        for (int size6 = arrayListU.size(); i8 < size6; size6 = size6) {
                            Object obj10 = arrayListU.get(i8);
                            Log.v("FragmentManager", "Name: " + ((String) obj10));
                            i8++;
                        }
                    }
                    nd ndVar2 = new nd();
                    View view8 = sk4_c.g().I;
                    view8.getClass();
                    this.D(ndVar2, view8);
                    ndVar2.n(arrayListU);
                    ndVar.n(ndVar2.keySet());
                    nd ndVar3 = new nd();
                    View view9 = sk4_c2.g().I;
                    view9.getClass();
                    this.D(ndVar3, view9);
                    ndVar3.n(arrayListV2);
                    ndVar3.n(ndVar.values());
                    eu1.c(ndVar, ndVar3);
                    Set setKeySet = ndVar.keySet();
                    setKeySet.getClass();
                    this.E(ndVar2, setKeySet);
                    Collection collectionValues = ndVar.values();
                    collectionValues.getClass();
                    this.E(ndVar3, collectionValues);
                    if (ndVar.isEmpty()) {
                        arrayList6.clear();
                        arrayList7.clear();
                        view6 = view;
                        linkedHashMap2 = linkedHashMap3;
                        view5 = view7;
                        obj8 = null;
                    } else {
                        nd ndVar4 = ndVar;
                        eu1.a(sk4_c2.g(), sk4_c.g(), z, ndVar2, true);
                        sm3.a(this.o(), new mu0(sk4_c2, sk4_c, z, ndVar3));
                        arrayList6.addAll(ndVar2.values());
                        if (arrayListU.isEmpty()) {
                            i = 0;
                        } else {
                            i = 0;
                            View view10 = (View) ndVar2.get((String) arrayListU.get(0));
                            gu1Var.p(objU, view10);
                            view = view10;
                        }
                        arrayList7.addAll(ndVar3.values());
                        if (!arrayListV2.isEmpty() && (view4 = (View) ndVar3.get((String) arrayListV2.get(i))) != null) {
                            sm3.a(this.o(), new nu0(gu1Var, view4, rect));
                            z2 = true;
                        }
                        view3 = view7;
                        gu1Var.s(objU, view3, arrayList6);
                        ArrayList arrayList9 = arrayList7;
                        gu1Var.n(objU, null, null, null, null, objU, arrayList9);
                        arrayList3 = arrayList9;
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap = linkedHashMap3;
                        linkedHashMap.put(sk4_c, bool);
                        linkedHashMap.put(sk4_c2, bool);
                        obj8 = objU;
                        view6 = view;
                        ndVar = ndVar4;
                        arrayList6 = arrayList6;
                        view5 = view3;
                        linkedHashMap2 = linkedHashMap;
                        arrayList7 = arrayList3;
                    }
                }
            }
            ArrayList arrayList10 = arrayList7;
            nd ndVar5 = ndVar;
            boolean z3 = true;
            LinkedHashMap linkedHashMap4 = linkedHashMap2;
            View view11 = view5;
            ArrayList arrayList11 = arrayList6;
            ArrayList arrayList12 = new ArrayList();
            Iterator it3 = list.iterator();
            Object objK = null;
            Object objK2 = null;
            while (it3.hasNext()) {
                qu0$c qu0_c4 = (qu0$c) it3.next();
                if (qu0_c4.d()) {
                    linkedHashMap4.put(qu0_c4.b(), Boolean.FALSE);
                    qu0_c4.a();
                } else {
                    Object objF = gu1Var.f(qu0_c4.h());
                    sk4$c sk4_cB = qu0_c4.b();
                    boolean z4 = obj != null && (sk4_cB == sk4_c || sk4_cB == sk4_c2);
                    if (objF != null) {
                        it3 = it3;
                        ArrayList arrayList13 = new ArrayList();
                        Object obj11 = objK;
                        View view12 = sk4_cB.g().I;
                        view12.getClass();
                        this.C(arrayList13, view12);
                        if (z4) {
                            if (sk4_cB == sk4_c) {
                                arrayList13.removeAll(pf0.n0(arrayList11));
                            } else {
                                arrayList13.removeAll(pf0.n0(arrayList10));
                            }
                        }
                        if (arrayList13.isEmpty()) {
                            gu1Var.a(objF, view11);
                            arrayList = arrayList10;
                            obj3 = objF;
                            str = str;
                            obj2 = objK2;
                            sk4_c3 = sk4_cB;
                            view2 = view;
                            z3 = true;
                            arrayList11 = arrayList11;
                            arrayList2 = arrayList13;
                            obj = obj;
                            obj4 = obj11;
                            view11 = view11;
                            linkedHashMap4 = linkedHashMap4;
                        } else {
                            gu1Var.b(objF, arrayList13);
                            View view13 = view;
                            arrayList11 = arrayList11;
                            obj = obj;
                            arrayList = arrayList10;
                            view2 = view13;
                            str = str;
                            obj2 = objK2;
                            z3 = true;
                            obj3 = objF;
                            arrayList2 = arrayList13;
                            obj4 = obj11;
                            view11 = view11;
                            linkedHashMap4 = linkedHashMap4;
                            gu1Var.n(obj3, objF, arrayList2, null, null, null, null);
                            if (sk4_cB.f() == sk4$c$b.GONE) {
                                sk4_c3 = sk4_cB;
                                list2.remove(sk4_c3);
                                ArrayList arrayList14 = new ArrayList(arrayList2);
                                arrayList14.remove(sk4_c3.g().I);
                                gu1Var.m(obj3, sk4_c3.g().I, arrayList14);
                                sm3.a(o(), new ou0(arrayList2));
                            } else {
                                sk4_c3 = sk4_cB;
                            }
                        }
                        if (sk4_c3.f() == sk4$c$b.VISIBLE) {
                            arrayList12.addAll(arrayList2);
                            if (z2) {
                                gu1Var.o(obj3, rect);
                            }
                        } else {
                            gu1Var.p(obj3, view2);
                        }
                        linkedHashMap4.put(sk4_c3, Boolean.TRUE);
                        if (qu0_c4.j()) {
                            objK = gu1Var.k(obj4, obj3, null);
                            objK2 = obj2;
                        } else {
                            objK2 = gu1Var.k(obj2, obj3, null);
                            objK = obj4;
                        }
                        view = view2;
                        arrayList10 = arrayList;
                    } else if (!z4) {
                        linkedHashMap4.put(sk4_cB, Boolean.FALSE);
                        qu0_c4.a();
                    }
                }
                z3 = true;
            }
            ArrayList arrayList15 = arrayList11;
            ArrayList arrayList16 = arrayList10;
            linkedHashMap2 = linkedHashMap4;
            boolean z5 = z3;
            String str3 = str;
            Object obj12 = obj;
            Object objJ = gu1Var.j(objK, objK2, obj12);
            if (objJ != null) {
                ArrayList arrayList17 = new ArrayList();
                for (Object obj13 : list) {
                    if (!((qu0$c) obj13).d()) {
                        arrayList17.add(obj13);
                    }
                }
                int size7 = arrayList17.size();
                int i9 = 0;
                while (i9 < size7) {
                    Object obj14 = arrayList17.get(i9);
                    i9++;
                    qu0$c qu0_c5 = (qu0$c) obj14;
                    Object objH2 = qu0_c5.h();
                    sk4$c sk4_cB2 = qu0_c5.b();
                    boolean z6 = (obj12 == null || !(sk4_cB2 == sk4_c || sk4_cB2 == sk4_c2)) ? false : z5;
                    if (objH2 == null && !z6) {
                        str2 = str3;
                    } else if (va5.O(o())) {
                        str2 = str3;
                        gu1Var.q(qu0_c5.b().g(), objJ, qu0_c5.c(), new pu0(qu0_c5, sk4_cB2));
                    } else {
                        if (qt1.G0(2)) {
                            str2 = str3;
                            Log.v(str2, "SpecialEffectsController: Container " + o() + " has not been laid out. Completing operation " + sk4_cB2);
                        } else {
                            str2 = str3;
                        }
                        qu0_c5.a();
                    }
                    str3 = str2;
                }
                String str4 = str3;
                if (va5.O(o())) {
                    eu1.d(arrayList12, 4);
                    ArrayList arrayListL = gu1Var.l(arrayList16);
                    if (qt1.G0(2)) {
                        Log.v(str4, ">>>>> Beginning transition <<<<<");
                        Log.v(str4, ">>>>> SharedElementFirstOutViews <<<<<");
                        int size8 = arrayList15.size();
                        int i10 = 0;
                        while (i10 < size8) {
                            Object obj15 = arrayList15.get(i10);
                            i10++;
                            obj15.getClass();
                            View view14 = (View) obj15;
                            Log.v(str4, "View: " + view14 + " Name: " + va5.F(view14));
                        }
                        Log.v(str4, ">>>>> SharedElementLastInViews <<<<<");
                        int size9 = arrayList16.size();
                        int i11 = 0;
                        while (i11 < size9) {
                            Object obj16 = arrayList16.get(i11);
                            i11++;
                            obj16.getClass();
                            View view15 = (View) obj16;
                            Log.v(str4, "View: " + view15 + " Name: " + va5.F(view15));
                        }
                    }
                    gu1Var.c(o(), objJ);
                    gu1Var.r(o(), arrayList15, arrayList16, arrayListL, ndVar5);
                    eu1.d(arrayList12, 0);
                    gu1Var.t(obj12, arrayList15, arrayList16);
                    return linkedHashMap2;
                }
            }
        }
        return linkedHashMap2;
    }

    public final void H(List list) {
        ws1 ws1VarG = ((sk4$c) pf0.d0(list)).g();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sk4$c sk4_c = (sk4$c) it.next();
            sk4_c.g().L.c = ws1VarG.L.c;
            sk4_c.g().L.d = ws1VarG.L.d;
            sk4_c.g().L.e = ws1VarG.L.e;
            sk4_c.g().L.f = ws1VarG.L.f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ce  */
    @Override // defpackage.sk4
    public void h(List list, boolean z) {
        Object obj;
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            sk4$c sk4_c = (sk4$c) next;
            sk4$c$b$a sk4_c_b_a = sk4$c$b.Companion;
            View view = sk4_c.g().I;
            view.getClass();
            sk4$c$b sk4_c_bA = sk4_c_b_a.a(view);
            sk4$c$b sk4_c_b = sk4$c$b.VISIBLE;
            if (sk4_c_bA == sk4_c_b && sk4_c.f() != sk4_c_b) {
                break;
            }
        }
        sk4$c sk4_c2 = (sk4$c) next;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            sk4$c sk4_c3 = (sk4$c) objPrevious;
            sk4$c$b$a sk4_c_b_a2 = sk4$c$b.Companion;
            View view2 = sk4_c3.g().I;
            view2.getClass();
            sk4$c$b sk4_c_bA2 = sk4_c_b_a2.a(view2);
            sk4$c$b sk4_c_b2 = sk4$c$b.VISIBLE;
            if (sk4_c_bA2 != sk4_c_b2 && sk4_c3.f() == sk4_c_b2) {
                obj = objPrevious;
                break;
            }
        }
        sk4$c sk4_c4 = (sk4$c) obj;
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Executing operations from " + sk4_c2 + " to " + sk4_c4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listL0 = pf0.l0(list);
        H(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            sk4$c sk4_c5 = (sk4$c) it2.next();
            d70 d70Var = new d70();
            sk4_c5.k(d70Var);
            arrayList.add(new qu0$a(sk4_c5, d70Var, z));
            d70 d70Var2 = new d70();
            sk4_c5.k(d70Var2);
            boolean z2 = false;
            if (z) {
                if (sk4_c5 == sk4_c2) {
                    z2 = true;
                }
            } else if (sk4_c5 == sk4_c4) {
                z2 = true;
            }
            arrayList2.add(new qu0$c(sk4_c5, d70Var2, z, z2));
            sk4_c5.b(new ju0(listL0, sk4_c5, this));
        }
        Map mapG = G(arrayList2, listL0, z, sk4_c2, sk4_c4);
        F(arrayList, listL0, mapG.containsValue(Boolean.TRUE), mapG);
        Iterator it3 = listL0.iterator();
        while (it3.hasNext()) {
            B((sk4$c) it3.next());
        }
        listL0.clear();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + sk4_c2 + " to " + sk4_c4);
        }
    }
}
