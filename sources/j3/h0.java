package j3;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24604a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24610g;

    public final void a(g0 g0Var, f0 f0Var) {
        if (this.f24606c > 0) {
            g0Var.a(this.f24607d, this.f24608e, this.f24609f, this.f24610g, f0Var);
            this.f24606c = 0;
        }
    }

    public final void b(g0 g0Var, long j11, int i11, int i12, int i13, f0 f0Var) {
        tc.b.p("TrueHD chunk samples must be contiguous in the sample queue.", this.f24610g <= i12 + i13);
        if (this.f24605b) {
            int i14 = this.f24606c;
            int i15 = i14 + 1;
            this.f24606c = i15;
            if (i14 == 0) {
                this.f24607d = j11;
                this.f24608e = i11;
                this.f24609f = 0;
            }
            this.f24609f += i12;
            this.f24610g = i13;
            if (i15 >= 16) {
                a(g0Var, f0Var);
            }
        }
    }

    public final void c(n nVar) {
        if (this.f24605b) {
            return;
        }
        byte[] bArr = this.f24604a;
        int i11 = 0;
        nVar.v(bArr, 0, 10);
        nVar.s();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b11 = bArr[7];
            if ((b11 & 254) == 186) {
                if ((b11 & MessagePack.Code.EXT_TIMESTAMP) == 187) {
                    i11 = 1;
                }
                i11 = 40 << ((bArr[i11 != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i11 == 0) {
            return;
        }
        this.f24605b = true;
    }
}
