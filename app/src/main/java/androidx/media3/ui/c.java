package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View$OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$h;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import defpackage.a14;
import defpackage.a24;
import defpackage.bv3;
import defpackage.c24;
import defpackage.d04;
import defpackage.dc5;
import defpackage.f25;
import defpackage.f85;
import defpackage.fu2;
import defpackage.fu3;
import defpackage.gu3;
import defpackage.hu3;
import defpackage.iu3;
import defpackage.iz4;
import defpackage.iz4$b;
import defpackage.iz4$c;
import defpackage.k74;
import defpackage.l24;
import defpackage.o25;
import defpackage.o25$a;
import defpackage.q04;
import defpackage.q14;
import defpackage.qh;
import defpackage.s14;
import defpackage.t14;
import defpackage.v04;
import defpackage.w24;
import defpackage.yv0;
import defpackage.zr1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends FrameLayout {
    public static final float[] K0;
    public final ImageView A;
    public int A0;
    public final ImageView B;
    public boolean B0;
    public final ImageView C;
    public int C0;
    public final ImageView D;
    public int D0;
    public final ImageView E;
    public long[] E0;
    public final ImageView F;
    public boolean[] F0;
    public final View G;
    public long[] G0;
    public final View H;
    public boolean[] H0;
    public final View I;
    public long I0;
    public final TextView J;
    public boolean J0;
    public final TextView K;
    public final e L;
    public final StringBuilder M;
    public final Formatter N;
    public final iz4$b O;
    public final iz4$c P;
    public final Runnable Q;
    public final Drawable R;
    public final Drawable S;
    public final Drawable T;
    public final Drawable U;
    public final Drawable V;
    public final String W;
    public final bv3 a;
    public final Resources b;
    public final Handler c;
    public final String c0;
    public final c$c d;
    public final String d0;
    public final Class e;
    public final Drawable e0;
    public final Method f;
    public final Drawable f0;
    public final Method g;
    public final float g0;
    public final Class h;
    public final float h0;
    public final Method i;
    public final String i0;
    public final Method j;
    public final String j0;
    public final CopyOnWriteArrayList k;
    public final Drawable k0;
    public final RecyclerView l;
    public final Drawable l0;
    public final c$h m;
    public final String m0;
    public final c$e n;
    public final String n0;
    public final c$j o;
    public final Drawable o0;
    public final c$b p;
    public final Drawable p0;
    public final f25 q;
    public final String q0;
    public final PopupWindow r;
    public final String r0;
    public final int s;
    public fu3 s0;
    public final ImageView t;
    public c$d t0;
    public final ImageView u;
    public boolean u0;
    public final ImageView v;
    public boolean v0;
    public final View w;
    public boolean w0;
    public final View x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public final TextView z;
    public boolean z0;

    static {
        fu2.a("media3.ui");
        K0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:36:0x0281  */
    /* JADX WARN: Code duplicated, block: B:39:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0307  */
    /* JADX WARN: Code duplicated, block: B:51:0x0355  */
    /* JADX WARN: Code duplicated, block: B:53:0x0375  */
    /* JADX WARN: Code duplicated, block: B:56:0x0392  */
    /* JADX WARN: Code duplicated, block: B:59:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x03df  */
    /* JADX WARN: Code duplicated, block: B:66:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:68:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:69:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0416  */
    /* JADX WARN: Code duplicated, block: B:76:0x0423  */
    /* JADX WARN: Code duplicated, block: B:78:0x0426  */
    /* JADX WARN: Code duplicated, block: B:79:0x042e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0436  */
    /* JADX WARN: Code duplicated, block: B:85:0x0447  */
    /* JADX WARN: Code duplicated, block: B:88:0x0458  */
    /* JADX WARN: Code duplicated, block: B:91:0x047f  */
    /* JADX WARN: Code duplicated, block: B:94:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:95:0x05f0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.media3.ui.e] */
    public c(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) throws NoSuchMethodException {
        c cVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i12;
        int i13;
        boolean z5;
        boolean z6;
        boolean z7;
        int resourceId;
        int i14;
        boolean z8;
        String str;
        Class<ExoPlayer> cls;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Class<?> cls2;
        Method method5;
        ImageView imageView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        e eVar;
        View viewFindViewById4;
        ImageView imageView2;
        Context context2;
        c cVar2;
        boolean z9;
        Resources resources;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        Typeface typefaceG;
        ImageView imageView6;
        TextView textView;
        View view;
        ImageView imageView7;
        TextView textView2;
        View view2;
        ImageView imageView8;
        ImageView imageView9;
        ImageView imageView10;
        boolean z10;
        super(context, attributeSet, i);
        Class cls3 = Boolean.TYPE;
        int resourceId2 = t14.a;
        int resourceId3 = v04.g;
        int i15 = v04.f;
        int i16 = v04.e;
        int i17 = v04.n;
        int i18 = v04.h;
        int i19 = v04.o;
        int i20 = v04.d;
        int i21 = v04.c;
        int i22 = v04.j;
        int i23 = v04.k;
        int i24 = v04.i;
        String str2 = "isScrubbingModeEnabled";
        int i25 = v04.m;
        int i26 = v04.l;
        int i27 = v04.r;
        int resourceId4 = v04.q;
        int i28 = v04.s;
        this.x0 = true;
        this.A0 = 5000;
        this.D0 = 0;
        this.C0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, w24.r, i, 0);
            try {
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(w24.t, resourceId2);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(w24.z, resourceId3);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(w24.y, i15);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(w24.x, i16);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(w24.u, i17);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(w24.A, i18);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(w24.F, i19);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(w24.w, i20);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(w24.v, i21);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(w24.C, i22);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(w24.D, i23);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(w24.B, i24);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(w24.P, i25);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(w24.O, i26);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(w24.R, i27);
                resourceId4 = typedArrayObtainStyledAttributes.getResourceId(w24.Q, resourceId4);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(w24.U, i28);
                cVar = this;
                cVar.A0 = typedArrayObtainStyledAttributes.getInt(w24.M, cVar.A0);
                cVar.D0 = d0(typedArrayObtainStyledAttributes, cVar.D0);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(w24.J, true);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(w24.G, true);
                z2 = typedArrayObtainStyledAttributes.getBoolean(w24.I, true);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(w24.H, true);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(w24.K, false);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(w24.L, false);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(w24.N, false);
                cVar.B0 = typedArrayObtainStyledAttributes.getBoolean(w24.T, false);
                cVar.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(w24.S, cVar.C0));
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(w24.s, true);
                typedArrayObtainStyledAttributes.recycle();
                z8 = z17;
                i14 = resourceId12;
                i3 = resourceId5;
                i4 = resourceId13;
                i5 = resourceId6;
                i6 = resourceId10;
                i7 = resourceId7;
                i8 = resourceId11;
                i9 = resourceId8;
                i10 = resourceId9;
                z3 = z11;
                z7 = z14;
                z4 = z12;
                z = z13;
                i2 = resourceId17;
                z5 = z16;
                i13 = resourceId14;
                i11 = resourceId16;
                z6 = z15;
                i12 = resourceId15;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            cVar = this;
            i2 = i27;
            i3 = i15;
            i4 = i23;
            i5 = i16;
            i6 = i20;
            i7 = i17;
            i8 = i21;
            i9 = i18;
            i10 = i19;
            i11 = i26;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i12 = i25;
            i13 = i24;
            z5 = false;
            z6 = false;
            z7 = false;
            resourceId = i28;
            i14 = i22;
            z8 = true;
        }
        LayoutInflater.from(context).inflate(resourceId2, cVar);
        cVar.setDescendantFocusability(262144);
        cVar.d = new c$c(cVar, null);
        cVar.k = new CopyOnWriteArrayList();
        cVar.O = new iz4$b();
        cVar.P = new iz4$c();
        StringBuilder sb = new StringBuilder();
        cVar.M = sb;
        int i29 = i2;
        cVar.N = new Formatter(sb, Locale.getDefault());
        cVar.E0 = new long[0];
        cVar.F0 = new boolean[0];
        cVar.G0 = new long[0];
        cVar.H0 = new boolean[0];
        cVar.Q = new gu3(cVar);
        try {
            cls = ExoPlayer.class;
            int i30 = ExoPlayer.a;
            try {
                Class<?>[] clsArr = {cls3};
                str = "setScrubbingModeEnabled";
                try {
                    method = cls.getMethod(str, clsArr);
                    str2 = str2;
                    try {
                        method2 = cls.getMethod(str2, null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        method2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                    method = null;
                    method2 = null;
                    Method method6 = method;
                    cVar.e = cls;
                    cVar.f = method6;
                    cVar.g = method2;
                    cls2 = Class.forName("androidx.media3.transformer.CompositionPlayer");
                    try {
                        method4 = cls2.getMethod(str, cls3);
                        method3 = null;
                        method5 = cls2.getMethod(str2, null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                        method3 = null;
                        method4 = null;
                    }
                    cVar.h = cls2;
                    cVar.i = method4;
                    cVar.j = method5;
                    cVar.J = (TextView) cVar.findViewById(q14.m);
                    cVar.K = (TextView) cVar.findViewById(q14.F);
                    imageView = (ImageView) cVar.findViewById(q14.Q);
                    cVar.D = imageView;
                    if (imageView != null) {
                        imageView.setOnClickListener(cVar.d);
                    }
                    ImageView imageView11 = (ImageView) cVar.findViewById(q14.s);
                    cVar.E = imageView11;
                    h0(imageView11, new hu3(cVar));
                    ImageView imageView12 = (ImageView) cVar.findViewById(q14.y);
                    cVar.F = imageView12;
                    h0(imageView12, new hu3(cVar));
                    viewFindViewById = cVar.findViewById(q14.M);
                    cVar.G = viewFindViewById;
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(cVar.d);
                    }
                    viewFindViewById2 = cVar.findViewById(q14.E);
                    cVar.H = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(cVar.d);
                    }
                    viewFindViewById3 = cVar.findViewById(q14.c);
                    cVar.I = viewFindViewById3;
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setOnClickListener(cVar.d);
                    }
                    eVar = (e) cVar.findViewById(q14.H);
                    viewFindViewById4 = cVar.findViewById(q14.I);
                    if (eVar != null) {
                        cVar.L = eVar;
                        context2 = context;
                        imageView2 = imageView;
                        cVar2 = cVar;
                        z9 = false;
                    } else if (viewFindViewById4 != null) {
                        context2 = context;
                        imageView2 = imageView;
                        cVar2 = this;
                        z9 = false;
                        b bVar = new b(context2, null, 0, attributeSet2, l24.a);
                        bVar.setId(q14.H);
                        bVar.setLayoutParams(viewFindViewById4.getLayoutParams());
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
                        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
                        viewGroup.removeView(viewFindViewById4);
                        viewGroup.addView(bVar, iIndexOfChild);
                        cVar2.L = bVar;
                        eVar = bVar;
                    } else {
                        imageView2 = imageView;
                        ?? r5 = method3;
                        context2 = context;
                        cVar2 = cVar;
                        z9 = false;
                        cVar2.L = r5;
                        eVar = null;
                    }
                    if (eVar != null) {
                        eVar.a(cVar2.d);
                    }
                    cVar2.c = f85.z();
                    resources = context2.getResources();
                    cVar2.b = resources;
                    imageView3 = (ImageView) cVar2.findViewById(q14.D);
                    cVar2.v = imageView3;
                    if (imageView3 != null) {
                        imageView3.setOnClickListener(cVar2.d);
                    }
                    imageView4 = (ImageView) cVar2.findViewById(q14.G);
                    cVar2.t = imageView4;
                    if (imageView4 != null) {
                        imageView4.setImageDrawable(f85.W(context2, resources, i9));
                        imageView4.setOnClickListener(cVar2.d);
                    }
                    imageView5 = (ImageView) cVar2.findViewById(q14.z);
                    cVar2.u = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(f85.W(context2, resources, i5));
                        imageView5.setOnClickListener(cVar2.d);
                    }
                    typefaceG = k74.g(context2, a14.a);
                    imageView6 = (ImageView) cVar2.findViewById(q14.K);
                    textView = (TextView) cVar2.findViewById(q14.L);
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(f85.W(context2, resources, i10));
                        cVar2.x = imageView6;
                        cVar2.z = null;
                    } else if (textView != null) {
                        textView.setTypeface(typefaceG);
                        cVar2.z = textView;
                        cVar2.x = textView;
                    } else {
                        cVar2.z = null;
                        cVar2.x = null;
                    }
                    view = cVar2.x;
                    if (view != null) {
                        view.setOnClickListener(cVar2.d);
                    }
                    imageView7 = (ImageView) cVar2.findViewById(q14.q);
                    textView2 = (TextView) cVar2.findViewById(q14.r);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(f85.W(context2, resources, i7));
                        cVar2.w = imageView7;
                        cVar2.y = null;
                    } else if (textView2 != null) {
                        textView2.setTypeface(typefaceG);
                        cVar2.y = textView2;
                        cVar2.w = textView2;
                    } else {
                        cVar2.y = null;
                        cVar2.w = null;
                    }
                    view2 = cVar2.w;
                    if (view2 != null) {
                        view2.setOnClickListener(cVar2.d);
                    }
                    imageView8 = (ImageView) cVar2.findViewById(q14.J);
                    cVar2.A = imageView8;
                    if (imageView8 != null) {
                        imageView8.setOnClickListener(cVar2.d);
                    }
                    imageView9 = (ImageView) cVar2.findViewById(q14.N);
                    cVar2.B = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(cVar2.d);
                    }
                    cVar2.g0 = resources.getInteger(s14.b) / 100.0f;
                    cVar2.h0 = resources.getInteger(s14.a) / 100.0f;
                    imageView10 = (ImageView) cVar2.findViewById(q14.V);
                    cVar2.C = imageView10;
                    if (imageView10 != null) {
                        imageView10.setImageDrawable(f85.W(context2, resources, resourceId));
                        cVar2.x0(z9, imageView10);
                    }
                    bv3 bv3Var = new bv3(cVar2);
                    cVar2.a = bv3Var;
                    bv3Var.U(z8);
                    c$h c_h = new c$h(cVar2, new String[]{resources.getString(c24.h), resources.getString(c24.y)}, new Drawable[]{f85.W(context2, resources, v04.p), f85.W(context2, resources, v04.b)});
                    cVar2.m = c_h;
                    cVar2.s = resources.getDimensionPixelSize(q04.a);
                    RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(t14.c, (ViewGroup) null);
                    cVar2.l = recyclerView;
                    recyclerView.setAdapter(c_h);
                    recyclerView.setLayoutManager(new LinearLayoutManager(cVar2.getContext()));
                    PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                    cVar2.r = popupWindow;
                    popupWindow.setOnDismissListener(cVar2.d);
                    cVar2.J0 = true;
                    cVar2.q = new yv0(cVar2.getResources());
                    cVar2.k0 = f85.W(context2, resources, i29);
                    cVar2.l0 = f85.W(context2, resources, resourceId4);
                    cVar2.m0 = resources.getString(c24.b);
                    cVar2.n0 = resources.getString(c24.a);
                    cVar2.o = new c$j(cVar2, null);
                    cVar2.p = new c$b(cVar2, null);
                    cVar2.n = new c$e(cVar2, resources.getStringArray(d04.a), K0);
                    cVar2.R = f85.W(context2, resources, resourceId3);
                    cVar2.S = f85.W(context2, resources, i3);
                    cVar2.o0 = f85.W(context2, resources, i6);
                    cVar2.p0 = f85.W(context2, resources, i8);
                    cVar2.T = f85.W(context2, resources, i14);
                    cVar2.U = f85.W(context2, resources, i4);
                    cVar2.V = f85.W(context2, resources, i13);
                    cVar2.e0 = f85.W(context2, resources, i12);
                    cVar2.f0 = f85.W(context2, resources, i11);
                    cVar2.q0 = resources.getString(c24.d);
                    cVar2.r0 = resources.getString(c24.c);
                    cVar2.W = resources.getString(c24.j);
                    cVar2.c0 = resources.getString(c24.k);
                    cVar2.d0 = resources.getString(c24.i);
                    cVar2.i0 = resources.getString(c24.n);
                    cVar2.j0 = resources.getString(c24.m);
                    bv3Var.V((ViewGroup) cVar2.findViewById(q14.e), true);
                    bv3Var.V(cVar2.w, z4);
                    bv3Var.V(cVar2.x, z3);
                    bv3Var.V(imageView4, z2);
                    bv3Var.V(imageView5, z);
                    bv3Var.V(imageView9, z7);
                    bv3Var.V(imageView2, z6);
                    bv3Var.V(imageView10, z5);
                    if (cVar2.D0 != 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    bv3Var.V(imageView8, z10);
                    cVar2.addOnLayoutChangeListener(new iu3(cVar2));
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                str = "setScrubbingModeEnabled";
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            str = "setScrubbingModeEnabled";
            cls = null;
        }
        Method method7 = method;
        cVar.e = cls;
        cVar.f = method7;
        cVar.g = method2;
        try {
            cls2 = Class.forName("androidx.media3.transformer.CompositionPlayer");
            method4 = cls2.getMethod(str, cls3);
            method3 = null;
            try {
                method5 = cls2.getMethod(str2, null);
            } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                method5 = method3;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused7) {
            method3 = null;
            method4 = null;
            cls2 = null;
        }
        cVar.h = cls2;
        cVar.i = method4;
        cVar.j = method5;
        cVar.J = (TextView) cVar.findViewById(q14.m);
        cVar.K = (TextView) cVar.findViewById(q14.F);
        imageView = (ImageView) cVar.findViewById(q14.Q);
        cVar.D = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar.d);
        }
        ImageView imageView13 = (ImageView) cVar.findViewById(q14.s);
        cVar.E = imageView13;
        h0(imageView13, new hu3(cVar));
        ImageView imageView14 = (ImageView) cVar.findViewById(q14.y);
        cVar.F = imageView14;
        h0(imageView14, new hu3(cVar));
        viewFindViewById = cVar.findViewById(q14.M);
        cVar.G = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar.d);
        }
        viewFindViewById2 = cVar.findViewById(q14.E);
        cVar.H = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar.d);
        }
        viewFindViewById3 = cVar.findViewById(q14.c);
        cVar.I = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar.d);
        }
        eVar = (e) cVar.findViewById(q14.H);
        viewFindViewById4 = cVar.findViewById(q14.I);
        if (eVar != null) {
            cVar.L = eVar;
            context2 = context;
            imageView2 = imageView;
            cVar2 = cVar;
            z9 = false;
        } else if (viewFindViewById4 != null) {
            context2 = context;
            imageView2 = imageView;
            cVar2 = this;
            z9 = false;
            b bVar2 = new b(context2, null, 0, attributeSet2, l24.a);
            bVar2.setId(q14.H);
            bVar2.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild2 = viewGroup2.indexOfChild(viewFindViewById4);
            viewGroup2.removeView(viewFindViewById4);
            viewGroup2.addView(bVar2, iIndexOfChild2);
            cVar2.L = bVar2;
            eVar = bVar2;
        } else {
            imageView2 = imageView;
            ?? r6 = method3;
            context2 = context;
            cVar2 = cVar;
            z9 = false;
            cVar2.L = r6;
            eVar = null;
        }
        if (eVar != null) {
            eVar.a(cVar2.d);
        }
        cVar2.c = f85.z();
        resources = context2.getResources();
        cVar2.b = resources;
        imageView3 = (ImageView) cVar2.findViewById(q14.D);
        cVar2.v = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(cVar2.d);
        }
        imageView4 = (ImageView) cVar2.findViewById(q14.G);
        cVar2.t = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(f85.W(context2, resources, i9));
            imageView4.setOnClickListener(cVar2.d);
        }
        imageView5 = (ImageView) cVar2.findViewById(q14.z);
        cVar2.u = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(f85.W(context2, resources, i5));
            imageView5.setOnClickListener(cVar2.d);
        }
        typefaceG = k74.g(context2, a14.a);
        imageView6 = (ImageView) cVar2.findViewById(q14.K);
        textView = (TextView) cVar2.findViewById(q14.L);
        if (imageView6 != null) {
            imageView6.setImageDrawable(f85.W(context2, resources, i10));
            cVar2.x = imageView6;
            cVar2.z = null;
        } else if (textView != null) {
            textView.setTypeface(typefaceG);
            cVar2.z = textView;
            cVar2.x = textView;
        } else {
            cVar2.z = null;
            cVar2.x = null;
        }
        view = cVar2.x;
        if (view != null) {
            view.setOnClickListener(cVar2.d);
        }
        imageView7 = (ImageView) cVar2.findViewById(q14.q);
        textView2 = (TextView) cVar2.findViewById(q14.r);
        if (imageView7 != null) {
            imageView7.setImageDrawable(f85.W(context2, resources, i7));
            cVar2.w = imageView7;
            cVar2.y = null;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceG);
            cVar2.y = textView2;
            cVar2.w = textView2;
        } else {
            cVar2.y = null;
            cVar2.w = null;
        }
        view2 = cVar2.w;
        if (view2 != null) {
            view2.setOnClickListener(cVar2.d);
        }
        imageView8 = (ImageView) cVar2.findViewById(q14.J);
        cVar2.A = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(cVar2.d);
        }
        imageView9 = (ImageView) cVar2.findViewById(q14.N);
        cVar2.B = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(cVar2.d);
        }
        cVar2.g0 = resources.getInteger(s14.b) / 100.0f;
        cVar2.h0 = resources.getInteger(s14.a) / 100.0f;
        imageView10 = (ImageView) cVar2.findViewById(q14.V);
        cVar2.C = imageView10;
        if (imageView10 != null) {
            imageView10.setImageDrawable(f85.W(context2, resources, resourceId));
            cVar2.x0(z9, imageView10);
        }
        bv3 bv3Var2 = new bv3(cVar2);
        cVar2.a = bv3Var2;
        bv3Var2.U(z8);
        c$h c_h2 = new c$h(cVar2, new String[]{resources.getString(c24.h), resources.getString(c24.y)}, new Drawable[]{f85.W(context2, resources, v04.p), f85.W(context2, resources, v04.b)});
        cVar2.m = c_h2;
        cVar2.s = resources.getDimensionPixelSize(q04.a);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context2).inflate(t14.c, (ViewGroup) null);
        cVar2.l = recyclerView2;
        recyclerView2.setAdapter(c_h2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(cVar2.getContext()));
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        cVar2.r = popupWindow2;
        popupWindow2.setOnDismissListener(cVar2.d);
        cVar2.J0 = true;
        cVar2.q = new yv0(cVar2.getResources());
        cVar2.k0 = f85.W(context2, resources, i29);
        cVar2.l0 = f85.W(context2, resources, resourceId4);
        cVar2.m0 = resources.getString(c24.b);
        cVar2.n0 = resources.getString(c24.a);
        cVar2.o = new c$j(cVar2, null);
        cVar2.p = new c$b(cVar2, null);
        cVar2.n = new c$e(cVar2, resources.getStringArray(d04.a), K0);
        cVar2.R = f85.W(context2, resources, resourceId3);
        cVar2.S = f85.W(context2, resources, i3);
        cVar2.o0 = f85.W(context2, resources, i6);
        cVar2.p0 = f85.W(context2, resources, i8);
        cVar2.T = f85.W(context2, resources, i14);
        cVar2.U = f85.W(context2, resources, i4);
        cVar2.V = f85.W(context2, resources, i13);
        cVar2.e0 = f85.W(context2, resources, i12);
        cVar2.f0 = f85.W(context2, resources, i11);
        cVar2.q0 = resources.getString(c24.d);
        cVar2.r0 = resources.getString(c24.c);
        cVar2.W = resources.getString(c24.j);
        cVar2.c0 = resources.getString(c24.k);
        cVar2.d0 = resources.getString(c24.i);
        cVar2.i0 = resources.getString(c24.n);
        cVar2.j0 = resources.getString(c24.m);
        bv3Var2.V((ViewGroup) cVar2.findViewById(q14.e), true);
        bv3Var2.V(cVar2.w, z4);
        bv3Var2.V(cVar2.x, z3);
        bv3Var2.V(imageView4, z2);
        bv3Var2.V(imageView5, z);
        bv3Var2.V(imageView9, z7);
        bv3Var2.V(imageView2, z6);
        bv3Var2.V(imageView10, z5);
        if (cVar2.D0 != 0) {
            z10 = true;
        } else {
            z10 = z9;
        }
        bv3Var2.V(imageView8, z10);
        cVar2.addOnLayoutChangeListener(new iu3(cVar2));
    }

    public static /* synthetic */ int A(c cVar) {
        return cVar.D0;
    }

    public static void A0(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public static /* synthetic */ ImageView B(c cVar) {
        return cVar.B;
    }

    public static /* synthetic */ View C(c cVar) {
        return cVar.G;
    }

    public static /* synthetic */ c$h D(c cVar) {
        return cVar.m;
    }

    public static /* synthetic */ void E(c cVar, RecyclerView$h recyclerView$h, View view) {
        cVar.b0(recyclerView$h, view);
    }

    public static /* synthetic */ View F(c cVar) {
        return cVar.H;
    }

    public static /* synthetic */ c$e G(c cVar) {
        return cVar.n;
    }

    public static /* synthetic */ View H(c cVar) {
        return cVar.I;
    }

    public static /* synthetic */ void I(c cVar) {
        cVar.D0();
    }

    public static /* synthetic */ c$b J(c cVar) {
        return cVar.p;
    }

    public static /* synthetic */ ImageView K(c cVar) {
        return cVar.D;
    }

    public static /* synthetic */ c$j L(c cVar) {
        return cVar.o;
    }

    public static /* synthetic */ void M(c cVar, int i) {
        cVar.r0(i);
    }

    public static /* synthetic */ void N(c cVar, float f) {
        cVar.setPlaybackSpeed(f);
    }

    public static /* synthetic */ PopupWindow O(c cVar) {
        return cVar.r;
    }

    public static /* synthetic */ Drawable P(c cVar) {
        return cVar.k0;
    }

    public static /* synthetic */ void Q(c cVar) {
        cVar.F0();
    }

    public static /* synthetic */ Drawable R(c cVar) {
        return cVar.l0;
    }

    public static /* synthetic */ String S(c cVar) {
        return cVar.m0;
    }

    public static /* synthetic */ String T(c cVar) {
        return cVar.n0;
    }

    public static /* synthetic */ void U(c cVar) {
        cVar.G0();
    }

    public static /* synthetic */ void V(c cVar) {
        cVar.K0();
    }

    public static /* synthetic */ void W(c cVar) {
        cVar.C0();
    }

    public static /* synthetic */ void X(c cVar) {
        cVar.L0();
    }

    public static boolean Z(fu3 fu3Var, iz4$c iz4_c) {
        iz4 iz4VarS;
        int iP;
        if (!fu3Var.p(17) || (iP = (iz4VarS = fu3Var.s()).p()) <= 1 || iP > 100) {
            return false;
        }
        for (int i = 0; i < iP; i++) {
            if (iz4VarS.n(i, iz4_c).m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void a(c cVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        cVar.q0(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public static /* synthetic */ void b(c cVar) {
        cVar.F0();
    }

    public static /* synthetic */ void c(c cVar, View view) {
        cVar.p0(view);
    }

    public static /* synthetic */ void d(c cVar) {
        cVar.E0();
    }

    public static int d0(TypedArray typedArray, int i) {
        return typedArray.getInt(w24.E, i);
    }

    public static /* synthetic */ void e(c cVar) {
        cVar.M0();
    }

    public static /* synthetic */ boolean f(c cVar, boolean z) {
        cVar.z0 = z;
        return z;
    }

    public static /* synthetic */ TextView g(c cVar) {
        return cVar.K;
    }

    public static /* synthetic */ StringBuilder h(c cVar) {
        return cVar.M;
    }

    public static void h0(View view, View$OnClickListener view$OnClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(view$OnClickListener);
    }

    public static /* synthetic */ Formatter i(c cVar) {
        return cVar.N;
    }

    public static /* synthetic */ fu3 j(c cVar) {
        return cVar.s0;
    }

    public static /* synthetic */ boolean k(c cVar) {
        return cVar.B0;
    }

    public static /* synthetic */ boolean l(c cVar, fu3 fu3Var) {
        return cVar.j0(fu3Var);
    }

    public static boolean l0(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    public static /* synthetic */ Method m(c cVar) {
        return cVar.f;
    }

    public static /* synthetic */ boolean n(c cVar, fu3 fu3Var) {
        return cVar.i0(fu3Var);
    }

    public static /* synthetic */ Method o(c cVar) {
        return cVar.i;
    }

    public static /* synthetic */ boolean p(c cVar, fu3 fu3Var) {
        return cVar.m0(fu3Var);
    }

    public static /* synthetic */ void q(c cVar, fu3 fu3Var, long j) {
        cVar.u0(fu3Var, j);
    }

    public static /* synthetic */ boolean r(c cVar) {
        return cVar.J0;
    }

    public static /* synthetic */ ImageView s(c cVar) {
        return cVar.u;
    }

    private void setPlaybackSpeed(float f) {
        fu3 fu3Var = this.s0;
        if (fu3Var == null || !fu3Var.p(13)) {
            return;
        }
        fu3 fu3Var2 = this.s0;
        fu3Var2.c(fu3Var2.b().b(f));
    }

    public static /* synthetic */ ImageView t(c cVar) {
        return cVar.t;
    }

    public static /* synthetic */ View u(c cVar) {
        return cVar.w;
    }

    public static /* synthetic */ View v(c cVar) {
        return cVar.x;
    }

    public static /* synthetic */ ImageView w(c cVar) {
        return cVar.v;
    }

    public static /* synthetic */ bv3 x(c cVar) {
        return cVar.a;
    }

    public static /* synthetic */ boolean y(c cVar) {
        return cVar.x0;
    }

    public static /* synthetic */ ImageView z(c cVar) {
        return cVar.A;
    }

    public void B0(boolean z) {
        if (this.u0 == z) {
            return;
        }
        this.u0 = z;
        z0(this.E, z);
        z0(this.F, z);
        c$d c_d = this.t0;
        if (c_d != null) {
            c_d.E(z);
        }
    }

    public final void C0() {
        boolean zP;
        boolean zP2;
        boolean zP3;
        boolean zP4;
        boolean zP5;
        if (n0() && this.v0) {
            fu3 fu3Var = this.s0;
            if (fu3Var != null) {
                zP = (this.w0 && Z(fu3Var, this.P)) ? fu3Var.p(10) : fu3Var.p(5);
                zP3 = fu3Var.p(7);
                zP4 = fu3Var.p(11);
                zP5 = fu3Var.p(12);
                zP2 = fu3Var.p(9);
            } else {
                zP = false;
                zP2 = false;
                zP3 = false;
                zP4 = false;
                zP5 = false;
            }
            if (zP4) {
                H0();
            }
            if (zP5) {
                y0();
            }
            x0(zP3, this.t);
            x0(zP4, this.x);
            x0(zP5, this.w);
            x0(zP2, this.u);
            e eVar = this.L;
            if (eVar != null) {
                eVar.setEnabled(zP);
            }
        }
    }

    public final void D0() {
        if (n0() && this.v0 && this.v != null) {
            boolean zE1 = f85.e1(this.s0, this.x0);
            Drawable drawable = zE1 ? this.R : this.S;
            int i = zE1 ? c24.g : c24.f;
            this.v.setImageDrawable(drawable);
            this.v.setContentDescription(this.b.getString(i));
            x0(f85.d1(this.s0), this.v);
        }
    }

    public final void E0() {
        fu3 fu3Var = this.s0;
        if (fu3Var == null) {
            return;
        }
        this.n.D(fu3Var.b().a);
        this.m.C(0, this.n.A());
        I0();
    }

    public final void F0() {
        long jK;
        long jR;
        if (n0() && this.v0) {
            fu3 fu3Var = this.s0;
            if (fu3Var == null || !fu3Var.p(16)) {
                jK = 0;
                jR = 0;
            } else {
                jK = this.I0 + fu3Var.K();
                jR = this.I0 + fu3Var.R();
            }
            TextView textView = this.K;
            if (textView != null && !this.z0) {
                textView.setText(f85.m0(this.M, this.N, jK));
            }
            e eVar = this.L;
            if (eVar != null) {
                eVar.setPosition(jK);
                e eVar2 = this.L;
                if (m0(fu3Var)) {
                    jR = jK;
                }
                eVar2.setBufferedPosition(jR);
            }
            removeCallbacks(this.Q);
            int playbackState = fu3Var == null ? 1 : fu3Var.getPlaybackState();
            if (fu3Var == null || !fu3Var.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.Q, 1000L);
                return;
            }
            e eVar3 = this.L;
            long jMin = Math.min(eVar3 != null ? eVar3.getPreferredUpdateDelay() : 1000L, 1000 - (jK % 1000));
            float f = fu3Var.b().a;
            postDelayed(this.Q, f85.o(f > BitmapDescriptorFactory.HUE_RED ? (long) (jMin / f) : 1000L, this.C0, 1000L));
        }
    }

    public final void G0() {
        ImageView imageView;
        if (n0() && this.v0 && (imageView = this.A) != null) {
            if (this.D0 == 0) {
                x0(false, imageView);
                return;
            }
            fu3 fu3Var = this.s0;
            if (fu3Var == null || !fu3Var.p(15)) {
                x0(false, this.A);
                this.A.setImageDrawable(this.T);
                this.A.setContentDescription(this.W);
                return;
            }
            x0(true, this.A);
            int repeatMode = fu3Var.getRepeatMode();
            if (repeatMode == 0) {
                this.A.setImageDrawable(this.T);
                this.A.setContentDescription(this.W);
            } else if (repeatMode == 1) {
                this.A.setImageDrawable(this.U);
                this.A.setContentDescription(this.c0);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.A.setImageDrawable(this.V);
                this.A.setContentDescription(this.d0);
            }
        }
    }

    public final void H0() {
        fu3 fu3Var = this.s0;
        int iW = (int) ((fu3Var != null ? fu3Var.W() : 5000L) / 1000);
        TextView textView = this.z;
        if (textView != null) {
            textView.setText(String.valueOf(iW));
        }
        View view = this.x;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(a24.b, iW, Integer.valueOf(iW)));
        }
    }

    public final void I0() {
        x0(this.m.z(), this.G);
    }

    public final void J0() {
        this.l.measure(0, 0);
        this.r.setWidth(Math.min(this.l.getMeasuredWidth(), getWidth() - (this.s * 2)));
        this.r.setHeight(Math.min(getHeight() - (this.s * 2), this.l.getMeasuredHeight()));
    }

    public final void K0() {
        ImageView imageView;
        if (n0() && this.v0 && (imageView = this.B) != null) {
            fu3 fu3Var = this.s0;
            if (!this.a.B(imageView)) {
                x0(false, this.B);
                return;
            }
            if (fu3Var == null || !fu3Var.p(14)) {
                x0(false, this.B);
                this.B.setImageDrawable(this.f0);
                this.B.setContentDescription(this.j0);
            } else {
                x0(true, this.B);
                this.B.setImageDrawable(fu3Var.Q() ? this.e0 : this.f0);
                this.B.setContentDescription(fu3Var.Q() ? this.i0 : this.j0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final void L0() {
        int i;
        long jO0;
        iz4$c iz4_c;
        long j;
        fu3 fu3Var = this.s0;
        if (fu3Var == null) {
            return;
        }
        boolean z = true;
        this.y0 = this.w0 && Z(fu3Var, this.P);
        long j2 = 0;
        this.I0 = 0L;
        iz4 iz4VarS = fu3Var.p(17) ? fu3Var.s() : iz4.a;
        long j3 = -9223372036854775807L;
        if (!iz4VarS.q()) {
            int iN = fu3Var.N();
            boolean z2 = this.y0;
            int i2 = z2 ? 0 : iN;
            int iP = z2 ? iz4VarS.p() - 1 : iN;
            i = 0;
            long j4 = 0;
            while (i2 <= iP) {
                if (i2 == iN) {
                    this.I0 = f85.r1(j4);
                }
                iz4VarS.n(i2, this.P);
                iz4$c iz4_c2 = this.P;
                boolean z3 = z;
                long j5 = j2;
                if (iz4_c2.m == j3) {
                    fw3.s(this.y0 ^ z3);
                    break;
                }
                int i3 = iz4_c2.n;
                while (true) {
                    iz4_c = this.P;
                    if (i3 <= iz4_c.o) {
                        iz4VarS.f(i3, this.O);
                        int iP2 = this.O.p();
                        int iC = this.O.c();
                        while (iP2 < iC) {
                            long jF = this.O.f(iP2);
                            if (jF == Long.MIN_VALUE) {
                                j = j3;
                                long j6 = this.O.d;
                                if (j6 != j) {
                                    jF = j6;
                                }
                                iP2++;
                                j3 = j;
                            } else {
                                j = j3;
                            }
                            long jO = jF + this.O.o();
                            if (jO >= j5) {
                                long[] jArr = this.E0;
                                if (i == jArr.length) {
                                    ?? length = jArr.length == 0 ? z3 : jArr.length * 2;
                                    this.E0 = Arrays.copyOf(jArr, (int) length);
                                    this.F0 = Arrays.copyOf(this.F0, (int) length);
                                }
                                this.E0[i] = f85.r1(j4 + jO);
                                this.F0[i] = this.O.q(iP2);
                                i++;
                            }
                            iP2++;
                            j3 = j;
                        }
                        i3++;
                    }
                }
                j4 += iz4_c.m;
                i2++;
                z = z3;
                j2 = j5;
            }
            jO0 = j4;
        } else if (fu3Var.p(16)) {
            long jD = fu3Var.D();
            if (jD != -9223372036854775807L) {
                jO0 = f85.O0(jD);
                i = 0;
            } else {
                i = 0;
                jO0 = 0;
            }
        } else {
            i = 0;
            jO0 = 0;
        }
        long jR1 = f85.r1(jO0);
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(f85.m0(this.M, this.N, jR1));
        }
        e eVar = this.L;
        if (eVar != null) {
            eVar.setDuration(jR1);
            int length2 = this.G0.length;
            int i4 = i + length2;
            long[] jArr2 = this.E0;
            if (i4 > jArr2.length) {
                this.E0 = Arrays.copyOf(jArr2, i4);
                this.F0 = Arrays.copyOf(this.F0, i4);
            }
            System.arraycopy(this.G0, 0, this.E0, i, length2);
            System.arraycopy(this.H0, 0, this.F0, i, length2);
            this.L.b(this.E0, this.F0, i4);
        }
        F0();
    }

    public final void M0() {
        g0();
        x0(this.o.g() > 0, this.D);
        I0();
    }

    public void Y(c$m c_m) {
        fw3.n(c_m);
        this.k.add(c_m);
    }

    public boolean a0(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        fu3 fu3Var = this.s0;
        if (fu3Var == null || !l0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (fu3Var.getPlaybackState() == 4 || !fu3Var.p(12)) {
                return true;
            }
            fu3Var.S();
            return true;
        }
        if (keyCode == 89 && fu3Var.p(11)) {
            fu3Var.T();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            f85.v0(fu3Var, this.x0);
            return true;
        }
        if (keyCode == 87) {
            if (!fu3Var.p(9)) {
                return true;
            }
            fu3Var.v();
            return true;
        }
        if (keyCode == 88) {
            if (!fu3Var.p(7)) {
                return true;
            }
            fu3Var.h();
            return true;
        }
        if (keyCode == 126) {
            f85.u0(fu3Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        f85.t0(fu3Var);
        return true;
    }

    public final void b0(RecyclerView$h recyclerView$h, View view) {
        this.l.setAdapter(recyclerView$h);
        J0();
        this.J0 = false;
        this.r.dismiss();
        this.J0 = true;
        this.r.showAsDropDown(view, (getWidth() - this.r.getWidth()) - this.s, (-this.r.getHeight()) - this.s);
    }

    public final p c0(o25 o25Var, int i) {
        p$a p_a = new p$a();
        p pVarA = o25Var.a();
        for (int i2 = 0; i2 < pVarA.size(); i2++) {
            o25$a o25_a = (o25$a) pVarA.get(i2);
            if (o25_a.c() == i) {
                for (int i3 = 0; i3 < o25_a.a; i3++) {
                    if (o25_a.g(i3)) {
                        zr1 zr1VarB = o25_a.b(i3);
                        if ((zr1VarB.e & 2) == 0) {
                            p_a.j(new c$k(o25Var, i2, i3, this.q.a(zr1VarB)));
                        }
                    }
                }
            }
        }
        return p_a.n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a0(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public void e0() {
        this.a.D();
    }

    public void f0() {
        this.a.G();
    }

    public final void g0() {
        this.o.A();
        this.p.A();
        fu3 fu3Var = this.s0;
        if (fu3Var != null && fu3Var.p(30) && this.s0.p(29)) {
            o25 o25VarK = this.s0.k();
            this.p.H(c0(o25VarK, 1));
            boolean zB = this.a.B(this.D);
            c$j c_j = this.o;
            if (zB) {
                c_j.G(c0(o25VarK, 3));
            } else {
                c_j.G(p.of());
            }
        }
    }

    public fu3 getPlayer() {
        return this.s0;
    }

    public int getRepeatToggleModes() {
        return this.D0;
    }

    public boolean getShowShuffleButton() {
        return this.a.B(this.B);
    }

    public boolean getShowSubtitleButton() {
        return this.a.B(this.D);
    }

    public int getShowTimeoutMs() {
        return this.A0;
    }

    public boolean getShowVrButton() {
        return this.a.B(this.C);
    }

    public final boolean i0(fu3 fu3Var) {
        Class cls;
        return (fu3Var == null || (cls = this.h) == null || !cls.isAssignableFrom(fu3Var.getClass())) ? false : true;
    }

    public final boolean j0(fu3 fu3Var) {
        Class cls;
        return (fu3Var == null || (cls = this.e) == null || !cls.isAssignableFrom(fu3Var.getClass())) ? false : true;
    }

    public boolean k0() {
        return this.a.J();
    }

    public final boolean m0(fu3 fu3Var) {
        try {
            if (j0(fu3Var) && ((Boolean) fw3.n(((Method) fw3.n(this.g)).invoke(fu3Var, null))).booleanValue()) {
                return true;
            }
            return i0(fu3Var) && ((Boolean) fw3.n(((Method) fw3.n(this.j)).invoke(fu3Var, null))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            t42.a(e);
            return false;
        }
    }

    public boolean n0() {
        return getVisibility() == 0;
    }

    public void o0() {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((c$m) it.next()).D(getVisibility());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.L();
        this.v0 = true;
        if (k0()) {
            this.a.T();
        }
        w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.M();
        this.v0 = false;
        removeCallbacks(this.Q);
        this.a.S();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.N(z, i, i2, i3, i4);
    }

    public final void p0(View view) {
        B0(!this.u0);
    }

    public final void q0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && this.r.isShowing()) {
            J0();
            this.r.update(view, (getWidth() - this.r.getWidth()) - this.s, (-this.r.getHeight()) - this.s, -1, -1);
        }
    }

    public final void r0(int i) {
        if (i == 0) {
            b0(this.n, (View) fw3.n(this.G));
        } else if (i == 1) {
            b0(this.p, (View) fw3.n(this.G));
        } else {
            this.r.dismiss();
        }
    }

    public void s0(c$m c_m) {
        this.k.remove(c_m);
    }

    public void setAnimationEnabled(boolean z) {
        this.a.U(z);
    }

    public void setMediaRouteButtonViewProvider(dc5 dc5Var) {
        View viewFindViewById = findViewById(q14.w);
        if (viewFindViewById == null) {
            uk5.a("The media route button placeholder is missing.");
            return;
        }
        if (dc5Var == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            uk5.a("The media route button placeholder has no parent view.");
            return;
        }
        yl2 yl2VarA = dc5Var.a(viewGroup);
        c$a c_a = new c$a(this, viewFindViewById, viewGroup);
        Handler handler = this.c;
        Objects.requireNonNull(handler);
        ww1.a(yl2VarA, c_a, new qh(handler));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(c$d c_d) {
        this.t0 = c_d;
        A0(this.E, c_d != null);
        A0(this.F, c_d != null);
    }

    public void setPlayer(fu3 fu3Var) {
        fw3.s(Looper.myLooper() == Looper.getMainLooper());
        fw3.d(fu3Var == null || fu3Var.t() == Looper.getMainLooper());
        fu3 fu3Var2 = this.s0;
        if (fu3Var2 == fu3Var) {
            return;
        }
        if (fu3Var2 != null) {
            fu3Var2.O(this.d);
        }
        this.s0 = fu3Var;
        if (fu3Var != null) {
            fu3Var.C(this.d);
        }
        w0();
    }

    public void setRepeatToggleModes(int i) {
        this.D0 = i;
        fu3 fu3Var = this.s0;
        if (fu3Var != null && fu3Var.p(15)) {
            int repeatMode = this.s0.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.s0.setRepeatMode(0);
            } else if (i == 1 && repeatMode == 2) {
                this.s0.setRepeatMode(1);
            } else if (i == 2 && repeatMode == 1) {
                this.s0.setRepeatMode(2);
            }
        }
        this.a.V(this.A, i != 0);
        G0();
    }

    public void setShowFastForwardButton(boolean z) {
        this.a.V(this.w, z);
        C0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.w0 = z;
        L0();
    }

    public void setShowNextButton(boolean z) {
        this.a.V(this.u, z);
        C0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.x0 = z;
        D0();
    }

    public void setShowPreviousButton(boolean z) {
        this.a.V(this.t, z);
        C0();
    }

    public void setShowRewindButton(boolean z) {
        this.a.V(this.x, z);
        C0();
    }

    public void setShowShuffleButton(boolean z) {
        this.a.V(this.B, z);
        K0();
    }

    public void setShowSubtitleButton(boolean z) {
        this.a.V(this.D, z);
    }

    public void setShowTimeoutMs(int i) {
        this.A0 = i;
        if (k0()) {
            this.a.T();
        }
    }

    public void setShowVrButton(boolean z) {
        this.a.V(this.C, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.C0 = f85.n(i, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        this.B0 = z;
    }

    public void setVrButtonListener(View$OnClickListener view$OnClickListener) {
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setOnClickListener(view$OnClickListener);
            x0(view$OnClickListener != null, this.C);
        }
    }

    public void t0() {
        ImageView imageView = this.v;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public final void u0(fu3 fu3Var, long j) {
        if (this.y0) {
            if (fu3Var.p(17) && fu3Var.p(10)) {
                iz4 iz4VarS = fu3Var.s();
                int iP = iz4VarS.p();
                int i = 0;
                while (true) {
                    long jD = iz4VarS.n(i, this.P).d();
                    if (j < jD) {
                        break;
                    }
                    if (i == iP - 1) {
                        j = jD;
                        break;
                    } else {
                        j -= jD;
                        i++;
                    }
                }
                fu3Var.x(i, j);
            }
        } else if (fu3Var.p(5)) {
            fu3Var.seekTo(j);
        }
        F0();
    }

    public void v0() {
        this.a.Y();
    }

    public void w0() {
        D0();
        C0();
        G0();
        K0();
        M0();
        E0();
        L0();
    }

    public final void x0(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.g0 : this.h0);
    }

    public final void y0() {
        fu3 fu3Var = this.s0;
        int iJ = (int) ((fu3Var != null ? fu3Var.J() : 15000L) / 1000);
        TextView textView = this.y;
        if (textView != null) {
            textView.setText(String.valueOf(iJ));
        }
        View view = this.w;
        if (view != null) {
            view.setContentDescription(this.b.getQuantityString(a24.a, iJ, Integer.valueOf(iJ)));
        }
    }

    public final void z0(ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.o0);
            imageView.setContentDescription(this.q0);
        } else {
            imageView.setImageDrawable(this.p0);
            imageView.setContentDescription(this.r0);
        }
    }

    public void setProgressUpdateListener(c$f c_f) {
    }
}
