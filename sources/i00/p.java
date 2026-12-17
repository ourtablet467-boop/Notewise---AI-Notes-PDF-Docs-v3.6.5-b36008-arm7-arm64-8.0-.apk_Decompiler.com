package i00;

import h00.b1;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f22855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f22856c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j00.j f22857a;

    static {
        p pVar;
        Logger logger = Logger.getLogger(p.class.getName());
        f22855b = logger;
        j00.j jVar = j00.j.f24429d;
        ClassLoader classLoader = p.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e10) {
            logger.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e10);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e11) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e11);
                pVar = new p(jVar);
            }
        }
        pVar = new o(jVar);
        f22856c = pVar;
    }

    public p(j00.j jVar) {
        tc.b.k(jVar, "platform");
        this.f22857a = jVar;
    }

    public static boolean c(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            tc.b.d(str, "Userinfo must not be present on authority: '%s'", b1.a(str).getAuthority().indexOf(64) == -1);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void a(SSLSocket sSLSocket, String str, List list) {
        this.f22857a.c(sSLSocket, str, list);
    }

    public String b(SSLSocket sSLSocket) {
        return this.f22857a.d(sSLSocket);
    }

    public String d(SSLSocket sSLSocket, String str, List list) {
        j00.j jVar = this.f22857a;
        if (list != null) {
            a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strB = b(sSLSocket);
            if (strB != null) {
                jVar.a(sSLSocket);
                return strB;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } catch (Throwable th2) {
            jVar.a(sSLSocket);
            throw th2;
        }
    }
}
