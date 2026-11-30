package androidx.media3.ui;

import android.R$color;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView$ScaleType;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.google.common.collect.p;
import defpackage.c24;
import defpackage.d91;
import defpackage.dc5;
import defpackage.ev3;
import defpackage.f85;
import defpackage.fl4;
import defpackage.fu3;
import defpackage.fv3;
import defpackage.h3;
import defpackage.h3$a;
import defpackage.ha5;
import defpackage.i95;
import defpackage.mk0;
import defpackage.n04;
import defpackage.q14;
import defpackage.t14;
import defpackage.v04;
import defpackage.w24;
import defpackage.wk0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PlayerView extends FrameLayout {
    public CharSequence A;
    public int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final PlayerView$c a;
    public final AspectRatioFrameLayout b;
    public final View c;
    public final View d;
    public final boolean e;
    public final PlayerView$f f;
    public final ImageView g;
    public final ImageView h;
    public final SubtitleView i;
    public final View j;
    public final TextView k;
    public final c l;
    public final FrameLayout m;
    public final FrameLayout n;
    public final Handler o;
    public final Class p;
    public final Method q;
    public final Object r;
    public fu3 s;
    public boolean t;
    public c$m u;
    public int v;
    public int w;
    public Drawable x;
    public int y;
    public boolean z;

    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: android.view.View
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: android.view.View
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v39 ??, new type: androidx.media3.ui.PlayerView$a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v39 ??, new type: androidx.media3.ui.PlayerView$a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r6v0 ??
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:173)
    	at java.base/java.util.stream.MatchOps$1MatchSink.accept(Unknown Source)
    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.test(Unknown Source)
    	at java.base/java.util.stream.MatchOps$1MatchSink.accept(Unknown Source)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(Unknown Source)
    	at java.base/java.util.stream.ReferencePipeline.forEachWithCancel(Unknown Source)
    	at java.base/java.util.stream.AbstractPipeline.copyIntoWithCancel(Unknown Source)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(Unknown Source)
     */
    /* JADX WARN: Type inference failed for: r22v0, types: [android.view.View, android.view.ViewGroup, androidx.media3.ui.PlayerView] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.media3.ui.PlayerView$a] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public PlayerView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        boolean z6;
        boolean z7;
        ?? r3;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i11;
        super(context, attributeSet, i);
        PlayerView$c playerView$c = new PlayerView$c(this);
        this.a = playerView$c;
        this.o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = false;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.p = null;
            this.q = null;
            this.r = null;
            ImageView imageView = new ImageView(context);
            z(context, getResources(), imageView);
            addView(imageView);
            return;
        }
        int i12 = t14.b;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, w24.V, i, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(w24.h0);
                int color = typedArrayObtainStyledAttributes.getColor(w24.h0, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(w24.d0, i12);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(w24.j0, true);
                int i13 = typedArrayObtainStyledAttributes.getInt(w24.W, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(w24.Y, 0);
                int i14 = typedArrayObtainStyledAttributes.getInt(w24.b0, 0);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(w24.k0, true);
                int i15 = typedArrayObtainStyledAttributes.getInt(w24.i0, 1);
                int i16 = typedArrayObtainStyledAttributes.getInt(w24.e0, 0);
                i2 = typedArrayObtainStyledAttributes.getInt(w24.g0, 5000);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(w24.a0, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(w24.X, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(w24.f0, 0);
                this.z = typedArrayObtainStyledAttributes.getBoolean(w24.c0, this.z);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(w24.Z, true);
                typedArrayObtainStyledAttributes.recycle();
                i5 = resourceId2;
                z2 = z10;
                z5 = zHasValue;
                i6 = i16;
                z4 = z12;
                i3 = resourceId;
                z = z9;
                z3 = z11;
                z6 = z8;
                i8 = i14;
                i10 = i13;
                i9 = color;
                i7 = i15;
                i4 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = 5000;
            i3 = i12;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 1;
            i8 = 0;
            i9 = 0;
            i10 = 1;
            z5 = false;
            z6 = true;
        }
        LayoutInflater.from(context).inflate(i3, (ViewGroup) this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(q14.i);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            P(aspectRatioFrameLayout, i6);
        }
        View viewFindViewById = findViewById(q14.O);
        this.c = viewFindViewById;
        if (viewFindViewById != null && z5) {
            viewFindViewById.setBackgroundColor(i9);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            ?? r4 = r6;
            this.d = r4;
            z7 = false;
            r3 = r4;
        } else {
            ViewGroup$LayoutParams viewGroup$LayoutParams = new ViewGroup$LayoutParams(-1, -1);
            if (i7 != 2) {
                if (i7 == 3) {
                    try {
                        int i17 = fl4.m;
                        this.d = (View) fl4.class.getConstructor(Context.class).newInstance(context);
                        z7 = true;
                    } catch (Exception e) {
                        wk0.a("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                        throw r6;
                    }
                } else if (i7 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (Build$VERSION.SDK_INT >= 34) {
                        PlayerView$b.a(surfaceView);
                    }
                    this.d = surfaceView;
                } else {
                    try {
                        int i18 = i95.b;
                        this.d = (View) i95.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e2) {
                        wk0.a("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                        throw 0;
                    }
                }
                this.d.setLayoutParams(viewGroup$LayoutParams);
                this.d.setOnClickListener(playerView$c);
                this.d.setClickable(false);
                aspectRatioFrameLayout.addView(this.d, 0);
                r3 = r6;
            } else {
                this.d = new TextureView(context);
            }
            z7 = false;
            this.d.setLayoutParams(viewGroup$LayoutParams);
            this.d.setOnClickListener(playerView$c);
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
            r3 = r6;
        }
        this.e = z7;
        this.f = Build$VERSION.SDK_INT == 34 ? new PlayerView$f(r3) : null;
        this.m = (FrameLayout) findViewById(q14.a);
        this.n = (FrameLayout) findViewById(q14.C);
        this.g = (ImageView) findViewById(q14.u);
        this.w = i8;
        try {
            cls = ExoPlayer.class;
            int i19 = ExoPlayer.a;
            ImageOutput imageOutput = ImageOutput.a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new ev3(this));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.p = cls;
        this.q = method;
        this.r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(q14.b);
        this.h = imageView2;
        this.v = (!z6 || i10 == 0 || imageView2 == null) ? 0 : i10;
        if (i5 != 0) {
            this.x = mk0.d(getContext(), i5);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(q14.R);
        this.i = subtitleView;
        if (subtitleView != null) {
            subtitleView.d();
            subtitleView.e();
        }
        View viewFindViewById2 = findViewById(q14.f);
        this.j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.y = i4;
        TextView textView = (TextView) findViewById(q14.n);
        this.k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        c cVar = (c) findViewById(q14.j);
        View viewFindViewById3 = findViewById(q14.k);
        if (cVar != null) {
            this.l = cVar;
            i11 = 0;
        } else if (viewFindViewById3 != null) {
            i11 = 0;
            cVar = new c(context, null, 0, attributeSet);
            this.l = cVar;
            cVar.setId(q14.j);
            cVar.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(cVar, iIndexOfChild);
        } else {
            cVar = null;
            i11 = 0;
            this.l = null;
        }
        this.B = cVar != null ? i2 : i11;
        this.E = z2;
        this.C = z3;
        this.D = z4;
        this.t = (!z || cVar == null) ? i11 : 1;
        if (cVar != null) {
            cVar.f0();
            cVar.Y(this.a);
        }
        if (z) {
            setClickable(true);
        }
        X();
    }

    public static void P(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    public static /* synthetic */ void a(PlayerView playerView, Bitmap bitmap) {
        playerView.getClass();
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        if (playerView.C()) {
            return;
        }
        playerView.T();
        playerView.y();
    }

    public static /* synthetic */ Object b(PlayerView playerView, Object obj, Method method, Object[] objArr) {
        playerView.getClass();
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        playerView.M((Bitmap) objArr[1]);
        return null;
    }

    public static /* synthetic */ SubtitleView c(PlayerView playerView) {
        return playerView.i;
    }

    public static /* synthetic */ void d(PlayerView playerView) {
        playerView.G();
    }

    public static /* synthetic */ void e(PlayerView playerView) {
        playerView.D();
    }

    public static /* synthetic */ void f(PlayerView playerView, boolean z) {
        playerView.a0(z);
    }

    public static /* synthetic */ void g(PlayerView playerView) {
        playerView.W();
    }

    public static /* synthetic */ void h(PlayerView playerView) {
        playerView.Z();
    }

    public static /* synthetic */ void i(PlayerView playerView) {
        playerView.Y();
    }

    public static /* synthetic */ boolean j(PlayerView playerView) {
        return playerView.J();
    }

    public static /* synthetic */ boolean k(PlayerView playerView) {
        return playerView.D;
    }

    public static /* synthetic */ void l(PlayerView playerView) {
        playerView.U();
    }

    public static /* synthetic */ void m(PlayerView playerView) {
        playerView.X();
    }

    public static /* synthetic */ fu3 n(PlayerView playerView) {
        return playerView.s;
    }

    public static /* synthetic */ PlayerView$d o(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    public static /* synthetic */ PlayerView$e p(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    public static /* synthetic */ void q(PlayerView playerView) {
        playerView.V();
    }

    public static /* synthetic */ View r(PlayerView playerView) {
        return playerView.d;
    }

    public static /* synthetic */ boolean s(PlayerView playerView) {
        return playerView.F;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        b0();
    }

    private void setImageOutput(fu3 fu3Var) {
        Class cls = this.p;
        if (cls == null || !cls.isAssignableFrom(fu3Var.getClass())) {
            return;
        }
        try {
            ((Method) fw3.n(this.q)).invoke(fu3Var, fw3.n(this.r));
        } catch (IllegalAccessException | InvocationTargetException e) {
            t42.a(e);
        }
    }

    public static /* synthetic */ Handler t(PlayerView playerView) {
        return playerView.o;
    }

    public static /* synthetic */ PlayerView$f u(PlayerView playerView) {
        return playerView.f;
    }

    public static /* synthetic */ View v(PlayerView playerView) {
        return playerView.c;
    }

    public static /* synthetic */ boolean w(PlayerView playerView) {
        return playerView.B();
    }

    public static void z(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(f85.W(context, resources, v04.a));
        imageView.setBackgroundColor(resources.getColor(n04.a, null));
    }

    public boolean A(KeyEvent keyEvent) {
        return d0() && this.l.a0(keyEvent);
    }

    public final boolean B() {
        fu3 fu3Var = this.s;
        return fu3Var != null && this.r != null && fu3Var.p(30) && fu3Var.k().c(4);
    }

    public final boolean C() {
        fu3 fu3Var = this.s;
        return fu3Var != null && fu3Var.p(30) && fu3Var.k().c(2);
    }

    public final void D() {
        G();
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setImageResource(R$color.transparent);
        }
    }

    public final void E() {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setImageResource(R$color.transparent);
            this.h.setVisibility(4);
        }
    }

    public void F() {
        c cVar = this.l;
        if (cVar != null) {
            cVar.e0();
        }
    }

    public final void G() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    public final boolean H(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    public final boolean I() {
        Drawable drawable;
        ImageView imageView = this.g;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    public final boolean J() {
        fu3 fu3Var = this.s;
        return fu3Var != null && fu3Var.p(16) && this.s.a() && this.s.z();
    }

    public final void K(boolean z) {
        if (!(J() && this.D) && d0()) {
            boolean z2 = this.l.k0() && this.l.getShowTimeoutMs() <= 0;
            boolean zQ = Q();
            if (z || z2 || zQ) {
                S(zQ);
            }
        }
    }

    public void L(AspectRatioFrameLayout aspectRatioFrameLayout, float f) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    public final void M(Bitmap bitmap) {
        this.o.post(new fv3(this, bitmap));
    }

    public final boolean N(fu3 fu3Var) {
        byte[] bArr;
        if (fu3Var == null || !fu3Var.p(18) || (bArr = fu3Var.U().i) == null) {
            return false;
        }
        return O(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    public final boolean O(Drawable drawable) {
        if (this.h != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView$ScaleType imageView$ScaleType = ImageView$ScaleType.FIT_XY;
                if (this.v == 2) {
                    width = getWidth() / getHeight();
                    imageView$ScaleType = ImageView$ScaleType.CENTER_CROP;
                }
                L(this.b, width);
                this.h.setScaleType(imageView$ScaleType);
                this.h.setImageDrawable(drawable);
                this.h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final boolean Q() {
        fu3 fu3Var = this.s;
        if (fu3Var == null) {
            return true;
        }
        int playbackState = fu3Var.getPlaybackState();
        if (!this.C) {
            return false;
        }
        if (this.s.p(17) && this.s.s().q()) {
            return false;
        }
        return playbackState == 1 || playbackState == 4 || !((fu3) fw3.n(this.s)).z();
    }

    public void R() {
        S(Q());
    }

    public final void S(boolean z) {
        if (d0()) {
            this.l.setShowTimeoutMs(z ? 0 : this.B);
            this.l.v0();
        }
    }

    public final void T() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(0);
            b0();
        }
    }

    public final void U() {
        if (!d0() || this.s == null) {
            return;
        }
        if (!this.l.k0()) {
            K(true);
        } else if (this.E) {
            this.l.e0();
        }
    }

    public final void V() {
        fu3 fu3Var = this.s;
        ha5 ha5VarG = fu3Var != null ? fu3Var.G() : ha5.e;
        int i = ha5VarG.a;
        int i2 = ha5VarG.b;
        float f = BitmapDescriptorFactory.HUE_RED;
        float f2 = (i2 == 0 || i == 0) ? 0.0f : (i * ha5VarG.d) / i2;
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        if (!this.e) {
            f = f2;
        }
        L(aspectRatioFrameLayout, f);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public final void W() {
        boolean z;
        if (this.j != null) {
            fu3 fu3Var = this.s;
            if (fu3Var == null || fu3Var.getPlaybackState() != 2) {
                z = false;
            } else {
                int i = this.y;
                z = true;
                if (i != 2 && (i != 1 || !this.s.z())) {
                    z = false;
                }
            }
            this.j.setVisibility(z ? 0 : 8);
        }
    }

    public final void X() {
        c cVar = this.l;
        if (cVar == null || !this.t) {
            setContentDescription(null);
        } else if (cVar.k0()) {
            setContentDescription(this.E ? getResources().getString(c24.e) : null);
        } else {
            setContentDescription(getResources().getString(c24.l));
        }
    }

    public final void Y() {
        if (J() && this.D) {
            F();
        } else {
            K(false);
        }
    }

    public final void Z() {
        TextView textView = this.k;
        if (textView != null) {
            CharSequence charSequence = this.A;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.k.setVisibility(0);
            } else {
                fu3 fu3Var = this.s;
                if (fu3Var != null) {
                    fu3Var.i();
                }
                this.k.setVisibility(8);
            }
        }
    }

    public final void a0(boolean z) {
        fu3 fu3Var = this.s;
        boolean z2 = false;
        boolean z3 = (fu3Var == null || !fu3Var.p(30) || fu3Var.k().b()) ? false : true;
        if (!this.z && (!z3 || z)) {
            E();
            y();
            D();
        }
        if (z3) {
            boolean zC = C();
            boolean zB = B();
            if (!zC && !zB) {
                y();
                D();
            }
            View view = this.c;
            if (view != null && view.getVisibility() == 4 && I()) {
                z2 = true;
            }
            if (zB && !zC && z2) {
                y();
                T();
            } else if (zC && !zB && z2) {
                D();
            }
            if (zC || zB || !c0() || !(N(fu3Var) || O(this.x))) {
                E();
            }
        }
    }

    public final void b0() {
        Drawable drawable;
        ImageView imageView = this.g;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView$ScaleType imageView$ScaleType = ImageView$ScaleType.FIT_XY;
        if (this.w == 1) {
            width = getWidth() / getHeight();
            imageView$ScaleType = ImageView$ScaleType.CENTER_CROP;
        }
        if (this.g.getVisibility() == 0) {
            L(this.b, width);
        }
        this.g.setScaleType(imageView$ScaleType);
    }

    public final boolean c0() {
        if (this.v == 0) {
            return false;
        }
        fw3.n(this.h);
        return true;
    }

    public final boolean d0() {
        if (!this.t) {
            return false;
        }
        fw3.n(this.l);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        PlayerView$f playerView$f;
        super.dispatchDraw(canvas);
        if (Build$VERSION.SDK_INT == 34 && (playerView$f = this.f) != null && this.F) {
            playerView$f.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        fu3 fu3Var = this.s;
        if (fu3Var != null && fu3Var.p(16) && this.s.a()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zH = H(keyEvent.getKeyCode());
        if (zH && d0() && !this.l.k0()) {
            K(true);
            return true;
        }
        if (A(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            K(true);
            return true;
        }
        if (zH && d0()) {
            K(true);
        }
        return false;
    }

    public List<h3> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            arrayList.add(new h3$a(frameLayout, 4).b("Transparent overlay does not impact viewability").a());
        }
        c cVar = this.l;
        if (cVar != null) {
            arrayList.add(new h3$a(cVar, 1).a());
        }
        return p.copyOf(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) fw3.o(this.m, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.v;
    }

    public boolean getControllerAutoShow() {
        return this.C;
    }

    public boolean getControllerHideOnTouch() {
        return this.E;
    }

    public int getControllerShowTimeoutMs() {
        return this.B;
    }

    public Drawable getDefaultArtwork() {
        return this.x;
    }

    public int getImageDisplayMode() {
        return this.w;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.n;
    }

    public fu3 getPlayer() {
        return this.s;
    }

    public int getResizeMode() {
        fw3.n(this.b);
        return this.b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.v != 0;
    }

    public boolean getUseController() {
        return this.t;
    }

    public View getVideoSurfaceView() {
        return this.d;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!d0() || this.s == null) {
            return false;
        }
        K(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        U();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i) {
        fw3.s(i == 0 || this.h != null);
        if (this.v != i) {
            this.v = i;
            a0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout$b aspectRatioFrameLayout$b) {
        fw3.n(this.b);
        this.b.setAspectRatioListener(aspectRatioFrameLayout$b);
    }

    public void setControllerAnimationEnabled(boolean z) {
        fw3.n(this.l);
        this.l.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.C = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.D = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        fw3.n(this.l);
        this.E = z;
        X();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(c$d c_d) {
        fw3.n(this.l);
        this.l.setOnFullScreenModeChangedListener(c_d);
    }

    public void setControllerShowTimeoutMs(int i) {
        fw3.n(this.l);
        this.B = i;
        if (this.l.k0()) {
            R();
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(c$m c_m) {
        fw3.n(this.l);
        c$m c_m2 = this.u;
        if (c_m2 == c_m) {
            return;
        }
        if (c_m2 != null) {
            this.l.s0(c_m2);
        }
        this.u = c_m;
        if (c_m != null) {
            this.l.Y(c_m);
            setControllerVisibilityListener((PlayerView$d) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        fw3.s(this.k != null);
        this.A = charSequence;
        Z();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.x != drawable) {
            this.x = drawable;
            a0(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
        this.F = z;
    }

    public void setErrorMessageProvider(d91 d91Var) {
        if (d91Var != null) {
            Z();
        }
    }

    public void setFullscreenButtonClickListener(PlayerView$e playerView$e) {
        fw3.n(this.l);
        this.l.setOnFullScreenModeChangedListener(this.a);
    }

    public void setFullscreenButtonState(boolean z) {
        fw3.n(this.l);
        this.l.B0(z);
    }

    public void setImageDisplayMode(int i) {
        fw3.s(this.g != null);
        if (this.w != i) {
            this.w = i;
            b0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.z != z) {
            this.z = z;
            a0(false);
        }
    }

    public void setMediaRouteButtonViewProvider(dc5 dc5Var) {
        fw3.n(this.l);
        this.l.setMediaRouteButtonViewProvider(dc5Var);
    }

    public void setPlayer(fu3 fu3Var) {
        fw3.s(Looper.myLooper() == Looper.getMainLooper());
        fw3.d(fu3Var == null || fu3Var.t() == Looper.getMainLooper());
        fu3 fu3Var2 = this.s;
        if (fu3Var2 == fu3Var) {
            return;
        }
        if (fu3Var2 != null) {
            fu3Var2.O(this.a);
            if (fu3Var2.p(27)) {
                View view = this.d;
                if (view instanceof TextureView) {
                    fu3Var2.F((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    fu3Var2.P((SurfaceView) view);
                }
            }
            x(fu3Var2);
        }
        SubtitleView subtitleView = this.i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.s = fu3Var;
        if (d0()) {
            this.l.setPlayer(fu3Var);
        }
        W();
        Z();
        a0(true);
        if (fu3Var == null) {
            F();
            return;
        }
        if (fu3Var.p(27)) {
            View view2 = this.d;
            if (view2 instanceof TextureView) {
                fu3Var.w((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                fu3Var.f((SurfaceView) view2);
            }
            if (!fu3Var.p(30) || fu3Var.k().d(2)) {
                V();
            }
        }
        if (this.i != null && fu3Var.p(28)) {
            this.i.setCues(fu3Var.n().a);
        }
        fu3Var.C(this.a);
        setImageOutput(fu3Var);
        K(false);
    }

    public void setRepeatToggleModes(int i) {
        fw3.n(this.l);
        this.l.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        fw3.n(this.b);
        this.b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.y != i) {
            this.y = i;
            W();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowFastForwardButton(z);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        fw3.n(this.l);
        this.l.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        fw3.n(this.l);
        this.l.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        fw3.n(this.l);
        this.l.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        fw3.n(this.l);
        this.l.setTimeBarScrubbingEnabled(z);
    }

    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        fw3.s((z && this.l == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.t == z) {
            return;
        }
        this.t = z;
        boolean zD0 = d0();
        c cVar = this.l;
        if (zD0) {
            cVar.setPlayer(this.s);
        } else if (cVar != null) {
            cVar.e0();
            this.l.setPlayer(null);
        }
        X();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public final void x(fu3 fu3Var) {
        Class cls = this.p;
        if (cls == null || !cls.isAssignableFrom(fu3Var.getClass())) {
            return;
        }
        try {
            ((Method) fw3.n(this.q)).invoke(fu3Var, null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            t42.a(e);
        }
    }

    public final void y() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void setControllerVisibilityListener(PlayerView$d playerView$d) {
        if (playerView$d != null) {
            setControllerVisibilityListener((c$m) null);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerView(Context context) {
        this(context, null);
    }
}
