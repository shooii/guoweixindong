package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uk6 {
    public static final uk6 zza;
    public static final uk6 zzb;
    public static final uk6 zzc;
    public static final uk6 zzd;
    public static final uk6 zze;
    public static final uk6 zzf;
    public static final uk6 zzg;
    public static final uk6 zzh;
    public static final uk6 zzi;
    public static final uk6 zzj;
    public static final uk6 zzk;
    public static final uk6 zzl;
    public static final uk6 zzm;
    public static final uk6 zzn;
    public static final uk6 zzo;
    public static final uk6 zzp;
    public static final uk6 zzq;
    public static final uk6 zzr;
    private static final /* synthetic */ uk6[] zzs;
    private final xk6 zzt;

    static {
        uk6 uk6Var = new uk6("DOUBLE", 0, xk6.DOUBLE, 1);
        zza = uk6Var;
        uk6 uk6Var2 = new uk6("FLOAT", 1, xk6.FLOAT, 5);
        zzb = uk6Var2;
        xk6 xk6Var = xk6.LONG;
        uk6 uk6Var3 = new uk6("INT64", 2, xk6Var, 0);
        zzc = uk6Var3;
        uk6 uk6Var4 = new uk6("UINT64", 3, xk6Var, 0);
        zzd = uk6Var4;
        xk6 xk6Var2 = xk6.INT;
        uk6 uk6Var5 = new uk6("INT32", 4, xk6Var2, 0);
        zze = uk6Var5;
        uk6 uk6Var6 = new uk6("FIXED64", 5, xk6Var, 1);
        zzf = uk6Var6;
        uk6 uk6Var7 = new uk6("FIXED32", 6, xk6Var2, 5);
        zzg = uk6Var7;
        uk6 uk6Var8 = new uk6("BOOL", 7, xk6.BOOLEAN, 0);
        zzh = uk6Var8;
        uk6 uk6Var9 = new uk6("STRING", 8, xk6.STRING, 2);
        zzi = uk6Var9;
        xk6 xk6Var3 = xk6.MESSAGE;
        uk6 uk6Var10 = new uk6("GROUP", 9, xk6Var3, 3);
        zzj = uk6Var10;
        uk6 uk6Var11 = new uk6("MESSAGE", 10, xk6Var3, 2);
        zzk = uk6Var11;
        uk6 uk6Var12 = new uk6("BYTES", 11, xk6.BYTE_STRING, 2);
        zzl = uk6Var12;
        uk6 uk6Var13 = new uk6("UINT32", 12, xk6Var2, 0);
        zzm = uk6Var13;
        uk6 uk6Var14 = new uk6("ENUM", 13, xk6.ENUM, 0);
        zzn = uk6Var14;
        uk6 uk6Var15 = new uk6("SFIXED32", 14, xk6Var2, 5);
        zzo = uk6Var15;
        uk6 uk6Var16 = new uk6("SFIXED64", 15, xk6Var, 1);
        zzp = uk6Var16;
        uk6 uk6Var17 = new uk6("SINT32", 16, xk6Var2, 0);
        zzq = uk6Var17;
        uk6 uk6Var18 = new uk6("SINT64", 17, xk6Var, 0);
        zzr = uk6Var18;
        zzs = new uk6[]{uk6Var, uk6Var2, uk6Var3, uk6Var4, uk6Var5, uk6Var6, uk6Var7, uk6Var8, uk6Var9, uk6Var10, uk6Var11, uk6Var12, uk6Var13, uk6Var14, uk6Var15, uk6Var16, uk6Var17, uk6Var18};
    }

    private uk6(String str, int i, xk6 xk6Var, int i2) {
        super(str, i);
        this.zzt = xk6Var;
    }

    public static uk6[] values() {
        return (uk6[]) zzs.clone();
    }

    public final xk6 zza() {
        return this.zzt;
    }
}
