package s7;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements m7.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f39022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f39023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f39025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f39026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f39027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f39028h;

    public h(URL url) {
        l lVar = i.f39029a;
        i8.f.c(url, "Argument must not be null");
        this.f39023c = url;
        this.f39024d = null;
        i8.f.c(lVar, "Argument must not be null");
        this.f39022b = lVar;
    }

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        if (this.f39027g == null) {
            this.f39027g = c().getBytes(m7.e.f28560a);
        }
        messageDigest.update(this.f39027g);
    }

    public final String c() {
        String str = this.f39024d;
        if (str != null) {
            return str;
        }
        URL url = this.f39023c;
        i8.f.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f39026f == null) {
            if (TextUtils.isEmpty(this.f39025e)) {
                String string = this.f39024d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f39023c;
                    i8.f.c(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f39025e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
            }
            this.f39026f = new URL(this.f39025e);
        }
        return this.f39026f;
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f39022b.equals(hVar.f39022b)) {
                return true;
            }
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        if (this.f39028h == 0) {
            int iHashCode = c().hashCode();
            this.f39028h = iHashCode;
            this.f39028h = this.f39022b.hashCode() + (iHashCode * 31);
        }
        return this.f39028h;
    }

    public final String toString() {
        return c();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public h(String str) {
        l lVar = i.f39029a;
        this.f39023c = null;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f39024d = str;
        i8.f.c(lVar, "Argument must not be null");
        this.f39022b = lVar;
    }
}
