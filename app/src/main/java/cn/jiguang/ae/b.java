package cn.jiguang.ae;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.av.v;
import cn.jiguang.w.f;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private long a;
    private long b;
    private final Map<String, Pair<InetAddress[], Long>> c;

    private b() {
        this.a = 36000000L;
        this.b = 900000L;
        this.c = new HashMap();
    }

    private Pair<InetAddress[], Boolean> a(Context context, String str, long j, long j2) {
        InetAddress[] inetAddressArrA;
        Pair<InetAddress[], Long> pair = this.c.get(str);
        boolean z = pair == null || pair.first == null;
        long jLongValue = ((Long) (z ? cn.jiguang.e.b.a(context, cn.jiguang.e.a.c(str)) : pair.second)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > j + jLongValue) {
            return null;
        }
        if (z) {
            inetAddressArrA = a(context, str);
            if (inetAddressArrA != null) {
                this.c.put(str, new Pair<>(inetAddressArrA, Long.valueOf(jLongValue)));
            }
        } else {
            inetAddressArrA = (InetAddress[]) pair.first;
        }
        if (inetAddressArrA != null) {
            return new Pair<>(inetAddressArrA, Boolean.valueOf(jCurrentTimeMillis > jLongValue + j2));
        }
        return null;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public java.net.InetAddress[] b(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public static b a() {
        return b$b.a();
    }

    public InetAddress a(Context context, String str, long j, boolean z) {
        InetAddress[] inetAddressArrB = b(context, str, j, z);
        if (inetAddressArrB == null || inetAddressArrB.length <= 0) {
            return null;
        }
        return inetAddressArrB[0];
    }

    private InetAddress a(String str) {
        if (!v.g(str) && !v.h(str)) {
            return null;
        }
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e) {
            f.i("DNSLoader", "dns resolve failed:" + e);
            return null;
        }
    }

    public static /* synthetic */ Map a(b bVar) {
        return bVar.c;
    }

    private InetAddress[] a(Context context, String str) {
        String str2 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.b(str));
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String[] strArrSplit = str2.split(",");
        LinkedList linkedList = new LinkedList();
        for (String str3 : strArrSplit) {
            InetAddress inetAddressA = a(str3);
            if (inetAddressA != null) {
                linkedList.add(inetAddressA);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return (InetAddress[]) linkedList.toArray(new InetAddress[0]);
    }
}
