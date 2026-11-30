package defpackage;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jg6 {
    public final ArrayDeque a = new ArrayDeque();

    public /* synthetic */ jg6(gg6 gg6Var) {
    }

    public static /* bridge */ /* synthetic */ r86 a(jg6 jg6Var, r86 r86Var, r86 r86Var2) {
        jg6Var.b(r86Var);
        jg6Var.b(r86Var2);
        r86 fh6Var = (r86) jg6Var.a.pop();
        while (!jg6Var.a.isEmpty()) {
            fh6Var = new fh6((r86) jg6Var.a.pop(), fh6Var, null);
        }
        return fh6Var;
    }

    public static final int c(int i) {
        int iBinarySearch = Arrays.binarySearch(fh6.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public final void b(r86 r86Var) {
        if (!r86Var.zzh()) {
            if (!(r86Var instanceof fh6)) {
                xm5.a("Has a new type of ByteString been created? Found ".concat(String.valueOf(r86Var.getClass())));
                return;
            }
            fh6 fh6Var = (fh6) r86Var;
            b(fh6.zzg(fh6Var));
            b(fh6.zzx(fh6Var));
            return;
        }
        int iC = c(r86Var.zzd());
        ArrayDeque arrayDeque = this.a;
        int iZzc = fh6.zzc(iC + 1);
        if (arrayDeque.isEmpty() || ((r86) this.a.peek()).zzd() >= iZzc) {
            this.a.push(r86Var);
            return;
        }
        int iZzc2 = fh6.zzc(iC);
        r86 fh6Var2 = (r86) this.a.pop();
        while (!this.a.isEmpty() && ((r86) this.a.peek()).zzd() < iZzc2) {
            fh6Var2 = new fh6((r86) this.a.pop(), fh6Var2, null);
        }
        fh6 fh6Var3 = new fh6(fh6Var2, r86Var, null);
        while (!this.a.isEmpty()) {
            int iC2 = c(fh6Var3.zzd()) + 1;
            ArrayDeque arrayDeque2 = this.a;
            if (((r86) arrayDeque2.peek()).zzd() >= fh6.zzc(iC2)) {
                break;
            } else {
                fh6Var3 = new fh6((r86) this.a.pop(), fh6Var3, null);
            }
        }
        this.a.push(fh6Var3);
    }
}
