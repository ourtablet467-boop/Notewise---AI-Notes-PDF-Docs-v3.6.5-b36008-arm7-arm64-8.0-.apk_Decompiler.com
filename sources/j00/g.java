package j00;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f24417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f24418f;

    public g(Provider provider, Method method, Method method2) {
        super(provider);
        this.f24417e = method;
        this.f24418f = method2;
    }

    @Override // j00.j
    public final void c(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar != k.HTTP_1_0) {
                arrayList.add(kVar.f24436b);
            }
        }
        try {
            this.f24417e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // j00.j
    public final String d(SSLSocket sSLSocket) {
        try {
            return (String) this.f24418f.invoke(sSLSocket, null);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // j00.j
    public final int e() {
        return 1;
    }
}
