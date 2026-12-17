package j00;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import ko.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f24427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f24428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f24429d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Provider f24430a;

    static {
        Object obj;
        Provider provider;
        Provider provider2;
        j jVar;
        int i11;
        Logger logger = Logger.getLogger(j.class.getName());
        f24427b = logger;
        f24428c = new String[]{"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i12 = 0;
        loop0: while (true) {
            obj = null;
            if (i12 >= length) {
                logger.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
            Provider provider3 = providers[i12];
            for (String str : f24428c) {
                if (str.equals(provider3.getClass().getName())) {
                    logger.log(Level.FINE, "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i12++;
        }
        int i13 = 2;
        if (provider != null) {
            e0 e0Var = new e0(obj, "setUseSessionTickets", new Class[]{Boolean.TYPE});
            e0 e0Var2 = new e0(obj, "setHostname", new Class[]{String.class});
            e0 e0Var3 = new e0(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            e0 e0Var4 = new e0(obj, "setAlpnProtocols", new Class[]{byte[].class});
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    j.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e10) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e10);
                    try {
                        j.class.getClassLoader().loadClass("android.app.ActivityOptions");
                    } catch (ClassNotFoundException e11) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e11);
                        i13 = 3;
                    }
                    i11 = i13;
                }
            }
            i11 = 1;
            jVar = new f(e0Var, e0Var2, e0Var3, e0Var4, provider, i11);
        } else {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        ((Method) AccessController.doPrivileged(new e(0))).invoke(sSLContext.createSSLEngine(), null);
                        jVar = new g(provider4, (Method) AccessController.doPrivileged(new e(1)), (Method) AccessController.doPrivileged(new e(2)));
                    } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                        provider2 = provider4;
                        jVar = new j(provider2);
                    }
                } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused3) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    try {
                        jVar = new h(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider4);
                    } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                        provider2 = provider4;
                        jVar = new j(provider2);
                    }
                }
            } catch (NoSuchAlgorithmException e12) {
                throw new RuntimeException(e12);
            }
        }
        f24429d = jVar;
    }

    public j(Provider provider) {
        this.f24430a = provider;
    }

    public static byte[] b(List list) {
        l60.h hVar = new l60.h();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = (k) list.get(i11);
            if (kVar != k.HTTP_1_0) {
                hVar.V0(kVar.f24436b.length());
                hVar.d1(kVar.f24436b);
            }
        }
        return hVar.v0(hVar.f27197c);
    }

    public String d(SSLSocket sSLSocket) {
        return null;
    }

    public int e() {
        return 3;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List list) {
    }
}
