package defpackage;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d90$b {
    public static final int[] A;
    public static final boolean[] B;
    public static final int[] C;
    public static final int[] D;
    public static final int[] E;
    public static final int[] F;
    public static final int v = h(2, 2, 2, 0);
    public static final int w;
    public static final int x;
    public static final int[] y;
    public static final int[] z;
    public final List a = new ArrayList();
    public final SpannableStringBuilder b = new SpannableStringBuilder();
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;

    static {
        int iH = h(0, 0, 0, 0);
        w = iH;
        int iH2 = h(0, 0, 0, 3);
        x = iH2;
        y = new int[]{0, 0, 0, 0, 0, 2, 0};
        z = new int[]{0, 0, 0, 0, 0, 0, 2};
        A = new int[]{3, 3, 3, 3, 3, 3, 1};
        B = new boolean[]{false, false, false, true, true, true, false};
        C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
        D = new int[]{0, 1, 2, 3, 4, 3, 4};
        E = new int[]{0, 0, 0, 0, 0, 3, 3};
        F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
    }

    public d90$b() {
        l();
    }

    public static int g(int i, int i2, int i3) {
        return h(i, i2, i3, 0);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public static int h(int i, int i2, int i3, int i4) {
        int i5;
        fw3.l(i, 4);
        fw3.l(i2, 4);
        fw3.l(i3, 4);
        fw3.l(i4, 4);
        if (i4 == 0 || i4 == 1) {
            i5 = 255;
        } else if (i4 == 2) {
            i5 = 127;
        } else if (i4 != 3) {
            i5 = 255;
        } else {
            i5 = 0;
        }
        return Color.argb(i5, i > 1 ? 255 : 0, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0);
    }

    public void a(char c) {
        if (c != '\n') {
            this.b.append(c);
            return;
        }
        this.a.add(d());
        this.b.clear();
        if (this.o != -1) {
            this.o = 0;
        }
        if (this.p != -1) {
            this.p = 0;
        }
        if (this.q != -1) {
            this.q = 0;
        }
        if (this.s != -1) {
            this.s = 0;
        }
        while (true) {
            if (this.a.size() < this.j && this.a.size() < 15) {
                this.u = this.a.size();
                return;
            }
            this.a.remove(0);
        }
    }

    public void b() {
        int length = this.b.length();
        if (length > 0) {
            this.b.delete(length - 1, length);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: No SSA var for result arg: (r9 I:??) from 0x0099: PHI (r9 I:??) = (r9v7 boolean) binds: [B:42:0x0098] A[DONT_GENERATE, DONT_INLINE, REMOVE]
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:517)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:96)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:134)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.processIfRequested(IfRegionVisitor.java:36)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:56)
        */
    public defpackage.d90$a c() {
        /*
            r12 = this;
            boolean r0 = r12.j()
            if (r0 == 0) goto L8
            r12 = 0
            return r12
        L8:
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>()
            r0 = 0
            r2 = r0
        Lf:
            java.util.List r3 = r12.a
            int r3 = r3.size()
            if (r2 >= r3) goto L2a
            java.util.List r3 = r12.a
            java.lang.Object r3 = r3.get(r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r1.append(r3)
            r3 = 10
            r1.append(r3)
            int r2 = r2 + 1
            goto Lf
        L2a:
            android.text.SpannableString r2 = r12.d()
            r1.append(r2)
            int r2 = r12.k
            r3 = 2
            r4 = 3
            r5 = 1
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L4b
            if (r2 == r3) goto L48
            if (r2 != r4) goto L3f
            goto L4e
        L3f:
            java.lang.String r0 = "Unexpected justification value: "
            int r12 = r12.k
            wk5.a(r0, r12)
            r12 = 0
            return r12
        L48:
            android.text.Layout$Alignment r2 = android.text.Layout$Alignment.ALIGN_CENTER
            goto L50
        L4b:
            android.text.Layout$Alignment r2 = android.text.Layout$Alignment.ALIGN_OPPOSITE
            goto L50
        L4e:
            android.text.Layout$Alignment r2 = android.text.Layout$Alignment.ALIGN_NORMAL
        L50:
            boolean r6 = r12.f
            int r7 = r12.h
            if (r6 == 0) goto L5f
            float r6 = (float) r7
            r7 = 1120272384(0x42c60000, float:99.0)
            float r6 = r6 / r7
            int r8 = r12.g
            float r8 = (float) r8
            float r8 = r8 / r7
            goto L6a
        L5f:
            float r6 = (float) r7
            r7 = 1129381888(0x43510000, float:209.0)
            float r6 = r6 / r7
            int r7 = r12.g
            float r7 = (float) r7
            r8 = 1116995584(0x42940000, float:74.0)
            float r8 = r7 / r8
        L6a:
            r7 = 1063675494(0x3f666666, float:0.9)
            float r6 = r6 * r7
            r9 = 1028443341(0x3d4ccccd, float:0.05)
            float r6 = r6 + r9
            float r8 = r8 * r7
            float r8 = r8 + r9
            int r7 = r12.i
            int r9 = r7 / 3
            if (r9 != 0) goto L7d
            r9 = r5
            r5 = r0
            goto L85
        L7d:
            int r9 = r7 / 3
            if (r9 != r5) goto L83
            r9 = r5
            goto L85
        L83:
            r9 = r5
            r5 = r3
        L85:
            int r10 = r7 % 3
            if (r10 != 0) goto L8b
            r7 = r0
            goto L91
        L8b:
            int r7 = r7 % r4
            if (r7 != r9) goto L90
            r7 = r9
            goto L91
        L90:
            r7 = r3
        L91:
            int r3 = r12.n
            int r4 = defpackage.d90$b.w
            if (r3 == r4) goto L98
            goto L99
        L98:
            r9 = r0
        L99:
            d90$a r0 = new d90$a
            int r10 = r12.n
            int r11 = r12.e
            r4 = 0
            r3 = r8
            r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d90$b.c():d90$a");
    }

    public SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.o, length, 33);
            }
            if (this.p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.p, length, 33);
            }
            if (this.q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.r), this.q, length, 33);
            }
            if (this.s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.t), this.s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public void e() {
        this.a.clear();
        this.b.clear();
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.s = -1;
        this.u = 0;
    }

    public void f(boolean z2, int i, boolean z3, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.c = true;
        this.d = z2;
        this.e = i;
        this.f = z3;
        this.g = i2;
        this.h = i3;
        this.i = i5;
        int i8 = i4 + 1;
        if (this.j != i8) {
            this.j = i8;
            while (true) {
                if (this.a.size() < this.j && this.a.size() < 15) {
                    break;
                } else {
                    this.a.remove(0);
                }
            }
        }
        if (i6 != 0 && this.l != i6) {
            this.l = i6;
            int i9 = i6 - 1;
            q(C[i9], x, B[i9], 0, z[i9], A[i9], y[i9]);
        }
        if (i7 == 0 || this.m == i7) {
            return;
        }
        this.m = i7;
        int i10 = i7 - 1;
        m(0, 1, 1, false, false, E[i10], D[i10]);
        n(v, F[i10], w);
    }

    public boolean i() {
        return this.c;
    }

    public boolean j() {
        if (i()) {
            return this.a.isEmpty() && this.b.length() == 0;
        }
        return true;
    }

    public boolean k() {
        return this.d;
    }

    public void l() {
        e();
        this.c = false;
        this.d = false;
        this.e = 4;
        this.f = false;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 15;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        int i = w;
        this.n = i;
        this.r = v;
        this.t = i;
    }

    public void m(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
        if (this.o != -1) {
            if (!z2) {
                this.b.setSpan(new StyleSpan(2), this.o, this.b.length(), 33);
                this.o = -1;
            }
        } else if (z2) {
            this.o = this.b.length();
        }
        if (this.p == -1) {
            if (z3) {
                this.p = this.b.length();
            }
        } else {
            if (z3) {
                return;
            }
            this.b.setSpan(new UnderlineSpan(), this.p, this.b.length(), 33);
            this.p = -1;
        }
    }

    public void n(int i, int i2, int i3) {
        if (this.q != -1 && this.r != i) {
            this.b.setSpan(new ForegroundColorSpan(this.r), this.q, this.b.length(), 33);
        }
        if (i != v) {
            this.q = this.b.length();
            this.r = i;
        }
        if (this.s != -1 && this.t != i2) {
            this.b.setSpan(new BackgroundColorSpan(this.t), this.s, this.b.length(), 33);
        }
        if (i2 != w) {
            this.s = this.b.length();
            this.t = i2;
        }
    }

    public void o(int i, int i2) {
        if (this.u != i) {
            a('\n');
        }
        this.u = i;
    }

    public void p(boolean z2) {
        this.d = z2;
    }

    public void q(int i, int i2, boolean z2, int i3, int i4, int i5, int i6) {
        this.n = i;
        this.k = i6;
    }
}
