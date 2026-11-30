package defpackage;

import android.util.Pair;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class st {
    public static final byte[] a = f85.s0("OpusHead");

    public static b25 A(op3 op3Var, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            op3Var.f0(i5);
            int iZ = op3Var.z();
            if (op3Var.z() == 1952804451) {
                int iQ = q(op3Var.z());
                op3Var.g0(1);
                if (iQ == 0) {
                    op3Var.g0(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iQ2 = op3Var.Q();
                    i3 = iQ2 & 15;
                    i4 = (iQ2 & 240) >> 4;
                }
                boolean z = op3Var.Q() == 1;
                int iQ3 = op3Var.Q();
                byte[] bArr2 = new byte[16];
                op3Var.u(bArr2, 0, 16);
                if (z && iQ3 == 0) {
                    int iQ4 = op3Var.Q();
                    bArr = new byte[iQ4];
                    op3Var.u(bArr, 0, iQ4);
                }
                return new b25(z, str, iQ3, bArr2, i4, i3, bArr);
            }
            i5 += iZ;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r26v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v7 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r27v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v11 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r27v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v7 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r27v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v9 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: st$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: st$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: st$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v7 ??, new type: st$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v6 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v11 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v12 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v13 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v30 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v32 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v8 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v9 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v18 ??, new type: int[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v3 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static defpackage.h25 B(defpackage.a25 r43, defpackage.f23$b r44, defpackage.ax1 r45, boolean r46) {
        /*
            Method dump skipped, instruction units count: 1654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.B(a25, f23$b, ax1, boolean):h25");
    }

    public static st$d C(op3 op3Var, int i, int i2) throws rp3 {
        op3Var.f0(i + 8);
        int iG = op3Var.g();
        while (iG - i < i2) {
            op3Var.f0(iG);
            int iZ = op3Var.z();
            qd1.a(iZ > 0, "childAtomSize must be positive");
            if (op3Var.z() == 1937011305) {
                op3Var.g0(4);
                int iQ = op3Var.Q();
                return new st$d(new st$g((iQ & 1) == 1, (iQ & 2) == 2, (iQ & 8) == 8));
            }
            iG += iZ;
        }
        return null;
    }

    public static st$h D(op3 op3Var, st$k st_k, String str, w31 w31Var, boolean z) throws rp3 {
        op3Var.f0(12);
        int iZ = op3Var.z();
        st$h st_h = new st$h(iZ);
        for (int i = 0; i < iZ; i++) {
            int iG = op3Var.g();
            int iZ2 = op3Var.z();
            qd1.a(iZ2 > 0, "childAtomSize must be positive");
            int iZ3 = op3Var.z();
            if (iZ3 == 1635148593 || iZ3 == 1635148595 || iZ3 == 1701733238 || iZ3 == 1831958048 || iZ3 == 1836070006 || iZ3 == 1752589105 || iZ3 == 1751479857 || iZ3 == 1932670515 || iZ3 == 1211250227 || iZ3 == 1748121139 || iZ3 == 1987063864 || iZ3 == 1987063865 || iZ3 == 1635135537 || iZ3 == 1685479798 || iZ3 == 1685479729 || iZ3 == 1685481573 || iZ3 == 1685481521 || iZ3 == 1634760241) {
                L(op3Var, iZ3, iG, iZ2, st$k.c(st_k), str, st$k.d(st_k), w31Var, st_h, i);
            } else if (iZ3 == 1836069985 || iZ3 == 1701733217 || iZ3 == 1633889587 || iZ3 == 1700998451 || iZ3 == 1633889588 || iZ3 == 1835823201 || iZ3 == 1685353315 || iZ3 == 1685353317 || iZ3 == 1685353320 || iZ3 == 1685353324 || iZ3 == 1685353336 || iZ3 == 1935764850 || iZ3 == 1935767394 || iZ3 == 1819304813 || iZ3 == 1936684916 || iZ3 == 1953984371 || iZ3 == 778924082 || iZ3 == 778924083 || iZ3 == 1835557169 || iZ3 == 1835560241 || iZ3 == 1634492771 || iZ3 == 1634492791 || iZ3 == 1970037111 || iZ3 == 1332770163 || iZ3 == 1716281667 || iZ3 == 1767992678 || iZ3 == 1768973165 || iZ3 == 1718641517) {
                i(op3Var, iZ3, iG, iZ2, st$k.c(st_k), str, z, w31Var, st_h, i);
            } else if (iZ3 == 1414810956 || iZ3 == 1954034535 || iZ3 == 2004251764 || iZ3 == 1937010800 || iZ3 == 1664495672 || iZ3 == 1836070003) {
                st$h st_h2 = st_h;
                E(op3Var, iZ3, iG, iZ2, st_k, str, st_h2);
                st_h = st_h2;
            } else if (iZ3 == 1835365492) {
                v(op3Var, iZ3, iG, st$k.c(st_k), st_h);
            } else if (iZ3 == 1667329389) {
                st_h.b = new zr1$b().i0(st$k.c(st_k)).y0("application/x-camera-motion").P();
            }
            op3Var.f0(iG + iZ2);
        }
        return st_h;
    }

    public static void E(op3 op3Var, int i, int i2, int i3, st$k st_k, String str, st$h st_h) {
        op3Var.f0(i2 + 16);
        String str2 = "application/ttml+xml";
        p pVarOf = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i4 = i3 - 16;
                byte[] bArr = new byte[i4];
                op3Var.u(bArr, 0, i4);
                pVarOf = p.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else if (i == 1664495672) {
                st_h.d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                if (i != 1836070003) {
                    mq5.a();
                    return;
                }
                int iG = op3Var.g();
                op3Var.g0(4);
                if (op3Var.z() == 1702061171) {
                    st$c st_cN = n(op3Var, iG);
                    if (st$c.d(st_cN) == null || st$c.d(st_cN).length != 64) {
                        return;
                    }
                    pVarOf = p.of(f85.s0(d(st$c.d(st_cN), st$k.e(st_k), st$k.f(st_k))));
                    str2 = "application/vobsub";
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            st_h.b = new zr1$b().i0(st$k.c(st_k)).y0(str2).n0(str).C0(j).k0(pVarOf).P();
        }
    }

    public static st$k F(op3 op3Var) {
        long j;
        op3Var.f0(8);
        int iQ = q(op3Var.z());
        op3Var.g0(iQ == 0 ? 8 : 16);
        int iZ = op3Var.z();
        op3Var.g0(4);
        int iG = op3Var.g();
        int i = iQ == 0 ? 4 : 8;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= i) {
                op3Var.g0(i);
                break;
            }
            if (op3Var.f()[iG + i2] != -1) {
                long jS = iQ == 0 ? op3Var.S() : op3Var.X();
                if (jS == 0) {
                    break;
                }
                j = jS;
                break;
            }
            i2++;
        }
        op3Var.g0(10);
        int i3 = 0;
        long j2 = j;
        int iY = op3Var.Y();
        op3Var.g0(4);
        int iZ2 = op3Var.z();
        int iZ3 = op3Var.z();
        op3Var.g0(4);
        int iZ4 = op3Var.z();
        int iZ5 = op3Var.z();
        if (iZ2 == 0 && iZ3 == 65536 && ((iZ4 == -65536 || iZ4 == 65536) && iZ5 == 0)) {
            i3 = 90;
        } else if (iZ2 == 0 && iZ3 == -65536 && ((iZ4 == 65536 || iZ4 == -65536) && iZ5 == 0)) {
            i3 = 270;
        } else if ((iZ2 == -65536 || iZ2 == 65536) && iZ3 == 0 && iZ4 == 0 && iZ5 == -65536) {
            i3 = 180;
        }
        int i4 = i3;
        op3Var.g0(16);
        short sM = op3Var.M();
        op3Var.g0(2);
        return new st$k(iZ, j2, iY, i4, sM, op3Var.M());
    }

    public static a25 G(f23$b f23_b, f23$c f23_c, long j, w31 w31Var, boolean z, boolean z2) throws rp3 {
        long[] jArr;
        long[] jArr2;
        zr1 zr1VarP;
        f23$b f23_bD;
        Pair pairM;
        f23$b f23_b2 = (f23$b) fw3.n(f23_b.d(1835297121));
        int iF = f(r(((f23$c) fw3.n(f23_b2.e(1751411826))).b));
        if (iF == -1) {
            return null;
        }
        st$k st_kF = F(((f23$c) fw3.n(f23_b.e(1953196132))).b);
        long jA = j == -9223372036854775807L ? st$k.a(st_kF) : j;
        long j2 = w(f23_c.b).c;
        long jY0 = jA != -9223372036854775807L ? f85.Y0(jA, 1000000L, j2) : -9223372036854775807L;
        f23$b f23_b3 = (f23$b) fw3.n(((f23$b) fw3.n(f23_b2.d(1835626086))).d(1937007212));
        st$e st_eT = t(((f23$c) fw3.n(f23_b2.e(1835296868))).b);
        f23$c f23_cE = f23_b3.e(1937011556);
        if (f23_cE == null) {
            nn2.h("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
            return null;
        }
        st$h st_hD = D(f23_cE.b, st_kF, st$e.a(st_eT), w31Var, z2);
        if (z || (f23_bD = f23_b.d(1701082227)) == null || (pairM = m(f23_bD)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM.first;
            jArr2 = (long[]) pairM.second;
            jArr = jArr3;
        }
        if (st_hD.b == null) {
            return null;
        }
        if (st$k.b(st_kF) != 0) {
            e23 e23Var = new e23(st$k.b(st_kF));
            zr1$b zr1_bB = st_hD.b.b();
            wx2 wx2Var = st_hD.b.l;
            zr1VarP = zr1_bB.r0(wx2Var != null ? wx2Var.a(e23Var) : new wx2(e23Var)).P();
        } else {
            zr1VarP = st_hD.b;
        }
        return new a25(st$k.c(st_kF), iF, st$e.b(st_eT), j2, jY0, st$e.c(st_eT), zr1VarP, st_hD.d, st_hD.a, st_hD.c, jArr, jArr2);
    }

    public static List H(f23$b f23_b, ax1 ax1Var, long j, w31 w31Var, boolean z, boolean z2, uv1 uv1Var, boolean z3) {
        a25 a25Var;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < f23_b.d.size(); i++) {
            f23$b f23_b2 = (f23$b) f23_b.d.get(i);
            if (f23_b2.a == 1953653099 && (a25Var = (a25) uv1Var.apply(G(f23_b2, (f23$c) fw3.n(f23_b.e(1836476516)), j, w31Var, z, z2))) != null) {
                arrayList.add(B(a25Var, (f23$b) fw3.n(((f23$b) fw3.n(((f23$b) fw3.n(f23_b2.d(1835297121))).d(1835626086))).d(1937007212)), ax1Var, z3));
            }
        }
        return arrayList;
    }

    public static wx2 I(f23$c f23_c) {
        op3 op3Var = f23_c.b;
        op3Var.f0(8);
        wx2 wx2Var = new wx2(new wx2$a[0]);
        while (op3Var.a() >= 8) {
            int iG = op3Var.g();
            int iZ = op3Var.z();
            int iZ2 = op3Var.z();
            if (iZ2 == 1835365473) {
                op3Var.f0(iG);
                wx2Var = wx2Var.b(J(op3Var, iG + iZ));
            } else if (iZ2 == 1936553057) {
                op3Var.f0(iG);
                wx2Var = wx2Var.b(nj4.b(op3Var, iG + iZ));
            } else if (iZ2 == -1451722374) {
                wx2Var = wx2Var.b(M(op3Var));
            }
            op3Var.f0(iG + iZ);
        }
        return wx2Var;
    }

    public static wx2 J(op3 op3Var, int i) {
        op3Var.g0(8);
        g(op3Var);
        while (op3Var.g() < i) {
            int iG = op3Var.g();
            int iZ = op3Var.z();
            if (op3Var.z() == 1768715124) {
                op3Var.f0(iG);
                return s(op3Var, iG + iZ);
            }
            op3Var.f0(iG + iZ);
        }
        return null;
    }

    public static st$l K(op3 op3Var, int i, int i2) throws rp3 {
        op3Var.f0(i + 8);
        int iG = op3Var.g();
        st$d st_dC = null;
        while (iG - i < i2) {
            op3Var.f0(iG);
            int iZ = op3Var.z();
            qd1.a(iZ > 0, "childAtomSize must be positive");
            if (op3Var.z() == 1702454643) {
                st_dC = C(op3Var, iG, iZ);
            }
            iG += iZ;
        }
        if (st_dC == null) {
            return null;
        }
        return new st$l(st_dC);
    }

    /* JADX WARN: Code duplicated, block: B:213:0x0500  */
    public static void L(op3 op3Var, int i, int i2, int i3, int i4, String str, int i5, w31 w31Var, st$h st_h, int i6) throws rp3 {
        String str2;
        byte[] bArr;
        String str3;
        String str4;
        int i7;
        String str5;
        int iJ;
        int i8;
        List list;
        String str6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = i2;
        int i15 = i3;
        w31 w31VarB = w31Var;
        st$h st_h2 = st_h;
        op3Var.f0(i14 + 16);
        op3Var.g0(16);
        int iY = op3Var.Y();
        int iY2 = op3Var.Y();
        op3Var.g0(50);
        int iG = op3Var.g();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair pairZ = z(op3Var, i14, i15);
            if (pairZ != null) {
                iIntValue = ((Integer) pairZ.first).intValue();
                w31VarB = w31VarB == null ? null : w31VarB.b(((b25) pairZ.second).b);
                st_h2.a[i6] = (b25) pairZ.second;
            }
            op3Var.f0(iG);
        }
        String str7 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str2 = "video/mpeg";
        } else {
            str2 = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fX = 1.0f;
        int i16 = 8;
        int i17 = 8;
        ByteBuffer byteBuffer = null;
        v21 v21VarA = null;
        List listOf = null;
        String strF = null;
        byte[] bArrY = null;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int iK = -1;
        st$a st_aK = null;
        st$c st_cN = null;
        o33$k o33_k = null;
        boolean z = false;
        while (true) {
            if (iG - i14 >= i15) {
                bArr = null;
                break;
            }
            op3Var.f0(iG);
            int iG2 = op3Var.g();
            int iZ = op3Var.z();
            if (iZ == 0 && op3Var.g() - i2 == i15) {
                bArr = null;
                break;
            }
            qd1.a(iZ > 0, "childAtomSize must be positive");
            int iZ2 = op3Var.z();
            if (iZ2 == 1635148611) {
                qd1.a(str2 == null, null);
                op3Var.f0(iG2 + 8);
                el elVarB = el.b(op3Var);
                List list2 = elVarB.a;
                st_h2.c = elVarB.b;
                if (!z) {
                    fX = elVarB.k;
                }
                String str8 = elVarB.l;
                int i25 = elVarB.j;
                int i26 = elVarB.g;
                int i27 = elVarB.h;
                listOf = list2;
                int i28 = elVarB.i;
                int i29 = elVarB.e;
                i7 = iG;
                str5 = str7;
                iJ = i26;
                i8 = i27;
                iK = i28;
                str6 = "video/avc";
                i17 = elVarB.f;
                i16 = i29;
                strF = str8;
                i19 = i25;
            } else {
                i7 = iG;
                if (iZ2 == 1752589123) {
                    qd1.a(str2 == null, null);
                    op3Var.f0(iG2 + 8);
                    t02 t02VarA = t02.a(op3Var);
                    List list3 = t02VarA.a;
                    st_h2.c = t02VarA.b;
                    if (!z) {
                        fX = t02VarA.n;
                    }
                    int i30 = t02VarA.o;
                    int i31 = t02VarA.c;
                    String str9 = t02VarA.p;
                    int i32 = t02VarA.m;
                    listOf = list3;
                    if (i32 != -1) {
                        i18 = i32;
                    }
                    int i33 = t02VarA.f;
                    int i34 = t02VarA.g;
                    int i35 = t02VarA.j;
                    int i36 = t02VarA.k;
                    int i37 = t02VarA.l;
                    int i38 = t02VarA.h;
                    int i39 = t02VarA.i;
                    i22 = i34;
                    i16 = i38;
                    o33_k = t02VarA.q;
                    w31VarB = w31VarB;
                    str6 = "video/hevc";
                    iIntValue = iIntValue;
                    str5 = str7;
                    iJ = i35;
                    i8 = i36;
                    iK = i37;
                    i19 = i30;
                    i20 = i31;
                    i21 = i33;
                    strF = str9;
                    i17 = i39;
                } else {
                    str5 = str7;
                    if (iZ2 == 1818785347) {
                        qd1.a("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                        o33$k o33_k2 = o33_k;
                        qd1.a(o33_k2 != null && o33_k2.b.size() >= 2, "must have at least two layers");
                        op3Var.f0(iG2 + 8);
                        t02 t02VarC = t02.c(op3Var, (o33$k) fw3.n(o33_k2));
                        qd1.a(st_h2.c == t02VarC.b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i40 = t02VarC.j;
                        int i41 = i23;
                        if (i40 != -1) {
                            qd1.a(i41 == i40, "colorSpace must be the same for both views");
                        }
                        int i42 = t02VarC.k;
                        int i43 = i24;
                        if (i42 != -1) {
                            qd1.a(i43 == i42, "colorRange must be the same for both views");
                        }
                        int i44 = t02VarC.l;
                        if (i44 != -1) {
                            int i45 = iK;
                            i13 = i45;
                            qd1.a(i45 == i44, "colorTransfer must be the same for both views");
                        } else {
                            i13 = iK;
                        }
                        qd1.a(i16 == t02VarC.h, "bitdepthLuma must be the same for both views");
                        qd1.a(i17 == t02VarC.i, "bitdepthChroma must be the same for both views");
                        List listN = listOf;
                        if (listN != null) {
                            listN = p.builder().l(listN).l(t02VarC.a).n();
                        } else {
                            qd1.a(false, "initializationData must be already set from hvcC atom");
                        }
                        o33_k = o33_k2;
                        w31VarB = w31VarB;
                        str6 = "video/mv-hevc";
                        iIntValue = iIntValue;
                        i8 = i43;
                        iJ = i41;
                        iK = i13;
                        strF = t02VarC.p;
                        listOf = listN;
                    } else {
                        List listL = listOf;
                        iJ = i23;
                        i8 = i24;
                        iK = iK;
                        o33$k o33_k3 = o33_k;
                        if (iZ2 == 1986361461) {
                            st$l st_lK = K(op3Var, iG2, iZ);
                            if (st_lK == null || st$l.a(st_lK) == null) {
                                i12 = i18;
                                i18 = i12;
                            } else if (o33_k3 == null || o33_k3.b.size() < 2) {
                                i12 = i18;
                                if (i12 == -1) {
                                    i18 = st$g.a(st$d.a(st$l.a(st_lK))) ? 5 : 4;
                                } else {
                                    i18 = i12;
                                }
                            } else {
                                qd1.a(st_lK.b(), "both eye views must be marked as available");
                                qd1.a(!st$g.a(st$d.a(st$l.a(st_lK))), "for MV-HEVC, eye_views_reversed must be set to false");
                                i12 = i18;
                                i18 = i12;
                            }
                            o33_k = o33_k3;
                            listOf = listL;
                            str6 = str2;
                            iK = iK;
                        } else {
                            int i46 = i18;
                            o33_k = o33_k3;
                            if (iZ2 == 1685480259 || iZ2 == 1685485123 || iZ2 == 1685485379) {
                                w31VarB = w31VarB;
                                list = listL;
                                str6 = str2;
                                iIntValue = iIntValue;
                                i17 = i17;
                                i16 = i16;
                                i9 = iJ;
                                i10 = iK;
                                v21VarA = v21.a(op3Var);
                            } else {
                                if (iZ2 == 1987076931) {
                                    qd1.a(str2 == null, null);
                                    String str10 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    op3Var.f0(iG2 + 12);
                                    byte bQ = (byte) op3Var.Q();
                                    byte bQ2 = (byte) op3Var.Q();
                                    int iQ = op3Var.Q();
                                    i16 = iQ >> 4;
                                    iIntValue = iIntValue;
                                    byte b = (byte) ((iQ >> 1) & 7);
                                    if (str10.equals("video/x-vnd.on2.vp9")) {
                                        listL = zc0.l(bQ, bQ2, (byte) i16, b);
                                    }
                                    boolean z2 = (iQ & 1) != 0;
                                    int iQ2 = op3Var.Q();
                                    int iQ3 = op3Var.Q();
                                    int iJ2 = rf0.j(iQ2);
                                    int i47 = z2 ? 1 : 2;
                                    iK = rf0.k(iQ3);
                                    w31VarB = w31VarB;
                                    i17 = i16;
                                    i8 = i47;
                                    o33_k = o33_k;
                                    iJ = iJ2;
                                    str6 = str10;
                                    listOf = listL;
                                } else {
                                    iIntValue = iIntValue;
                                    if (iZ2 == 1635135811) {
                                        int i48 = iZ - 8;
                                        byte[] bArr2 = new byte[i48];
                                        op3Var.u(bArr2, 0, i48);
                                        listOf = p.of(bArr2);
                                        op3Var.f0(iG2 + 8);
                                        rf0 rf0VarJ = j(op3Var);
                                        int i49 = rf0VarJ.e;
                                        int i50 = rf0VarJ.f;
                                        int i51 = rf0VarJ.a;
                                        int i52 = rf0VarJ.b;
                                        iK = rf0VarJ.c;
                                        i16 = i49;
                                        i17 = i50;
                                        iJ = i51;
                                        i8 = i52;
                                        str6 = "video/av01";
                                    } else if (iZ2 == 1668050025) {
                                        ByteBuffer byteBufferA = byteBuffer == null ? a() : byteBuffer;
                                        byteBufferA.position(21);
                                        byteBufferA.putShort(op3Var.M());
                                        byteBufferA.putShort(op3Var.M());
                                        byteBuffer = byteBufferA;
                                        listOf = listL;
                                        str6 = str2;
                                        iK = iK;
                                    } else {
                                        if (iZ2 == 1835295606) {
                                            ByteBuffer byteBufferA2 = byteBuffer == null ? a() : byteBuffer;
                                            short sM = op3Var.M();
                                            short sM2 = op3Var.M();
                                            short sM3 = op3Var.M();
                                            str6 = str2;
                                            short sM4 = op3Var.M();
                                            short sM5 = op3Var.M();
                                            int i53 = i17;
                                            short sM6 = op3Var.M();
                                            int i54 = i16;
                                            short sM7 = op3Var.M();
                                            w31VarB = w31VarB;
                                            short sM8 = op3Var.M();
                                            long jS = op3Var.S();
                                            long jS2 = op3Var.S();
                                            byteBufferA2.position(1);
                                            byteBufferA2.putShort(sM5);
                                            byteBufferA2.putShort(sM6);
                                            byteBufferA2.putShort(sM);
                                            byteBufferA2.putShort(sM2);
                                            byteBufferA2.putShort(sM3);
                                            byteBufferA2.putShort(sM4);
                                            byteBufferA2.putShort(sM7);
                                            byteBufferA2.putShort(sM8);
                                            byteBufferA2.putShort((short) (jS / 10000));
                                            byteBufferA2.putShort((short) (jS2 / 10000));
                                            byteBuffer = byteBufferA2;
                                            i17 = i53;
                                            i16 = i54;
                                            listOf = listL;
                                        } else {
                                            w31VarB = w31VarB;
                                            list = listL;
                                            str6 = str2;
                                            i17 = i17;
                                            i16 = i16;
                                            if (iZ2 == 1681012275) {
                                                qd1.a(str6 == null, null);
                                                str6 = str5;
                                            } else if (iZ2 == 1702061171) {
                                                qd1.a(str6 == null, null);
                                                st_cN = n(op3Var, iG2);
                                                String strA = st$c.a(st_cN);
                                                byte[] bArrD = st$c.d(st_cN);
                                                listOf = bArrD != null ? p.of(bArrD) : list;
                                                str6 = strA;
                                                i17 = i17;
                                                i16 = i16;
                                            } else if (iZ2 == 1651798644) {
                                                st_aK = k(op3Var, iG2);
                                            } else {
                                                if (iZ2 == 1885434736) {
                                                    fX = x(op3Var, iG2);
                                                    i17 = i17;
                                                    i16 = i16;
                                                    iK = iK;
                                                    listOf = list;
                                                    z = true;
                                                } else if (iZ2 == 1937126244) {
                                                    bArrY = y(op3Var, iG2, iZ);
                                                } else if (iZ2 == 1936995172) {
                                                    int iQ4 = op3Var.Q();
                                                    op3Var.g0(3);
                                                    if (iQ4 != 0) {
                                                        i11 = i46;
                                                    } else {
                                                        int iQ5 = op3Var.Q();
                                                        if (iQ5 != 0) {
                                                            i11 = 1;
                                                            if (iQ5 != 1) {
                                                                if (iQ5 == 2) {
                                                                    i11 = 2;
                                                                } else if (iQ5 != 3) {
                                                                    i11 = i46;
                                                                } else {
                                                                    i11 = 3;
                                                                }
                                                            }
                                                        } else {
                                                            i11 = 0;
                                                        }
                                                    }
                                                    i17 = i17;
                                                    i16 = i16;
                                                    iK = iK;
                                                    listOf = list;
                                                    o33_k = o33_k;
                                                    i18 = i11;
                                                } else {
                                                    if (iZ2 == 1634760259) {
                                                        int i55 = iZ - 12;
                                                        byte[] bArr3 = new byte[i55];
                                                        op3Var.f0(iG2 + 12);
                                                        op3Var.u(bArr3, 0, i55);
                                                        strF = zc0.f(bArr3);
                                                        listOf = p.of(bArr3);
                                                        rf0 rf0VarH = h(new op3(bArr3));
                                                        int i56 = rf0VarH.e;
                                                        int i57 = rf0VarH.f;
                                                        int i58 = rf0VarH.a;
                                                        int i59 = rf0VarH.b;
                                                        iK = rf0VarH.c;
                                                        i16 = i56;
                                                        i17 = i57;
                                                        iJ = i58;
                                                        i8 = i59;
                                                        str6 = "video/apv";
                                                        o33_k = o33_k;
                                                    } else {
                                                        i9 = iJ;
                                                        if (iZ2 == 1668246642) {
                                                            i10 = iK;
                                                            if (i9 == -1 && i10 == -1) {
                                                                int iZ3 = op3Var.z();
                                                                if (iZ3 == 1852009592 || iZ3 == 1852009571) {
                                                                    int iY3 = op3Var.Y();
                                                                    int iY4 = op3Var.Y();
                                                                    op3Var.g0(2);
                                                                    boolean z3 = iZ == 19 && (op3Var.Q() & 128) != 0;
                                                                    iJ = rf0.j(iY3);
                                                                    i8 = z3 ? 1 : 2;
                                                                    i17 = i17;
                                                                    i16 = i16;
                                                                    listOf = list;
                                                                    iK = rf0.k(iY4);
                                                                } else {
                                                                    nn2.h("BoxParsers", "Unsupported color type: " + f23.a(iZ3));
                                                                }
                                                            }
                                                        } else {
                                                            i10 = iK;
                                                        }
                                                    }
                                                }
                                                o33_k = o33_k;
                                            }
                                            listOf = list;
                                        }
                                        o33_k = o33_k;
                                    }
                                }
                                i18 = i46;
                            }
                            iJ = i9;
                            i17 = i17;
                            i16 = i16;
                            listOf = list;
                            iK = i10;
                            o33_k = o33_k;
                            i18 = i46;
                        }
                    }
                }
                iG = i7 + iZ;
                i14 = i2;
                i15 = i3;
                st_h2 = st_h;
                str2 = str6;
                iIntValue = iIntValue;
                str7 = str5;
                i23 = iJ;
                i24 = i8;
                w31VarB = w31VarB;
            }
            iG = i7 + iZ;
            i14 = i2;
            i15 = i3;
            st_h2 = st_h;
            str2 = str6;
            iIntValue = iIntValue;
            str7 = str5;
            i23 = iJ;
            i24 = i8;
            w31VarB = w31VarB;
        }
        if (v21VarA != 0) {
            str3 = v21VarA.c;
            str4 = "video/dolby-vision";
        } else {
            str3 = strF;
            str4 = str2;
        }
        if (str4 == null) {
            return;
        }
        zr1$b zr1_bV = new zr1$b().i0(i4).y0(str4).U(str3).D0(iY).h0(iY2).b0(i21).a0(i22).u0(fX).x0(i5).v0(bArrY).B0(i18).k0(listOf).p0(i19).q0(i20).c0(w31VarB).n0(str).V(new rf0$b().d(i23).c(i24).e(iK).f(byteBuffer != null ? byteBuffer.array() : bArr).g(i16).b(i17).a());
        if (st_aK != null) {
            zr1_bV.S(qc2.m(st$a.b(st_aK))).t0(qc2.m(st$a.a(st_aK)));
        } else if (st_cN != null) {
            zr1_bV.S(qc2.m(st$c.c(st_cN))).t0(qc2.m(st$c.b(st_cN)));
        }
        st_h.b = zr1_bV.P();
    }

    public static wx2 M(op3 op3Var) {
        short sM = op3Var.M();
        op3Var.g0(2);
        String strN = op3Var.N(sM);
        int iMax = Math.max(strN.lastIndexOf(43), strN.lastIndexOf(45));
        try {
            return new wx2(new m23(Float.parseFloat(strN.substring(0, iMax)), Float.parseFloat(strN.substring(iMax, strN.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    public static int N(int i) {
        int i2 = (i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        int i3 = ((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) - 128;
        int i4 = (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) - 128;
        return f85.n(i2 + ((i4 * 17790) / 10000), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) | (f85.n(((i3 * 14075) / 10000) + i2, 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 16) | (f85.n((i2 - ((i4 * 3455) / 10000)) - ((i3 * 7169) / 10000), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 8);
    }

    public static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static boolean b(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[f85.n(4, 0, length)] && jArr[f85.n(jArr.length - 4, 0, length)] < j3 && j3 <= j + 2;
    }

    public static int c(op3 op3Var, int i, int i2, int i3) throws rp3 {
        int iG = op3Var.g();
        qd1.a(iG >= i2, null);
        while (iG - i2 < i3) {
            op3Var.f0(iG);
            int iZ = op3Var.z();
            qd1.a(iZ > 0, "childAtomSize must be positive");
            if (op3Var.z() == i) {
                return iG;
            }
            iG += iZ;
        }
        return -1;
    }

    public static String d(byte[] bArr, int i, int i2) {
        fw3.s(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i3 = 0; i3 < bArr.length - 3; i3 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(N(qc2.i(bArr[i3], bArr[i3 + 1], bArr[i3 + 2], bArr[i3 + 3])))));
        }
        return "size: " + i + "x" + i2 + "\npalette: " + ah2.h(", ").e(arrayList) + "\n";
    }

    public static String e(int i) {
        char[] cArr = {(char) (((i >> 10) & 31) + 96), (char) (((i >> 5) & 31) + 96), (char) ((i & 31) + 96)};
        for (int i2 = 0; i2 < 3; i2++) {
            char c = cArr[i2];
            if (c < 'a' || c > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    public static int f(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728 || i == 1937072752) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    public static void g(op3 op3Var) {
        int iG = op3Var.g();
        op3Var.g0(4);
        if (op3Var.z() != 1751411826) {
            iG += 4;
        }
        op3Var.f0(iG);
    }

    public static rf0 h(op3 op3Var) {
        rf0$b rf0_b = new rf0$b();
        np3 np3Var = new np3(op3Var.f());
        np3Var.p(op3Var.g() * 8);
        np3Var.s(1);
        int iH = np3Var.h(8);
        for (int i = 0; i < iH; i++) {
            np3Var.s(1);
            int iH2 = np3Var.h(8);
            for (int i2 = 0; i2 < iH2; i2++) {
                np3Var.r(6);
                boolean zG = np3Var.g();
                np3Var.q();
                np3Var.s(11);
                np3Var.r(4);
                int iH3 = np3Var.h(4) + 8;
                rf0_b.g(iH3);
                rf0_b.b(iH3);
                np3Var.s(1);
                if (zG) {
                    int iH4 = np3Var.h(8);
                    int iH5 = np3Var.h(8);
                    np3Var.s(1);
                    rf0_b.d(rf0.j(iH4)).c(np3Var.g() ? 1 : 2).e(rf0.k(iH5));
                }
            }
        }
        return rf0_b.a();
    }

    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: zr1$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: zr1$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: zr1$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: zr1$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: zr1$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: zr1$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v51 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v25 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v27 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v31 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: byte
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static void i(defpackage.op3 r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, defpackage.w31 r33, defpackage.st$h r34, int r35) throws defpackage.rp3 {
        /*
            Method dump skipped, instruction units count: 1293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.i(op3, int, int, int, int, java.lang.String, boolean, w31, st$h, int):void");
    }

    public static rf0 j(op3 op3Var) {
        rf0$b rf0_b = new rf0$b();
        np3 np3Var = new np3(op3Var.f());
        np3Var.p(op3Var.g() * 8);
        np3Var.s(1);
        int iH = np3Var.h(3);
        np3Var.r(6);
        boolean zG = np3Var.g();
        boolean zG2 = np3Var.g();
        if (iH == 2 && zG) {
            rf0_b.g(zG2 ? 12 : 10);
            rf0_b.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            rf0_b.g(zG ? 10 : 8);
            rf0_b.b(zG ? 10 : 8);
        }
        np3Var.r(13);
        np3Var.q();
        int iH2 = np3Var.h(4);
        if (iH2 != 1) {
            nn2.f("BoxParsers", "Unsupported obu_type: " + iH2);
            return rf0_b.a();
        }
        if (np3Var.g()) {
            nn2.f("BoxParsers", "Unsupported obu_extension_flag");
            return rf0_b.a();
        }
        boolean zG3 = np3Var.g();
        np3Var.q();
        if (zG3 && np3Var.h(8) > 127) {
            nn2.f("BoxParsers", "Excessive obu_size");
            return rf0_b.a();
        }
        int iH3 = np3Var.h(3);
        np3Var.q();
        if (np3Var.g()) {
            nn2.f("BoxParsers", "Unsupported reduced_still_picture_header");
            return rf0_b.a();
        }
        if (np3Var.g()) {
            nn2.f("BoxParsers", "Unsupported timing_info_present_flag");
            return rf0_b.a();
        }
        if (np3Var.g()) {
            nn2.f("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return rf0_b.a();
        }
        int iH4 = np3Var.h(5);
        boolean z = false;
        for (int i = 0; i <= iH4; i++) {
            np3Var.r(12);
            if (np3Var.h(5) > 7) {
                np3Var.q();
            }
        }
        int iH5 = np3Var.h(4);
        int iH6 = np3Var.h(4);
        np3Var.r(iH5 + 1);
        np3Var.r(iH6 + 1);
        if (np3Var.g()) {
            np3Var.r(7);
        }
        np3Var.r(7);
        boolean zG4 = np3Var.g();
        if (zG4) {
            np3Var.r(2);
        }
        if ((np3Var.g() ? 2 : np3Var.h(1)) > 0 && !np3Var.g()) {
            np3Var.r(1);
        }
        if (zG4) {
            np3Var.r(3);
        }
        np3Var.r(3);
        boolean zG5 = np3Var.g();
        if (iH3 == 2 && zG5) {
            np3Var.q();
        }
        if (iH3 != 1 && np3Var.g()) {
            z = true;
        }
        if (np3Var.g()) {
            int iH7 = np3Var.h(8);
            int iH8 = np3Var.h(8);
            rf0_b.d(rf0.j(iH7)).c(((z || iH7 != 1 || iH8 != 13 || np3Var.h(8) != 0) ? np3Var.h(1) : 1) != 1 ? 2 : 1).e(rf0.k(iH8));
        }
        return rf0_b.a();
    }

    public static st$a k(op3 op3Var, int i) {
        op3Var.f0(i + 8);
        op3Var.g0(4);
        return new st$a(op3Var.S(), op3Var.S());
    }

    public static Pair l(op3 op3Var, int i, int i2) throws rp3 {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String strN = null;
        Integer numValueOf = null;
        while (i3 - i < i2) {
            op3Var.f0(i3);
            int iZ = op3Var.z();
            int iZ2 = op3Var.z();
            if (iZ2 == 1718775137) {
                numValueOf = Integer.valueOf(op3Var.z());
            } else if (iZ2 == 1935894637) {
                op3Var.g0(4);
                strN = op3Var.N(4);
            } else if (iZ2 == 1935894633) {
                i4 = i3;
                i5 = iZ;
            }
            i3 += iZ;
        }
        if (!"cenc".equals(strN) && !"cbc1".equals(strN) && !"cens".equals(strN) && !"cbcs".equals(strN)) {
            return null;
        }
        qd1.a(numValueOf != null, "frma atom is mandatory");
        qd1.a(i4 != -1, "schi atom is mandatory");
        b25 b25VarA = A(op3Var, i4, i5, strN);
        qd1.a(b25VarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (b25) f85.h(b25VarA));
    }

    public static Pair m(f23$b f23_b) {
        f23$c f23_cE = f23_b.e(1701606260);
        if (f23_cE == null) {
            return null;
        }
        op3 op3Var = f23_cE.b;
        op3Var.f0(8);
        int iQ = q(op3Var.z());
        int iU = op3Var.U();
        long[] jArr = new long[iU];
        long[] jArr2 = new long[iU];
        for (int i = 0; i < iU; i++) {
            jArr[i] = iQ == 1 ? op3Var.X() : op3Var.S();
            jArr2[i] = iQ == 1 ? op3Var.J() : op3Var.z();
            if (op3Var.M() != 1) {
                xm5.a("Unsupported media rate.");
                return null;
            }
            op3Var.g0(2);
        }
        return Pair.create(jArr, jArr2);
    }

    public static st$c n(op3 op3Var, int i) {
        op3Var.f0(i + 12);
        op3Var.g0(1);
        o(op3Var);
        op3Var.g0(2);
        int iQ = op3Var.Q();
        if ((iQ & 128) != 0) {
            op3Var.g0(2);
        }
        if ((iQ & 64) != 0) {
            op3Var.g0(op3Var.Q());
        }
        if ((iQ & 32) != 0) {
            op3Var.g0(2);
        }
        op3Var.g0(1);
        o(op3Var);
        String strF = vz2.f(op3Var.Q());
        if ("audio/mpeg".equals(strF) || "audio/vnd.dts".equals(strF) || "audio/vnd.dts.hd".equals(strF)) {
            return new st$c(strF, null, -1L, -1L);
        }
        op3Var.g0(4);
        long jS = op3Var.S();
        long jS2 = op3Var.S();
        op3Var.g0(1);
        int iO = o(op3Var);
        long j = jS2;
        byte[] bArr = new byte[iO];
        op3Var.u(bArr, 0, iO);
        if (j <= 0) {
            j = -1;
        }
        return new st$c(strF, bArr, j, jS > 0 ? jS : -1L);
    }

    public static int o(op3 op3Var) {
        int iQ = op3Var.Q();
        int i = iQ & 127;
        while ((iQ & 128) == 128) {
            iQ = op3Var.Q();
            i = (i << 7) | (iQ & 127);
        }
        return i;
    }

    public static int p(int i) {
        return i & 16777215;
    }

    public static int q(int i) {
        return (i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
    }

    public static int r(op3 op3Var) {
        op3Var.f0(16);
        return op3Var.z();
    }

    public static wx2 s(op3 op3Var, int i) {
        op3Var.g0(8);
        ArrayList arrayList = new ArrayList();
        while (op3Var.g() < i) {
            wx2$a wx2_aC = ky2.c(op3Var);
            if (wx2_aC != null) {
                arrayList.add(wx2_aC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new wx2(arrayList);
    }

    public static st$e t(op3 op3Var) {
        long j;
        op3Var.f0(8);
        int iQ = q(op3Var.z());
        op3Var.g0(iQ == 0 ? 8 : 16);
        long jS = op3Var.S();
        int iG = op3Var.g();
        int i = iQ == 0 ? 4 : 8;
        int i2 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i2 >= i) {
                op3Var.g0(i);
                break;
            }
            if (op3Var.f()[iG + i2] != -1) {
                long jS2 = iQ == 0 ? op3Var.S() : op3Var.X();
                if (jS2 == 0) {
                    break;
                }
                long jY0 = f85.Y0(jS2, 1000000L, jS);
                jS = jS;
                j = jY0;
                break;
            }
            i2++;
        }
        return new st$e(jS, j, e(op3Var.Y()));
    }

    public static wx2 u(f23$b f23_b) {
        f23$c f23_cE = f23_b.e(1751411826);
        f23$c f23_cE2 = f23_b.e(1801812339);
        f23$c f23_cE3 = f23_b.e(1768715124);
        if (f23_cE == null || f23_cE2 == null || f23_cE3 == null || r(f23_cE.b) != 1835299937) {
            return null;
        }
        op3 op3Var = f23_cE2.b;
        op3Var.f0(12);
        int iZ = op3Var.z();
        String[] strArr = new String[iZ];
        for (int i = 0; i < iZ; i++) {
            int iZ2 = op3Var.z();
            op3Var.g0(4);
            strArr[i] = op3Var.N(iZ2 - 8);
        }
        op3 op3Var2 = f23_cE3.b;
        op3Var2.f0(8);
        ArrayList arrayList = new ArrayList();
        while (op3Var2.a() > 8) {
            int iG = op3Var2.g();
            int iZ3 = op3Var2.z();
            int iZ4 = op3Var2.z() - 1;
            if (iZ4 < 0 || iZ4 >= iZ) {
                nn2.h("BoxParsers", "Skipped metadata with unknown key index: " + iZ4);
            } else {
                ft2 ft2VarH = ky2.h(op3Var2, iG + iZ3, strArr[iZ4]);
                if (ft2VarH != null) {
                    arrayList.add(ft2VarH);
                }
            }
            op3Var2.f0(iG + iZ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new wx2(arrayList);
    }

    public static void v(op3 op3Var, int i, int i2, int i3, st$h st_h) {
        op3Var.f0(i2 + 16);
        if (i == 1835365492) {
            op3Var.K();
            String strK = op3Var.K();
            if (strK != null) {
                st_h.b = new zr1$b().i0(i3).y0(strK).P();
            }
        }
    }

    public static n23 w(op3 op3Var) {
        long J;
        long J2;
        op3Var.f0(8);
        if (q(op3Var.z()) == 0) {
            J = op3Var.S();
            J2 = op3Var.S();
        } else {
            J = op3Var.J();
            J2 = op3Var.J();
        }
        return new n23(J, J2, op3Var.S());
    }

    public static float x(op3 op3Var, int i) {
        op3Var.f0(i + 8);
        return op3Var.U() / op3Var.U();
    }

    public static byte[] y(op3 op3Var, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            op3Var.f0(i3);
            int iZ = op3Var.z();
            if (op3Var.z() == 1886547818) {
                return Arrays.copyOfRange(op3Var.f(), i3, iZ + i3);
            }
            i3 += iZ;
        }
        return null;
    }

    public static Pair z(op3 op3Var, int i, int i2) throws rp3 {
        Pair pairL;
        int iG = op3Var.g();
        while (iG - i < i2) {
            op3Var.f0(iG);
            int iZ = op3Var.z();
            qd1.a(iZ > 0, "childAtomSize must be positive");
            if (op3Var.z() == 1936289382 && (pairL = l(op3Var, iG, iZ)) != null) {
                return pairL;
            }
            iG += iZ;
        }
        return null;
    }
}
