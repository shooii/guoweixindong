package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zp4$a implements zp4 {
    public final su0 b = new su0();

    @Override // defpackage.zp4
    public boolean a(zr1 zr1Var) {
        String str = zr1Var.o;
        return this.b.a(zr1Var) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
    }

    @Override // defpackage.zp4
    public xp4 b(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str != null) {
            switch (str) {
                case "application/x-mp4-cea-608":
                case "application/cea-608":
                    return new b90(str, zr1Var.L, 16000L);
                case "application/cea-708":
                    return new d90(zr1Var.L, zr1Var.r);
            }
        }
        if (this.b.a(zr1Var)) {
            eq4 eq4VarB = this.b.b(zr1Var);
            return new fx0(eq4VarB.getClass().getSimpleName().concat("Decoder"), eq4VarB);
        }
        b.a("Attempted to create decoder for unsupported MIME type: ", str);
        return null;
    }
}
