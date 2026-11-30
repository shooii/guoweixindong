package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class lf4 {
    public final vb5 a;
    public final List b;
    public final Range c;
    public final Set d;
    public final List e;
    public final List f;
    public final int g;
    public yj0 h;
    public Executor i;

    public lf4(List list, vb5 vb5Var, List list2, Range range, Set set, List list3) {
        list.getClass();
        list2.getClass();
        range.getClass();
        set.getClass();
        list3.getClass();
        this.a = vb5Var;
        this.b = list2;
        this.c = range;
        this.d = set;
        this.e = list3;
        this.f = pf0.P(list);
        this.h = new jf4();
        ScheduledExecutorService scheduledExecutorServiceC = b70.c();
        scheduledExecutorServiceC.getClass();
        this.i = scheduledExecutorServiceC;
        o();
        n();
    }

    public final List b() {
        return this.b;
    }

    public final yj0 c() {
        return this.h;
    }

    public final Executor d() {
        return this.i;
    }

    public final Range e() {
        return this.c;
    }

    public final List f() {
        return this.e;
    }

    public final Set g() {
        return this.d;
    }

    public int h() {
        return this.g;
    }

    public final String i(c75 c75Var) {
        if (c75Var instanceof ww3) {
            return "Preview";
        }
        if (c75Var instanceof i62) {
            return "ImageCapture";
        }
        return q60.d0(c75Var) ? "VideoCapture" : "UseCase";
    }

    public final List j() {
        return this.f;
    }

    public final vb5 k() {
        return this.a;
    }

    public abstract boolean l();

    public final void m(c75 c75Var) {
        String str;
        String str2;
        String str3;
        String strI = i(c75Var);
        li1 li1VarA = l75.Companion.a(c75Var);
        if (li1VarA == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("A ");
        li1VarA.getClass();
        sb.append(li1VarA.name());
        sb.append(" value is set to ");
        sb.append(strI);
        sb.append(" despite using feature groups. Do not use APIs like ");
        sb.append(strI);
        sb.append(".Builder.");
        int[] iArr = lf4$a.a;
        int i = iArr[li1VarA.ordinal()];
        if (i == 1) {
            str = "setDynamicRange";
        } else if (i == 2) {
            str = "setTargetFrameRateRange";
        } else if (i == 3) {
            str = q60.d0(c75Var) ? "setVideoStabilizationEnabled" : "setPreviewStabilizationEnabled";
        } else {
            if (i != 4) {
                throw new a53();
            }
            str = "setOutputFormat";
        }
        sb.append(str);
        sb.append(" while using feature groups. If ");
        int i2 = iArr[li1VarA.ordinal()];
        if (i2 == 1) {
            str2 = "HDR";
        } else if (i2 == 2) {
            str2 = "60 FPS";
        } else if (i2 == 3) {
            str2 = "stabilization";
        } else {
            if (i2 != 4) {
                throw new a53();
            }
            str2 = "JPEG_R output format";
        }
        sb.append(str2);
        sb.append(" is required, instead set ");
        int i3 = iArr[li1VarA.ordinal()];
        if (i3 == 1) {
            str3 = "GroupableFeature.HDR_HLG10";
        } else if (i3 == 2) {
            str3 = "GroupableFeature.FPS_60";
        } else if (i3 == 3) {
            str3 = "GroupableFeature.PREVIEW_STABILIZATION";
        } else {
            if (i3 != 4) {
                throw new a53();
            }
            str3 = "GroupableFeature.IMAGE_ULTRA_HDR";
        }
        sb.append(str3);
        sb.append(" as either a required or preferred feature.");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void n() {
        if (this.d.isEmpty() && this.e.isEmpty()) {
            return;
        }
        p();
        if (pf0.P(this.e).size() != this.e.size()) {
            u42.a("Duplicate values in preferredFeatures(", this.e, 41);
            return;
        }
        Set setX = pf0.X(this.d, this.e);
        if (!setX.isEmpty()) {
            ra0.a("requiredFeatures and preferredFeatures have duplicate values: ", setX);
            return;
        }
        for (c75 c75Var : this.f) {
            if (l75.Companion.b(c75Var) == l75.UNDEFINED) {
                v75.a(c75Var, " is not supported with feature group");
                return;
            }
            m(c75Var);
        }
        if (this.b.isEmpty()) {
            return;
        }
        xm5.a("Effects aren't supported with feature group yet");
    }

    public final void o() {
        if (nc2.a(this.c, nn4.a)) {
            return;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            if (((c75) it.next()).e().b0()) {
                xm5.a("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                return;
            }
        }
    }

    public final void p() {
        Set set = this.d;
        ArrayList arrayList = new ArrayList(if0.u(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((wy1) it.next()).b());
        }
        for (li1 li1Var : pf0.P(arrayList)) {
            Set set2 = this.d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set2) {
                if (((wy1) obj).b() == li1Var) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 1) {
                ra0.a("requiredFeatures has conflicting feature values: ", arrayList2);
                return;
            }
        }
    }

    public static void a(Set set) {
    }

    public /* synthetic */ lf4(List list, vb5 vb5Var, List list2, Range range, Set set, List list3, int i, ts0 ts0Var) {
        this(list, (i & 2) != 0 ? null : vb5Var, (i & 4) != 0 ? hf0.k() : list2, (i & 8) != 0 ? nn4.a : range, (i & 16) != 0 ? uf4.d() : set, (i & 32) != 0 ? hf0.k() : list3);
    }
}
