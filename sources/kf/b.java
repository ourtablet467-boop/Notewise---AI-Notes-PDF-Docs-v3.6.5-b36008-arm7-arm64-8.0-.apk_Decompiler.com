package kf;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements jf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26248b;

    public /* synthetic */ b(Object obj, int i11) {
        this.f26247a = i11;
        this.f26248b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    @Override // jf.b
    public final Object get() {
        switch (this.f26247a) {
            case 0:
                return new lf.c((dd.h) this.f26248b);
            case 1:
                String str = (String) this.f26248b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new InvalidRegistrarException("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e10) {
                    throw new InvalidRegistrarException(df.f.l("Could not instantiate ", str, "."), e10);
                } catch (InstantiationException e11) {
                    throw new InvalidRegistrarException(df.f.l("Could not instantiate ", str, "."), e11);
                } catch (NoSuchMethodException e12) {
                    throw new InvalidRegistrarException(df.f.k("Could not instantiate ", str), e12);
                } catch (InvocationTargetException e13) {
                    throw new InvalidRegistrarException(df.f.k("Could not instantiate ", str), e13);
                }
            default:
                return (ComponentRegistrar) this.f26248b;
        }
    }
}
