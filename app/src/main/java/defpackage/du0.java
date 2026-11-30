package defpackage;

import android.content.Context;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.p;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class du0 implements m54 {
    public final Context a;
    public final xt0 b;
    public boolean e;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean l;
    public int c = 0;
    public long d = 5000;
    public tt2 f = tt2.a;
    public long k = -9223372036854775807L;

    public du0(Context context) {
        this.a = context;
        this.b = new xt0(context);
    }

    @Override // defpackage.m54
    public p[] a(Handler handler, fa5 fa5Var, dh dhVar, ox4 ox4Var, iy2 iy2Var) {
        Handler handler2;
        ArrayList arrayList = new ArrayList();
        l(this.a, this.c, this.f, this.e, handler, fa5Var, this.d, arrayList);
        eh ehVarD = d(this.a, this.g, this.h);
        if (ehVarD != null) {
            handler2 = handler;
            c(this.a, this.c, this.f, this.e, ehVarD, handler2, dhVar, arrayList);
        } else {
            handler2 = handler;
        }
        k(this.a, ox4Var, handler2.getLooper(), this.c, arrayList);
        h(this.a, iy2Var, handler2.getLooper(), this.c, arrayList);
        e(this.a, this.c, arrayList);
        f(this.a, arrayList);
        i(this.a, handler2, this.c, arrayList);
        return (p[]) arrayList.toArray(new p[0]);
    }

    @Override // defpackage.m54
    public p b(p pVar, Handler handler, fa5 fa5Var, dh dhVar, ox4 ox4Var, iy2 iy2Var) {
        if (pVar.f() == 2) {
            return j(pVar, this.a, this.c, this.f, this.e, handler, fa5Var, this.d);
        }
        return null;
    }

    public void c(Context context, int i, tt2 tt2Var, boolean z, eh ehVar, Handler handler, dh dhVar, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        arrayList.add(new kt2(context, m(), tt2Var, z, handler, dhVar, ehVar));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (p) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, dh.class, eh.class).newInstance(context, handler, dhVar, ehVar));
                    nn2.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (Exception e) {
                wk0.a("Error instantiating MIDI extension", e);
                return;
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                i3 = i2 + 1;
                try {
                    arrayList.add(i2, (p) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, dh.class, eh.class).newInstance(handler, dhVar, ehVar));
                    nn2.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused3) {
                    i2 = i3;
                    i3 = i2;
                }
            } catch (ClassNotFoundException unused4) {
            }
            try {
                try {
                    i4 = i3 + 1;
                    try {
                        arrayList.add(i3, (p) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, dh.class, eh.class).newInstance(handler, dhVar, ehVar));
                        nn2.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused5) {
                        i3 = i4;
                        i4 = i3;
                    }
                } catch (Exception e2) {
                    wk0.a("Error instantiating FLAC extension", e2);
                    return;
                }
            } catch (ClassNotFoundException unused6) {
            }
            try {
                try {
                    i5 = i4 + 1;
                    try {
                        arrayList.add(i4, (p) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, dh.class, eh.class).newInstance(handler, dhVar, ehVar));
                        nn2.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    } catch (ClassNotFoundException unused7) {
                        i4 = i5;
                        i5 = i4;
                    }
                } catch (ClassNotFoundException unused8) {
                }
                try {
                    try {
                        i6 = i5 + 1;
                        try {
                            arrayList.add(i5, (p) Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, Handler.class, dh.class, eh.class).newInstance(context, handler, dhVar, ehVar));
                            nn2.f("DefaultRenderersFactory", "Loaded LibiamfAudioRenderer.");
                        } catch (ClassNotFoundException unused9) {
                            i5 = i6;
                            i6 = i5;
                        }
                    } catch (Exception e3) {
                        wk0.a("Error instantiating IAMF extension", e3);
                        return;
                    }
                } catch (ClassNotFoundException unused10) {
                }
                try {
                    arrayList.add(i6, (p) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, dh.class, eh.class).newInstance(handler, dhVar, ehVar));
                    nn2.f("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                } catch (ClassNotFoundException unused11) {
                } catch (Exception e4) {
                    wk0.a("Error instantiating MPEG-H extension", e4);
                }
            } catch (Exception e5) {
                wk0.a("Error instantiating FFmpeg extension", e5);
            }
        } catch (Exception e6) {
            wk0.a("Error instantiating Opus extension", e6);
        }
    }

    public eh d(Context context, boolean z, boolean z2) {
        return new ms0$f(context).i(z).h(z2).g();
    }

    public void e(Context context, int i, ArrayList arrayList) {
        arrayList.add(new k50());
    }

    public void f(Context context, ArrayList arrayList) {
        g(arrayList);
    }

    public void g(ArrayList arrayList) {
        arrayList.add(new q72(n(this.a), null));
    }

    public void h(Context context, iy2 iy2Var, Looper looper, int i, ArrayList arrayList) {
        arrayList.add(new jy2(iy2Var, looper));
        arrayList.add(new jy2(iy2Var, looper));
    }

    public p j(p pVar, Context context, int i, tt2 tt2Var, boolean z, Handler handler, fa5 fa5Var, long j) {
        if (!this.i || pVar.getClass() != au2.class) {
            return null;
        }
        au2$d au2_dP = new au2$d(context).s(m()).x(tt2Var).r(j).t(z).u(handler).v(fa5Var).w(50).q(this.j).p(this.k);
        if (Build$VERSION.SDK_INT >= 34) {
            au2_dP = au2_dP.o(this.l);
        }
        return au2_dP.n();
    }

    public void k(Context context, ox4 ox4Var, Looper looper, int i, ArrayList arrayList) {
        arrayList.add(new px4(ox4Var, looper));
    }

    public void l(Context context, int i, tt2 tt2Var, boolean z, Handler handler, fa5 fa5Var, long j, ArrayList arrayList) {
        char c;
        int i2;
        int i3;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        au2$d au2_dP = new au2$d(context).s(m()).x(tt2Var).r(j).t(z).u(handler).v(fa5Var).w(50).q(this.j).p(this.k);
        if (Build$VERSION.SDK_INT >= 34) {
            au2_dP = au2_dP.o(this.l);
        }
        arrayList.add(au2_dP.n());
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                c = 3;
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (p) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, fa5.class, cls).newInstance(Long.valueOf(j), handler, fa5Var, 50));
                        nn2.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i2;
                        i2 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                }
            } catch (Exception e) {
                wk0.a("Error instantiating VP9 extension", e);
                return;
            }
        } catch (ClassNotFoundException unused3) {
            c = 3;
        }
        try {
            try {
                Class<?> cls3 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                Class<?>[] clsArr = new Class[4];
                clsArr[0] = cls2;
                clsArr[1] = Handler.class;
                clsArr[2] = fa5.class;
                clsArr[c] = cls;
                Constructor<?> constructor = cls3.getConstructor(clsArr);
                Object[] objArr = new Object[4];
                objArr[0] = Long.valueOf(j);
                objArr[1] = handler;
                objArr[2] = fa5Var;
                objArr[c] = 50;
                p pVar = (p) constructor.newInstance(objArr);
                i3 = i2 + 1;
                try {
                    arrayList.add(i2, pVar);
                    nn2.f("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                } catch (ClassNotFoundException unused4) {
                    i2 = i3;
                    i3 = i2;
                }
            } catch (Exception e2) {
                wk0.a("Error instantiating AV1 extension", e2);
                return;
            }
        } catch (ClassNotFoundException unused5) {
        }
        try {
            Class<?> cls4 = Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer");
            Class<?>[] clsArr2 = new Class[4];
            clsArr2[0] = cls2;
            clsArr2[1] = Handler.class;
            clsArr2[2] = fa5.class;
            clsArr2[c] = cls;
            Constructor<?> constructor2 = cls4.getConstructor(clsArr2);
            Object[] objArr2 = new Object[4];
            objArr2[0] = Long.valueOf(j);
            objArr2[1] = handler;
            objArr2[2] = fa5Var;
            objArr2[c] = 50;
            arrayList.add(i3, (p) constructor2.newInstance(objArr2));
            nn2.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
        } catch (ClassNotFoundException unused6) {
        } catch (Exception e3) {
            wk0.a("Error instantiating FFmpeg extension", e3);
        }
    }

    public jt2$b m() {
        return this.b;
    }

    public q62$a n(Context context) {
        return new zq$b(context);
    }

    public void i(Context context, Handler handler, int i, ArrayList arrayList) {
    }
}
