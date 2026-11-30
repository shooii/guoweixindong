package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ph2 {
    public static final Class a(uh2 uh2Var) {
        uh2Var.getClass();
        Class clsB = ((ua0) uh2Var).b();
        clsB.getClass();
        return clsB;
    }

    public static final Class b(uh2 uh2Var) {
        uh2Var.getClass();
        Class clsB = ((ua0) uh2Var).b();
        if (!clsB.isPrimitive()) {
            return clsB;
        }
        String name = clsB.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsB : Double.class;
            case 104431:
                return !name.equals("int") ? clsB : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsB : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsB : Character.class;
            case 3327612:
                return !name.equals("long") ? clsB : Long.class;
            case 3625364:
                return !name.equals("void") ? clsB : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsB : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsB : Float.class;
            case 109413500:
                return !name.equals("short") ? clsB : Short.class;
            default:
                return clsB;
        }
    }

    public static final uh2 c(Class cls) {
        cls.getClass();
        return r44.b(cls);
    }
}
