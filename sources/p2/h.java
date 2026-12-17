package p2;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f34115i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f34116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f34118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f34119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34123h;

    static {
        d0.a("media3.datasource");
    }

    public h(Uri uri, int i11, byte[] bArr, Map map, long j11, long j12, String str, int i12) {
        tc.b.e(j11 >= 0);
        tc.b.e(j11 >= 0);
        tc.b.e(j12 > 0 || j12 == -1);
        uri.getClass();
        this.f34116a = uri;
        this.f34117b = i11;
        this.f34118c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f34119d = Collections.unmodifiableMap(new HashMap(map));
        this.f34120e = j11;
        this.f34121f = j12;
        this.f34122g = str;
        this.f34123h = i12;
    }

    public final h a(long j11) {
        long j12 = this.f34121f;
        long j13 = j12 != -1 ? j12 - j11 : -1L;
        if (j11 == 0 && j12 == j13) {
            return this;
        }
        return new h(this.f34116a, this.f34117b, this.f34118c, this.f34119d, this.f34120e + j11, j13, this.f34122g, this.f34123h);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        int i11 = this.f34117b;
        if (i11 == 1) {
            str = "GET";
        } else if (i11 == 2) {
            str = "POST";
        } else {
            if (i11 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append(this.f34116a);
        sb2.append(", ");
        sb2.append(this.f34120e);
        sb2.append(", ");
        sb2.append(this.f34121f);
        sb2.append(", ");
        sb2.append(this.f34122g);
        sb2.append(", ");
        return a2.b.g(this.f34123h, "]", sb2);
    }
}
