package n1;

import java.nio.ByteBuffer;
import lo.h0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f29615d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f29617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f29618c = 0;

    public u(h0 h0Var, int i11) {
        this.f29617b = h0Var;
        this.f29616a = i11;
    }

    public final int a(int i11) {
        o1.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.f31335e;
        int i12 = iA + aVarB.f31332b;
        return byteBuffer.getInt((i11 * 4) + byteBuffer.getInt(i12) + i12 + 4);
    }

    public final o1.a b() {
        ThreadLocal threadLocal = f29615d;
        o1.a aVar = (o1.a) threadLocal.get();
        if (aVar == null) {
            aVar = new o1.a();
            threadLocal.set(aVar);
        }
        o1.b bVar = (o1.b) this.f29617b.f27938d;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i11 = iA + bVar.f31332b;
            int i12 = (this.f29616a * 4) + ((ByteBuffer) bVar.f31335e).getInt(i11) + i11 + 4;
            int i13 = ((ByteBuffer) bVar.f31335e).getInt(i12) + i12;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f31335e;
            aVar.f31335e = byteBuffer;
            if (byteBuffer != null) {
                aVar.f31332b = i13;
                int i14 = i13 - byteBuffer.getInt(i13);
                aVar.f31333c = i14;
                aVar.f31334d = ((ByteBuffer) aVar.f31335e).getShort(i14);
                return aVar;
            }
            aVar.f31332b = 0;
            aVar.f31333c = 0;
            aVar.f31334d = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        o1.a aVarB = b();
        int iA = aVarB.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.f31335e).getInt(iA + aVarB.f31332b) : 0));
        sb2.append(", codepoints:");
        o1.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i12 = iA2 + aVarB2.f31332b;
            i11 = ((ByteBuffer) aVarB2.f31335e).getInt(((ByteBuffer) aVarB2.f31335e).getInt(i12) + i12);
        } else {
            i11 = 0;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append(Integer.toHexString(a(i13)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
