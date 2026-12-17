package l60;

import kotlin.jvm.internal.Intrinsics;
import na.fe;
import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f0 f27184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f0 f27185g;

    public f0() {
        this.f27179a = new byte[8192];
        this.f27183e = true;
        this.f27182d = false;
    }

    public final f0 a() {
        f0 f0Var = this.f27184f;
        if (f0Var == this) {
            f0Var = null;
        }
        f0 f0Var2 = this.f27185g;
        Intrinsics.checkNotNull(f0Var2);
        f0Var2.f27184f = this.f27184f;
        f0 f0Var3 = this.f27184f;
        Intrinsics.checkNotNull(f0Var3);
        f0Var3.f27185g = this.f27185g;
        this.f27184f = null;
        this.f27185g = null;
        return f0Var;
    }

    public final void b(f0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f27185g = this;
        segment.f27184f = this.f27184f;
        f0 f0Var = this.f27184f;
        Intrinsics.checkNotNull(f0Var);
        f0Var.f27185g = segment;
        this.f27184f = segment;
    }

    public final f0 c() {
        this.f27182d = true;
        return new f0(this.f27179a, this.f27180b, this.f27181c, true, false);
    }

    public final void d(f0 f0Var, int i11) {
        Intrinsics.checkNotNullParameter(f0Var, OKzW.IAROQvNZdKBfqwv);
        boolean z5 = f0Var.f27183e;
        byte[] bArr = f0Var.f27179a;
        if (!z5) {
            throw new IllegalStateException("only owner can write");
        }
        int i12 = f0Var.f27181c;
        int i13 = i12 + i11;
        if (i13 > 8192) {
            if (f0Var.f27182d) {
                throw new IllegalArgumentException();
            }
            int i14 = f0Var.f27180b;
            if (i13 - i14 > 8192) {
                throw new IllegalArgumentException();
            }
            fe.e(bArr, 0, bArr, i14, i12);
            f0Var.f27181c -= f0Var.f27180b;
            f0Var.f27180b = 0;
        }
        int i15 = f0Var.f27181c;
        int i16 = this.f27180b;
        fe.e(this.f27179a, i15, bArr, i16, i16 + i11);
        f0Var.f27181c += i11;
        this.f27180b += i11;
    }

    public f0(byte[] data, int i11, int i12, boolean z5, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f27179a = data;
        this.f27180b = i11;
        this.f27181c = i12;
        this.f27182d = z5;
        this.f27183e = z11;
    }
}
