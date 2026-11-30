package com.google.common.collect;

import defpackage.ae0;
import defpackage.af0;
import defpackage.b33;
import defpackage.be0;
import defpackage.bf0;
import defpackage.cd0;
import defpackage.ce0;
import defpackage.dd0;
import defpackage.de0;
import defpackage.ed0;
import defpackage.ee0;
import defpackage.fd0;
import defpackage.fe0;
import defpackage.fw3;
import defpackage.gd0;
import defpackage.ge0;
import defpackage.hd0;
import defpackage.he0;
import defpackage.id0;
import defpackage.ie0;
import defpackage.jd0;
import defpackage.je0;
import defpackage.kd0;
import defpackage.ke0;
import defpackage.ld0;
import defpackage.le0;
import defpackage.md0;
import defpackage.me0;
import defpackage.nd0;
import defpackage.ne0;
import defpackage.od0;
import defpackage.oe0;
import defpackage.pd0;
import defpackage.pe0;
import defpackage.qd0;
import defpackage.qe0;
import defpackage.rd0;
import defpackage.re0;
import defpackage.sd0;
import defpackage.se0;
import defpackage.td0;
import defpackage.te0;
import defpackage.ud0;
import defpackage.ue0;
import defpackage.vd0;
import defpackage.ve0;
import defpackage.wd0;
import defpackage.we0;
import defpackage.xd0;
import defpackage.xe0;
import defpackage.yd0;
import defpackage.ye0;
import defpackage.zd0;
import defpackage.ze0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collector$Characteristics;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class h {
    public static final Collector a = Collector.of(new cd0(), new je0(), new ue0(), new xe0(), new Collector$Characteristics[0]);
    public static final Collector b = Collector.of(new ye0(), new ze0(), new af0(), new bf0(), new Collector$Characteristics[0]);
    public static final Collector c = Collector.of(new dd0(), new ed0(), new nd0(), new yd0(), new Collector$Characteristics[0]);

    public static Collector A(Function function, Function function2) {
        fw3.o(function, "keyFunction");
        fw3.o(function2, "valueFunction");
        return Collector.of(new fe0(), new ge0(function, function2), new he0(), new ie0(), new Collector$Characteristics[0]);
    }

    public static Collector B(Comparator comparator, Function function, Function function2) {
        fw3.n(comparator);
        fw3.n(function);
        fw3.n(function2);
        return Collector.of(new me0(comparator), new ne0(function, function2), new oe0(), new pe0(), Collector$Characteristics.UNORDERED);
    }

    public static Collector C(Comparator comparator, Function function, Function function2, BinaryOperator binaryOperator) {
        fw3.n(comparator);
        fw3.n(function);
        fw3.n(function2);
        fw3.n(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new se0(comparator)), new te0());
    }

    public static Collector D(Comparator comparator) {
        fw3.n(comparator);
        return Collector.of(new wd0(comparator), new xd0(), new zd0(), new ae0(), new Collector$Characteristics[0]);
    }

    public static /* synthetic */ Stream a(Function function, Object obj) {
        return ((Stream) function.apply(obj)).peek(new ve0());
    }

    public static /* synthetic */ x$b b(Comparator comparator) {
        return new x$b(comparator);
    }

    public static /* synthetic */ void c(Function function, ToIntFunction toIntFunction, d0 d0Var, Object obj) {
        d0Var.add(fw3.n(function.apply(obj)), toIntFunction.applyAsInt(obj));
    }

    public static /* synthetic */ Object d(Function function, Object obj) {
        return fw3.n(function.apply(obj));
    }

    public static /* synthetic */ void e(Function function, Function function2, q$a q_a, Object obj) {
        q_a.l(function.apply(obj), function2.apply(obj));
    }

    public static /* synthetic */ y$a f(Comparator comparator) {
        return new y$a(comparator);
    }

    public static /* synthetic */ Object g(Function function, Object obj) {
        return fw3.n(function.apply(obj));
    }

    public static /* synthetic */ t h(d0 d0Var) {
        return t.copyFromEntries(d0Var.entrySet());
    }

    public static /* synthetic */ Stream i(Function function, Object obj) {
        return ((Stream) function.apply(obj)).peek(new ve0());
    }

    public static /* synthetic */ d0 j(d0 d0Var, d0 d0Var2) {
        d0Var.addAll(d0Var2);
        return d0Var;
    }

    public static /* synthetic */ TreeMap k(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static /* synthetic */ void l(Function function, Function function2, x$b x_b, Object obj) {
        x_b.q(function.apply(obj), function2.apply(obj));
    }

    public static /* synthetic */ void m(Function function, Function function2, b33 b33Var, Object obj) {
        Collection collection = b33Var.get(function.apply(obj));
        Stream stream = (Stream) function2.apply(obj);
        Objects.requireNonNull(collection);
        stream.forEachOrdered(new we0(collection));
    }

    public static /* synthetic */ void n(Function function, Function function2, w$a w_a, Object obj) {
        w_a.l(function.apply(obj), function2.apply(obj));
    }

    public static /* synthetic */ void o(Function function, Function function2, r$b r_b, Object obj) {
        r_b.h(function.apply(obj), function2.apply(obj));
    }

    public static /* synthetic */ b33 p(b33 b33Var, b33 b33Var2) {
        b33Var.putAll(b33Var2);
        return b33Var;
    }

    public static Collector q(Function function, Function function2) {
        fw3.n(function);
        fw3.n(function2);
        fd0 fd0Var = new fd0(function);
        gd0 gd0Var = new gd0(function2);
        b0$e b0_eA = b0.a().a();
        Objects.requireNonNull(b0_eA);
        return Collectors.collectingAndThen(s(fd0Var, gd0Var, new hd0(b0_eA)), new id0());
    }

    public static Collector r(Function function, Function function2) {
        fw3.n(function);
        fw3.n(function2);
        od0 od0Var = new od0(function);
        pd0 pd0Var = new pd0(function2);
        b0$g b0_gD = b0.a().d();
        Objects.requireNonNull(b0_gD);
        return Collectors.collectingAndThen(s(od0Var, pd0Var, new qd0(b0_gD)), new rd0());
    }

    public static Collector s(Function function, Function function2, Supplier supplier) {
        fw3.n(function);
        fw3.n(function2);
        fw3.n(supplier);
        return Collector.of(supplier, new qe0(function, function2), new re0(), new Collector$Characteristics[0]);
    }

    public static Collector t() {
        return a;
    }

    public static Collector u(Function function, Function function2) {
        fw3.o(function, "keyFunction");
        fw3.o(function2, "valueFunction");
        return Collector.of(new be0(), new ce0(function, function2), new de0(), new ee0(), new Collector$Characteristics[0]);
    }

    public static Collector v(Function function, Function function2) {
        fw3.n(function);
        fw3.n(function2);
        return Collector.of(new sd0(), new td0(function, function2), new ud0(), new vd0(), new Collector$Characteristics[0]);
    }

    public static Collector w(Function function, Function function2, BinaryOperator binaryOperator) {
        fw3.n(function);
        fw3.n(function2);
        fw3.n(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new ke0()), new le0());
    }

    public static Collector x(Function function, ToIntFunction toIntFunction) {
        fw3.n(function);
        fw3.n(toIntFunction);
        return Collector.of(new jd0(), new kd0(function, toIntFunction), new ld0(), new md0(), new Collector$Characteristics[0]);
    }

    public static Collector y() {
        return c;
    }

    public static Collector z() {
        return b;
    }
}
