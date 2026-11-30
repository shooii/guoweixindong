package defpackage;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface be3 {
    default long getFeatures() {
        return 0L;
    }

    default gm1 getFieldWriter(String str) {
        long jA = wq1.a(str);
        gm1 fieldWriter = getFieldWriter(jA);
        if (fieldWriter == null) {
            long jB = wq1.b(str);
            if (jB != jA) {
                return getFieldWriter(jB);
            }
        }
        return fieldWriter;
    }

    default List getFieldWriters() {
        return Collections.EMPTY_LIST;
    }

    default boolean hasFilter(ig2 ig2Var) {
        return ig2Var.X(ig2$b.IgnoreNonFieldGetter.mask);
    }

    default void setFilter(op1 op1Var) {
        if (op1Var instanceof cz3) {
            setPropertyFilter((cz3) op1Var);
        }
        if (op1Var instanceof m85) {
            setValueFilter((m85) op1Var);
        }
        if (op1Var instanceof s33) {
            setNameFilter((s33) op1Var);
        }
        if (op1Var instanceof ez3) {
            setPropertyPreFilter((ez3) op1Var);
        }
    }

    default void write(ig2 ig2Var, Object obj) {
        write(ig2Var, obj, null, null, 0L);
    }

    void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j);

    default void writeArrayMapping(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.d) {
            writeArrayMappingJSONB(ig2Var, obj, obj2, type, j);
            return;
        }
        List fieldWriters = getFieldWriters();
        ig2Var.C0();
        int i = 0;
        if (hasFilter(ig2Var)) {
            ig2$a ig2_a = ig2Var.a;
            ez3 ez3VarO = ig2_a.o();
            m85 m85VarP = ig2_a.p();
            cz3 cz3VarN = ig2_a.n();
            int size = fieldWriters.size();
            while (i < size) {
                if (i != 0) {
                    ig2Var.T0();
                }
                gm1 gm1Var = (gm1) fieldWriters.get(i);
                if (ez3VarO == null || ez3VarO.process(ig2Var, obj, gm1Var.a)) {
                    Object objA = gm1Var.a(obj);
                    if (cz3VarN != null && !cz3VarN.apply(obj, gm1Var.a, objA)) {
                        ig2Var.G1();
                    } else if (m85VarP != null) {
                        Object objApply = m85VarP.apply(obj, gm1Var.a, objA);
                        if (objApply == null) {
                            ig2Var.G1();
                        } else {
                            gm1Var.d(ig2Var, objApply.getClass()).write(ig2Var, objA);
                        }
                    } else if (objA == null) {
                        ig2Var.G1();
                    } else {
                        gm1Var.d(ig2Var, objA.getClass()).write(ig2Var, objA);
                    }
                } else {
                    ig2Var.G1();
                }
                i++;
            }
        } else {
            int size2 = fieldWriters.size();
            while (i < size2) {
                if (i != 0) {
                    ig2Var.T0();
                }
                ((gm1) fieldWriters.get(i)).x(ig2Var, obj);
                i++;
            }
        }
        ig2Var.e();
    }

    default void writeArrayMappingJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        List fieldWriters = getFieldWriters();
        int size = fieldWriters.size();
        ig2Var.D0(size);
        for (int i = 0; i < size; i++) {
            ((gm1) fieldWriters.get(i)).x(ig2Var, obj);
        }
    }

    default void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        write(ig2Var, obj, obj2, type, j);
    }

    default boolean writeTypeInfo(ig2 ig2Var) {
        return false;
    }

    default void writeWithFilter(ig2 ig2Var, Object obj) {
        writeWithFilter(ig2Var, obj, null, null, 0L);
    }

    default void writeWithFilter(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        throw new UnsupportedOperationException();
    }

    default void setNameFilter(s33 s33Var) {
    }

    default void setPropertyFilter(cz3 cz3Var) {
    }

    default void setPropertyPreFilter(ez3 ez3Var) {
    }

    default void setValueFilter(m85 m85Var) {
    }

    default gm1 getFieldWriter(long j) {
        return null;
    }

    default void writeArrayMappingJSONB(ig2 ig2Var, Object obj) {
        writeArrayMappingJSONB(ig2Var, obj, null, null, 0L);
    }
}
