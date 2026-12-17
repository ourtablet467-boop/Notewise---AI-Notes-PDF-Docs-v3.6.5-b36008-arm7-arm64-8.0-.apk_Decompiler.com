package j00;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f24419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f24420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f24421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f24422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f24423i;

    public h(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.f24419e = method;
        this.f24420f = method2;
        this.f24421g = method3;
        this.f24422h = cls;
        this.f24423i = cls2;
    }

    @Override // j00.j
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f24421g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException e10) {
            j.f24427b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e10);
        }
    }

    @Override // j00.j
    public final void c(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = (k) list.get(i11);
            if (kVar != k.HTTP_1_0) {
                arrayList.add(kVar.f24436b);
            }
        }
        try {
            this.f24419e.invoke(null, sSLSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f24422h, this.f24423i}, new i(arrayList)));
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // j00.j
    public final String d(SSLSocket sSLSocket) {
        try {
            i iVar = (i) Proxy.getInvocationHandler(this.f24420f.invoke(null, sSLSocket));
            boolean z5 = iVar.f24425b;
            if (!z5 && iVar.f24426c == null) {
                j.f24427b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            }
            if (z5) {
                return null;
            }
            return iVar.f24426c;
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }

    @Override // j00.j
    public final int e() {
        return 1;
    }
}
