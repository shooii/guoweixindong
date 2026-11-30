package okio.internal;

import defpackage.do0;
import defpackage.je4;
import defpackage.rk0;
import defpackage.tv1;
import defpackage.u74;
import defpackage.y55;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@do0(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
public final class FileSystem$commonListRecursively$1 extends u74 implements tv1 {
    final /* synthetic */ Path $dir;
    final /* synthetic */ boolean $followSymlinks;
    final /* synthetic */ FileSystem $this_commonListRecursively;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonListRecursively$1(Path path, FileSystem fileSystem, boolean z, rk0 rk0Var) {
        super(2, rk0Var);
        this.$dir = path;
        this.$this_commonListRecursively = fileSystem;
        this.$followSymlinks = z;
    }

    @Override // defpackage.mn
    public final rk0 create(Object obj, rk0 rk0Var) {
        FileSystem$commonListRecursively$1 fileSystem$commonListRecursively$1 = new FileSystem$commonListRecursively$1(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, rk0Var);
        fileSystem$commonListRecursively$1.L$0 = obj;
        return fileSystem$commonListRecursively$1;
    }

    public final Object invoke(je4 je4Var, rk0 rk0Var) {
        return ((FileSystem$commonListRecursively$1) create(je4Var, rk0Var)).invokeSuspend(y55.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0063 -> B:14:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.mn
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.pc2.b()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L24
            if (r1 != r2) goto L1d
            java.lang.Object r1 = r11.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r11.L$1
            jd r3 = (defpackage.jd) r3
            java.lang.Object r4 = r11.L$0
            je4 r4 = (defpackage.je4) r4
            defpackage.x74.b(r12)
            r10 = r11
            r6 = r3
            goto L66
        L1d:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            uk5.a(r11)
            r11 = 0
            return r11
        L24:
            defpackage.x74.b(r12)
            java.lang.Object r12 = r11.L$0
            je4 r12 = (defpackage.je4) r12
            jd r1 = new jd
            r1.<init>()
            okio.Path r3 = r11.$dir
            r1.addLast(r3)
            okio.FileSystem r3 = r11.$this_commonListRecursively
            okio.Path r4 = r11.$dir
            java.util.List r3 = r3.list(r4)
            java.util.Iterator r3 = r3.iterator()
            r4 = r12
            r6 = r1
            r1 = r3
        L44:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L68
            java.lang.Object r12 = r1.next()
            r7 = r12
            okio.Path r7 = (okio.Path) r7
            okio.FileSystem r5 = r11.$this_commonListRecursively
            boolean r8 = r11.$followSymlinks
            r11.L$0 = r4
            r11.L$1 = r6
            r11.L$2 = r1
            r11.label = r2
            r9 = 0
            r10 = r11
            java.lang.Object r11 = okio.internal.FileSystem.collectRecursively(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L66
            return r0
        L66:
            r11 = r10
            goto L44
        L68:
            y55 r11 = defpackage.y55.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem$commonListRecursively$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.tv1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((je4) obj, (rk0) obj2);
    }
}
