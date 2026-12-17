package j00;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f24404e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f24406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f24407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24408d;

    static {
        a[] aVarArr = {a.f24395p, a.f24396q, a.f24397r, a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, a.f24394o, a.f24393n, a.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, a.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, a.TLS_RSA_WITH_AES_128_GCM_SHA256, a.TLS_RSA_WITH_AES_256_GCM_SHA384, a.TLS_RSA_WITH_AES_128_CBC_SHA, a.TLS_RSA_WITH_AES_256_CBC_SHA, a.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        b bVar = new b();
        bVar.f24400a = true;
        bVar.c(aVarArr);
        l lVar = l.TLS_1_3;
        l lVar2 = l.TLS_1_2;
        bVar.d(lVar, lVar2);
        bVar.f24401b = true;
        c cVar = new c(bVar);
        f24404e = cVar;
        l[] lVarArr = {lVar, lVar2, l.TLS_1_1, l.TLS_1_0};
        boolean z5 = cVar.f24405a;
        if (!z5) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (lVarArr.length == 0) {
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
        String[] strArr = new String[lVarArr.length];
        for (int i11 = 0; i11 < lVarArr.length; i11++) {
            strArr[i11] = lVarArr[i11].f24443b;
        }
        if (!z5) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
    }

    public c(b bVar) {
        this.f24405a = bVar.f24400a;
        this.f24406b = (String[]) bVar.f24402c;
        this.f24407c = (String[]) bVar.f24403d;
        this.f24408d = bVar.f24401b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        c cVar = (c) obj;
        boolean z5 = cVar.f24405a;
        boolean z11 = this.f24405a;
        if (z11 != z5) {
            return false;
        }
        if (z11) {
            return Arrays.equals(this.f24406b, cVar.f24406b) && Arrays.equals(this.f24407c, cVar.f24407c) && this.f24408d == cVar.f24408d;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f24405a) {
            return ((((527 + Arrays.hashCode(this.f24406b)) * 31) + Arrays.hashCode(this.f24407c)) * 31) + (!this.f24408d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listUnmodifiableList;
        l lVar;
        if (!this.f24405a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f24406b;
        if (strArr == null) {
            listUnmodifiableList = null;
        } else {
            a[] aVarArr = new a[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str = strArr[i11];
                aVarArr[i11] = str.startsWith("SSL_") ? a.valueOf("TLS_" + str.substring(4)) : a.valueOf(str);
            }
            String[] strArr2 = m.f24444a;
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) aVarArr.clone()));
        }
        StringBuilder sbO = df.f.o("ConnectionSpec(cipherSuites=", listUnmodifiableList == null ? "[use default]" : listUnmodifiableList.toString(), ", tlsVersions=");
        String[] strArr3 = this.f24407c;
        l[] lVarArr = new l[strArr3.length];
        for (int i12 = 0; i12 < strArr3.length; i12++) {
            String str2 = strArr3[i12];
            if ("TLSv1.3".equals(str2)) {
                lVar = l.TLS_1_3;
            } else if ("TLSv1.2".equals(str2)) {
                lVar = l.TLS_1_2;
            } else if ("TLSv1.1".equals(str2)) {
                lVar = l.TLS_1_1;
            } else if ("TLSv1".equals(str2)) {
                lVar = l.TLS_1_0;
            } else {
                if (!"SSLv3".equals(str2)) {
                    throw new IllegalArgumentException(df.f.k("Unexpected TLS version: ", str2));
                }
                lVar = l.SSL_3_0;
            }
            lVarArr[i12] = lVar;
        }
        String[] strArr4 = m.f24444a;
        sbO.append(Collections.unmodifiableList(Arrays.asList((Object[]) lVarArr.clone())));
        sbO.append(", supportsTlsExtensions=");
        return df.f.n(sbO, this.f24408d, ")");
    }
}
