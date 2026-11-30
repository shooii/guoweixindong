package okhttp3.internal.platform;

import defpackage.nc2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Jdk8WithJettyBootPlatform$AlpnProvider implements InvocationHandler {
    private final List<String> protocols;
    private String selected;
    private boolean unsupported;

    public Jdk8WithJettyBootPlatform$AlpnProvider(List<String> list) {
        list.getClass();
        this.protocols = list;
    }

    public final String getSelected() {
        return this.selected;
    }

    public final boolean getUnsupported() {
        return this.unsupported;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        obj.getClass();
        method.getClass();
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (nc2.a(name, "supports") && nc2.a(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (nc2.a(name, "unsupported") && nc2.a(Void.TYPE, returnType)) {
            this.unsupported = true;
            return null;
        }
        if (nc2.a(name, "protocols") && objArr.length == 0) {
            return this.protocols;
        }
        if ((nc2.a(name, "selectProtocol") || nc2.a(name, "select")) && nc2.a(String.class, returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                obj2.getClass();
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        Object obj3 = list.get(i);
                        obj3.getClass();
                        String str = (String) obj3;
                        if (this.protocols.contains(str)) {
                            this.selected = str;
                            return str;
                        }
                        if (i != size) {
                            i++;
                        }
                    }
                }
                String str2 = this.protocols.get(0);
                this.selected = str2;
                return str2;
            }
        }
        if ((!nc2.a(name, "protocolSelected") && !nc2.a(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        obj4.getClass();
        this.selected = (String) obj4;
        return null;
    }

    public final void setSelected(String str) {
        this.selected = str;
    }

    public final void setUnsupported(boolean z) {
        this.unsupported = z;
    }
}
