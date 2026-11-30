package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class x84$a {
    public final int version;

    public x84$a(int i) {
        this.version = i;
    }

    public abstract void createAllTables(cs4 cs4Var);

    public abstract void dropAllTables(cs4 cs4Var);

    public abstract void onCreate(cs4 cs4Var);

    public abstract void onOpen(cs4 cs4Var);

    public abstract void onPostMigrate(cs4 cs4Var);

    public abstract void onPreMigrate(cs4 cs4Var);

    public abstract x84$b onValidateSchema(cs4 cs4Var);

    @Deprecated
    public void validateMigration(cs4 cs4Var) {
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
