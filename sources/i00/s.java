package i00;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f22859a = Collections.unmodifiableList(Arrays.asList(j00.k.HTTP_2));

    public static SSLSocket a(SSLSocketFactory sSLSocketFactory, Socket socket, String str, int i11, j00.c cVar) throws IOException {
        j00.k kVar;
        tc.b.k(sSLSocketFactory, "sslSocketFactory");
        tc.b.k(socket, "socket");
        tc.b.k(cVar, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i11, true);
        String[] strArr = cVar.f24406b;
        String[] strArr2 = strArr != null ? (String[]) j00.m.a(strArr, sSLSocket.getEnabledCipherSuites()) : null;
        String[] strArr3 = (String[]) j00.m.a(cVar.f24407c, sSLSocket.getEnabledProtocols());
        j00.b bVar = new j00.b(cVar);
        if (!bVar.f24400a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        if (strArr2 == null) {
            bVar.f24402c = null;
        } else {
            bVar.f24402c = (String[]) strArr2.clone();
        }
        if (!bVar.f24400a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (strArr3 == null) {
            bVar.f24403d = null;
        } else {
            bVar.f24403d = (String[]) strArr3.clone();
        }
        j00.c cVar2 = new j00.c(bVar);
        sSLSocket.setEnabledProtocols(cVar2.f24407c);
        String[] strArr4 = cVar2.f24406b;
        if (strArr4 != null) {
            sSLSocket.setEnabledCipherSuites(strArr4);
        }
        p pVar = p.f22856c;
        boolean z5 = cVar.f24408d;
        List list = f22859a;
        String strD = pVar.d(sSLSocket, str, z5 ? list : null);
        if (strD.equals("http/1.0")) {
            kVar = j00.k.HTTP_1_0;
        } else if (strD.equals("http/1.1")) {
            kVar = j00.k.HTTP_1_1;
        } else if (strD.equals("h2")) {
            kVar = j00.k.HTTP_2;
        } else {
            if (!strD.equals("spdy/3.1")) {
                throw new IOException("Unexpected protocol: ".concat(strD));
            }
            kVar = j00.k.SPDY_3;
        }
        tc.b.o(strD, "Only " + list + " are supported, but negotiated protocol is %s", list.contains(kVar));
        if (j00.d.f24409a.verify((str.startsWith("[") && str.endsWith("]")) ? df.f.h(1, 1, str) : str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
    }
}
