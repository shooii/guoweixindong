package defpackage;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class r0 {
    public final kq a;
    public final bx1 b;

    public r0(kq kqVar) {
        this.a = kqVar;
        this.b = new bx1(kqVar);
    }

    public static r0 a(kq kqVar) {
        if (kqVar.c(1)) {
            return new i(kqVar);
        }
        if (!kqVar.c(2)) {
            return new ka(kqVar);
        }
        int iG = bx1.g(kqVar, 1, 4);
        if (iG == 4) {
            return new c(kqVar);
        }
        if (iG == 5) {
            return new d(kqVar);
        }
        int iG2 = bx1.g(kqVar, 1, 5);
        if (iG2 == 12) {
            return new e(kqVar);
        }
        if (iG2 == 13) {
            return new f(kqVar);
        }
        switch (bx1.g(kqVar, 1, 7)) {
            case 56:
                return new g(kqVar, "310", "11");
            case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                return new g(kqVar, "320", "11");
            case 58:
                return new g(kqVar, "310", "13");
            case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                return new g(kqVar, "320", "13");
            case 60:
                return new g(kqVar, "310", "15");
            case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                return new g(kqVar, "320", "15");
            case 62:
                return new g(kqVar, "310", "17");
            case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                return new g(kqVar, "320", "17");
            default:
                uk5.a("unknown decoder: ".concat(String.valueOf(kqVar)));
                return null;
        }
    }

    public final bx1 b() {
        return this.b;
    }

    public final kq c() {
        return this.a;
    }

    public abstract String d();
}
