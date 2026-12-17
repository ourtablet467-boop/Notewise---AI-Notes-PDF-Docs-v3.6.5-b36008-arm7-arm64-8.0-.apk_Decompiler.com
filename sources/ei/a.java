package ei;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import la.v8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends SSLSocketFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f18121d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLContext f18122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f18123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f18124c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(Context context) throws KeyManagementException {
        this.f18122a = null;
        this.f18123b = context.getApplicationContext();
        this.f18122a = b.b();
        v8.a(context);
        if (b.f18125a == null) {
            synchronized (b.class) {
                try {
                    if (b.f18125a == null) {
                        InputStream inputStreamJ = gi.a.j(context);
                        if (inputStreamJ == null) {
                            inputStreamJ = context.getAssets().open("hmsrootcas.bks");
                        }
                        f fVar = new f();
                        fVar.f18138a = new ArrayList();
                        fVar.c(inputStreamJ);
                        fVar.a();
                        b.f18125a = fVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f18122a.init(null, new X509TrustManager[]{b.f18125a}, null);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a a(Context context) {
        v8.a(context);
        if (f18121d == null) {
            synchronized (a.class) {
                try {
                    if (f18121d == null) {
                        f18121d = new a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (f18121d.f18123b == null && context != null) {
            a aVar = f18121d;
            aVar.getClass();
            aVar.f18123b = context.getApplicationContext();
        }
        return f18121d;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i11) throws IOException {
        Socket socketCreateSocket = this.f18122a.getSocketFactory().createSocket(str, i11);
        if (socketCreateSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            b.a(sSLSocket);
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            ArrayList arrayList = new ArrayList();
            List listAsList = Arrays.asList(b.f18126b);
            for (String str2 : enabledCipherSuites) {
                if (listAsList.contains(str2.toUpperCase(Locale.ENGLISH))) {
                    arrayList.add(str2);
                }
            }
            if (arrayList.isEmpty()) {
                String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList2 = new ArrayList();
                for (String str3 : enabledCipherSuites2) {
                    String upperCase = str3.toUpperCase(Locale.ENGLISH);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= 16) {
                            arrayList2.add(str3);
                            break;
                        }
                        if (upperCase.contains(b.f18127c[i12].toUpperCase(Locale.ENGLISH))) {
                            break;
                        }
                        i12++;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                }
            } else {
                sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
            }
            this.f18124c = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        String[] strArr = this.f18124c;
        return strArr != null ? strArr : new String[0];
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i11) {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
        return createSocket(str, i11);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i11, boolean z5) throws IOException {
        Socket socketCreateSocket = this.f18122a.getSocketFactory().createSocket(socket, str, i11, z5);
        if (socketCreateSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            b.a(sSLSocket);
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            ArrayList arrayList = new ArrayList();
            List listAsList = Arrays.asList(b.f18126b);
            for (String str2 : enabledCipherSuites) {
                if (listAsList.contains(str2.toUpperCase(Locale.ENGLISH))) {
                    arrayList.add(str2);
                }
            }
            if (!arrayList.isEmpty()) {
                sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
            } else {
                String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList2 = new ArrayList();
                for (String str3 : enabledCipherSuites2) {
                    String upperCase = str3.toUpperCase(Locale.ENGLISH);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= 16) {
                            arrayList2.add(str3);
                            break;
                        }
                        if (upperCase.contains(b.f18127c[i12].toUpperCase(Locale.ENGLISH))) {
                            break;
                        }
                        i12++;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                }
            }
            this.f18124c = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }
}
