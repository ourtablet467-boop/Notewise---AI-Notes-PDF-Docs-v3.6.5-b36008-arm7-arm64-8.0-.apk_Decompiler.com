package h8;

import i8.f;
import java.security.MessageDigest;
import m7.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f22148b;

    public d(Object obj) {
        f.c(obj, "Argument must not be null");
        this.f22148b = obj;
    }

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(this.f22148b.toString().getBytes(e.f28560a));
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f22148b.equals(((d) obj).f22148b);
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        return this.f22148b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f22148b + '}';
    }
}
