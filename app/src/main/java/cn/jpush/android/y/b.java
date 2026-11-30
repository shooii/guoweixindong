package cn.jpush.android.y;

import dalvik.system.DexClassLoader;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b extends DexClassLoader {
    private ClassLoader a;

    public b(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, DexClassLoader.class.getClassLoader());
        this.a = classLoader;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) throws ClassNotFoundException {
        try {
            try {
                return super.loadClass(str);
            } catch (ClassNotFoundException unused) {
                return this.a.loadClass(str);
            }
        } catch (Throwable unused2) {
            throw new ClassNotFoundException("jpush not found " + str);
        }
    }
}
