package io.netty.channel.nio;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReflectionUtil;
import java.lang.reflect.Field;
import java.nio.channels.Selector;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioEventLoop$4 implements PrivilegedAction<Object> {
    final /* synthetic */ NioEventLoop this$0;
    final /* synthetic */ SelectedSelectionKeySet val$selectedKeySet;
    final /* synthetic */ Class val$selectorImplClass;
    final /* synthetic */ Selector val$unwrappedSelector;

    public NioEventLoop$4(NioEventLoop nioEventLoop, Class cls, Selector selector, SelectedSelectionKeySet selectedSelectionKeySet) {
        this.this$0 = nioEventLoop;
        this.val$selectorImplClass = cls;
        this.val$unwrappedSelector = selector;
        this.val$selectedKeySet = selectedSelectionKeySet;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Field declaredField = this.val$selectorImplClass.getDeclaredField("selectedKeys");
            Field declaredField2 = this.val$selectorImplClass.getDeclaredField("publicSelectedKeys");
            if (PlatformDependent.javaVersion() >= 9 && PlatformDependent.hasUnsafe()) {
                long jObjectFieldOffset = PlatformDependent.objectFieldOffset(declaredField);
                long jObjectFieldOffset2 = PlatformDependent.objectFieldOffset(declaredField2);
                if (jObjectFieldOffset != -1 && jObjectFieldOffset2 != -1) {
                    PlatformDependent.putObject(this.val$unwrappedSelector, jObjectFieldOffset, this.val$selectedKeySet);
                    PlatformDependent.putObject(this.val$unwrappedSelector, jObjectFieldOffset2, this.val$selectedKeySet);
                    return null;
                }
            }
            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredField, true);
            if (thTrySetAccessible != null) {
                return thTrySetAccessible;
            }
            Throwable thTrySetAccessible2 = ReflectionUtil.trySetAccessible(declaredField2, true);
            if (thTrySetAccessible2 != null) {
                return thTrySetAccessible2;
            }
            declaredField.set(this.val$unwrappedSelector, this.val$selectedKeySet);
            declaredField2.set(this.val$unwrappedSelector, this.val$selectedKeySet);
            return null;
        } catch (IllegalAccessException e) {
            return e;
        } catch (NoSuchFieldException e2) {
            return e2;
        }
    }
}
