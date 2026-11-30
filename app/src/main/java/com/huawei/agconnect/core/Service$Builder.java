package com.huawei.agconnect.core;

import defpackage.xm5;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Service$Builder {
    Class<?> a;
    Class<?> b;
    Object c;
    private boolean d;
    private boolean e;
    private boolean f;

    public Service build() {
        String str;
        Class<?> cls = this.a;
        if (cls != null) {
            Class<?> cls2 = this.b;
            if (cls2 == null) {
                Object obj = this.c;
                if (obj != null) {
                    Service service = new Service(cls, obj, (Service$1) null);
                    Service.a(service, this.d);
                    return service;
                }
                str = "the clazz or object parameter must set one";
            } else {
                if (!cls2.isInterface() && Modifier.isPublic(this.b.getModifiers())) {
                    Service service2 = new Service((Class) this.a, (Class) this.b, (Service$1) null);
                    Service.a(service2, this.d);
                    Service.b(service2, this.e);
                    Service.c(service2, this.f);
                    return service2;
                }
                str = "the clazz parameter cant be interface type or not public";
            }
        } else {
            str = "the interface parameter cannot be NULL";
        }
        xm5.a(str);
        return null;
    }

    public Service$Builder isAutoCreated(boolean z) {
        this.f = z;
        return this;
    }

    public Service$Builder isSharedInstance(boolean z) {
        this.e = z;
        return this;
    }

    public Service$Builder isSingleton(boolean z) {
        this.d = z;
        return this;
    }

    public Service$Builder setClass(Class<?> cls) {
        this.b = cls;
        return this;
    }

    public Service$Builder setInterface(Class<?> cls) {
        this.a = cls;
        return this;
    }

    public Service$Builder setObject(Object obj) {
        this.c = obj;
        return this;
    }
}
