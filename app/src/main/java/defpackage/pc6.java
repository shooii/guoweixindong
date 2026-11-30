package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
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
public final class pc6 {
    public static final pc6 zza;
    public static final pc6 zzb;
    public static final pc6 zzc;
    public static final pc6 zzd;
    public static final pc6 zze;
    public static final pc6 zzf;
    public static final pc6 zzg;
    public static final pc6 zzh;
    public static final pc6 zzi;
    public static final pc6 zzj;
    private static final /* synthetic */ pc6[] zzk;
    private final Class zzl;

    static {
        pc6 pc6Var = new pc6("VOID", 0, Void.class, Void.class, null);
        zza = pc6Var;
        Class cls = Integer.TYPE;
        pc6 pc6Var2 = new pc6("INT", 1, cls, Integer.class, 0);
        zzb = pc6Var2;
        pc6 pc6Var3 = new pc6("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = pc6Var3;
        pc6 pc6Var4 = new pc6("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = pc6Var4;
        pc6 pc6Var5 = new pc6("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = pc6Var5;
        pc6 pc6Var6 = new pc6("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = pc6Var6;
        pc6 pc6Var7 = new pc6("STRING", 6, String.class, String.class, "");
        zzg = pc6Var7;
        pc6 pc6Var8 = new pc6("BYTE_STRING", 7, r86.class, r86.class, r86.zzb);
        zzh = pc6Var8;
        pc6 pc6Var9 = new pc6("ENUM", 8, cls, Integer.class, null);
        zzi = pc6Var9;
        pc6 pc6Var10 = new pc6("MESSAGE", 9, Object.class, Object.class, null);
        zzj = pc6Var10;
        zzk = new pc6[]{pc6Var, pc6Var2, pc6Var3, pc6Var4, pc6Var5, pc6Var6, pc6Var7, pc6Var8, pc6Var9, pc6Var10};
    }

    private pc6(String str, int i, Class cls, Class cls2, Object obj) {
        super(str, i);
        this.zzl = cls2;
    }

    public static pc6[] values() {
        return (pc6[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
