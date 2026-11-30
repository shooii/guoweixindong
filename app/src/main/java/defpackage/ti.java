package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ti extends j9 {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    public ti(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }

    @Override // defpackage.j9
    public String b() {
        return this.l;
    }

    @Override // defpackage.j9
    public String c() {
        return this.j;
    }

    @Override // defpackage.j9
    public String d() {
        return this.d;
    }

    @Override // defpackage.j9
    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j9) {
            j9 j9Var = (j9) obj;
            Integer num = this.a;
            if (num != null ? num.equals(j9Var.m()) : j9Var.m() == null) {
                String str = this.b;
                if (str != null ? str.equals(j9Var.j()) : j9Var.j() == null) {
                    String str2 = this.c;
                    if (str2 != null ? str2.equals(j9Var.f()) : j9Var.f() == null) {
                        String str3 = this.d;
                        if (str3 != null ? str3.equals(j9Var.d()) : j9Var.d() == null) {
                            String str4 = this.e;
                            if (str4 != null ? str4.equals(j9Var.l()) : j9Var.l() == null) {
                                String str5 = this.f;
                                if (str5 != null ? str5.equals(j9Var.k()) : j9Var.k() == null) {
                                    String str6 = this.g;
                                    if (str6 != null ? str6.equals(j9Var.h()) : j9Var.h() == null) {
                                        String str7 = this.h;
                                        if (str7 != null ? str7.equals(j9Var.e()) : j9Var.e() == null) {
                                            String str8 = this.i;
                                            if (str8 != null ? str8.equals(j9Var.g()) : j9Var.g() == null) {
                                                String str9 = this.j;
                                                if (str9 != null ? str9.equals(j9Var.c()) : j9Var.c() == null) {
                                                    String str10 = this.k;
                                                    if (str10 != null ? str10.equals(j9Var.i()) : j9Var.i() == null) {
                                                        String str11 = this.l;
                                                        if (str11 != null ? str11.equals(j9Var.b()) : j9Var.b() == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.j9
    public String f() {
        return this.c;
    }

    @Override // defpackage.j9
    public String g() {
        return this.i;
    }

    @Override // defpackage.j9
    public String h() {
        return this.g;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // defpackage.j9
    public String i() {
        return this.k;
    }

    @Override // defpackage.j9
    public String j() {
        return this.b;
    }

    @Override // defpackage.j9
    public String k() {
        return this.f;
    }

    @Override // defpackage.j9
    public String l() {
        return this.e;
    }

    @Override // defpackage.j9
    public Integer m() {
        return this.a;
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.a + ", model=" + this.b + ", hardware=" + this.c + ", device=" + this.d + ", product=" + this.e + ", osBuild=" + this.f + ", manufacturer=" + this.g + ", fingerprint=" + this.h + ", locale=" + this.i + ", country=" + this.j + ", mccMnc=" + this.k + ", applicationBuild=" + this.l + "}";
    }

    public /* synthetic */ ti(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ti$a ti_a) {
        this(num, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }
}
