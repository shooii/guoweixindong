package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class gy implements th2, Serializable {
    public static final Object NO_RECEIVER = gy$a.access$000();
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient th2 reflected;
    private final String signature;

    public gy(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.th2
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.th2
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public th2 compute() {
        th2 th2Var = this.reflected;
        if (th2Var != null) {
            return th2Var;
        }
        th2 th2VarComputeReflected = computeReflected();
        this.reflected = th2VarComputeReflected;
        return th2VarComputeReflected;
    }

    public abstract th2 computeReflected();

    @Override // defpackage.sh2
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public wh2 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? r44.c(cls) : r44.b(cls);
    }

    @Override // defpackage.th2
    public List<bi2> getParameters() {
        return getReflected().getParameters();
    }

    public th2 getReflected() {
        th2 th2VarCompute = compute();
        if (th2VarCompute != this) {
            return th2VarCompute;
        }
        throw new li2();
    }

    @Override // defpackage.th2
    public di2 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.th2
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.th2
    public ei2 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.th2
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.th2
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.th2
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.th2, defpackage.xh2
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public gy(Object obj) {
        this(obj, null, null, null, false);
    }

    public gy() {
        this(NO_RECEIVER);
    }
}
