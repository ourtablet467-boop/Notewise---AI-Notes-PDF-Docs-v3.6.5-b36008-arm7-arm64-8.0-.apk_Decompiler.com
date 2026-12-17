package m50;

import ff.f;
import java.io.Serializable;
import k50.r;
import kotlin.jvm.internal.Intrinsics;
import na.jb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Comparable, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f28493d = new f(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f28494e = new a(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28496c;

    public a(long j11, long j12) {
        this.f28495b = j11;
        this.f28496c = j12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a other = (a) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        long j11 = other.f28495b;
        long j12 = this.f28495b;
        return j12 != j11 ? Long.compareUnsigned(j12, j11) : Long.compareUnsigned(this.f28496c, other.f28496c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28495b == aVar.f28495b && this.f28496c == aVar.f28496c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28495b ^ this.f28496c);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        jb.a(this.f28495b, bArr, 0, 0, 4);
        bArr[8] = 45;
        jb.a(this.f28495b, bArr, 9, 4, 6);
        bArr[13] = 45;
        jb.a(this.f28495b, bArr, 14, 6, 8);
        bArr[18] = 45;
        jb.a(this.f28496c, bArr, 19, 0, 2);
        bArr[23] = 45;
        jb.a(this.f28496c, bArr, 24, 2, 8);
        return r.h(bArr);
    }
}
