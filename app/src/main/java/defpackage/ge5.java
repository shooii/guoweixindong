package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ge5 implements wx2$a {
    public final String a;
    public final String b;

    public ge5(String str, String str2) {
        this.a = de.g(str);
        this.b = str2;
    }

    @Override // defpackage.wx2$a
    public void b(hu2$b hu2_b) {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numP = qc2.p(this.b);
                if (numP != null) {
                    hu2_b.s0(numP);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numP2 = qc2.p(this.b);
                if (numP2 != null) {
                    hu2_b.r0(numP2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numP3 = qc2.p(this.b);
                if (numP3 != null) {
                    hu2_b.t0(numP3);
                    break;
                }
                break;
            case "ALBUM":
                hu2_b.Q(this.b);
                break;
            case "GENRE":
                hu2_b.d0(this.b);
                break;
            case "TITLE":
                hu2_b.q0(this.b);
                break;
            case "DESCRIPTION":
                hu2_b.X(this.b);
                break;
            case "DISCNUMBER":
                Integer numP4 = qc2.p(this.b);
                if (numP4 != null) {
                    hu2_b.Y(numP4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                hu2_b.P(this.b);
                break;
            case "ARTIST":
                hu2_b.R(this.b);
                break;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ge5 ge5Var = (ge5) obj;
            if (this.a.equals(ge5Var.a) && this.b.equals(ge5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.a.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
