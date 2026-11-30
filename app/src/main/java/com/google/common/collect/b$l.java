package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$l extends b$k implements List {
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$l(b bVar, Object obj, List list, b$k b_k) {
        super(bVar, obj, list, b_k);
        this.f = bVar;
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        g();
        boolean zIsEmpty = d().isEmpty();
        i().add(i, obj);
        b.access$208(this.f);
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = i().addAll(i, collection);
        if (zAddAll) {
            b.access$212(this.f, d().size() - size);
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public Object get(int i) {
        g();
        return i().get(i);
    }

    public List i() {
        return (List) d();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        g();
        return i().indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        g();
        return i().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        g();
        return new b$l$a(this);
    }

    @Override // java.util.List
    public Object remove(int i) {
        g();
        Object objRemove = i().remove(i);
        b.access$210(this.f);
        h();
        return objRemove;
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        g();
        return i().set(i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.common.collect.b] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.common.collect.b$k] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.List
    public List subList(int i, int i2) {
        g();
        ?? r0 = this.f;
        Object objF = f();
        List listSubList = i().subList(i, i2);
        b$k b_kC = c();
        ?? C = this;
        if (b_kC != null) {
            C = c();
        }
        return r0.wrapList(objF, listSubList, C);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        g();
        return new b$l$a(this, i);
    }
}
