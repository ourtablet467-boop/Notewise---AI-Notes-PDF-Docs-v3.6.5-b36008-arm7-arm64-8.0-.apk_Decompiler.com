package h8;

import i8.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import m7.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f22145c;

    public a(int i11, e eVar) {
        this.f22144b = i11;
        this.f22145c = eVar;
    }

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        this.f22145c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f22144b).array());
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f22144b == aVar.f22144b && this.f22145c.equals(aVar.f22145c)) {
                return true;
            }
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        return l.h(this.f22144b, this.f22145c);
    }
}
