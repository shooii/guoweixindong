package okio.internal;

import defpackage.do0;
import defpackage.jd;
import defpackage.je4;
import defpackage.pc2;
import defpackage.rk0;
import defpackage.tv1;
import defpackage.u74;
import defpackage.x74;
import defpackage.y55;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: renamed from: okio.internal.-FileSystem$commonDeleteRecursively$sequence$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@do0(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", l = {75}, m = "invokeSuspend")
public final class FileSystem$commonDeleteRecursively$sequence$1 extends u74 implements tv1 {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonDeleteRecursively$sequence$1(FileSystem fileSystem, Path path, rk0 rk0Var) {
        super(2, rk0Var);
        this.$this_commonDeleteRecursively = fileSystem;
        this.$fileOrDirectory = path;
    }

    @Override // defpackage.mn
    public final rk0 create(Object obj, rk0 rk0Var) {
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, rk0Var);
        fileSystem$commonDeleteRecursively$sequence$1.L$0 = obj;
        return fileSystem$commonDeleteRecursively$sequence$1;
    }

    public final Object invoke(je4 je4Var, rk0 rk0Var) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(je4Var, rk0Var)).invokeSuspend(y55.a);
    }

    @Override // defpackage.mn
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB = pc2.b();
        int i = this.label;
        if (i == 0) {
            x74.b(obj);
            je4 je4Var = (je4) this.L$0;
            FileSystem fileSystem = this.$this_commonDeleteRecursively;
            jd jdVar = new jd();
            Path path = this.$fileOrDirectory;
            this.label = 1;
            if (FileSystem.collectRecursively(je4Var, fileSystem, jdVar, path, false, true, this) == objB) {
                return objB;
            }
        } else {
            if (i != 1) {
                uk5.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x74.b(obj);
        }
        return y55.a;
    }

    @Override // defpackage.tv1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((je4) obj, (rk0) obj2);
    }
}
