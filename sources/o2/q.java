package o2;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f31414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f31415j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f31416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte f31417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte f31418n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte f31419o;

    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    public q(p pVar) {
        int iG;
        int i11;
        int i12 = pVar.f31404a;
        ByteBuffer byteBuffer = pVar.f31405b;
        tc.b.e(i12 == 1);
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        h4.f fVar = new h4.f(iRemaining, bArr);
        this.f31412g = fVar.g(3);
        fVar.o();
        boolean zF = fVar.f();
        this.f31406a = zF;
        if (zF) {
            fVar.g(5);
            this.f31407b = false;
            this.f31413h = false;
        } else {
            if (fVar.f()) {
                fVar.p(64);
                if (fVar.f()) {
                    int i13 = 0;
                    while (!fVar.f()) {
                        i13++;
                    }
                    if (i13 < 32) {
                        fVar.p(i13);
                    }
                }
                boolean zF2 = fVar.f();
                this.f31407b = zF2;
                if (zF2) {
                    fVar.p(47);
                }
                this.f31413h = fVar.f();
                iG = fVar.g(5);
                for (i11 = 0; i11 <= iG; i11++) {
                    fVar.p(12);
                    if (i11 == 0) {
                        if (fVar.g(5) > 7) {
                            fVar.f();
                        }
                        if (this.f31407b) {
                            fVar.o();
                        }
                        if (!this.f31413h && fVar.f()) {
                            if (i11 == 0) {
                                fVar.g(4);
                            } else {
                                fVar.p(4);
                            }
                        }
                    } else if (fVar.g(5) > 7) {
                        fVar.o();
                    }
                    if (this.f31407b) {
                        fVar.o();
                    }
                    if (!this.f31413h) {
                    }
                }
            } else {
                this.f31407b = false;
            }
            this.f31413h = fVar.f();
            iG = fVar.g(5);
            while (i11 <= iG) {
                fVar.p(12);
                if (i11 == 0) {
                    if (fVar.g(5) > 7) {
                        fVar.f();
                    }
                    if (this.f31407b) {
                        fVar.o();
                    }
                    if (!this.f31413h) {
                    }
                } else if (fVar.g(5) > 7) {
                    fVar.o();
                }
                if (this.f31407b) {
                    fVar.o();
                }
                if (!this.f31413h) {
                }
            }
        }
        int iG2 = fVar.g(4);
        int iG3 = fVar.g(4);
        fVar.p(iG2 + 1);
        fVar.p(iG3 + 1);
        if (this.f31406a) {
            this.f31408c = false;
        } else {
            this.f31408c = fVar.f();
        }
        if (this.f31408c) {
            fVar.p(4);
            fVar.p(3);
        }
        fVar.p(3);
        if (this.f31406a) {
            this.f31410e = true;
            this.f31409d = true;
            this.f31411f = 0;
        } else {
            fVar.p(4);
            boolean zF3 = fVar.f();
            if (zF3) {
                fVar.p(2);
            }
            if (fVar.f()) {
                this.f31409d = true;
            } else {
                this.f31409d = fVar.f();
            }
            if (!this.f31409d || fVar.f()) {
                this.f31410e = true;
            } else {
                this.f31410e = fVar.f();
            }
            if (zF3) {
                this.f31411f = fVar.g(3) + 1;
            } else {
                this.f31411f = 0;
            }
        }
        fVar.p(3);
        boolean zF4 = fVar.f();
        if (this.f31412g == 2 && zF4) {
            this.f31414i = fVar.f();
        } else {
            this.f31414i = false;
        }
        if (this.f31412g != 1) {
            this.f31415j = fVar.f();
        } else {
            this.f31415j = false;
        }
        if (fVar.f()) {
            this.f31417m = (byte) fVar.g(8);
            this.f31418n = (byte) fVar.g(8);
            this.f31419o = (byte) fVar.g(8);
        } else {
            this.f31417m = (byte) 0;
            this.f31418n = (byte) 0;
            this.f31419o = (byte) 0;
        }
        if (this.f31415j) {
            fVar.o();
            this.k = false;
            this.f31416l = false;
        } else if (this.f31417m == 1 && this.f31418n == 13 && this.f31419o == 0) {
            this.k = false;
            this.f31416l = false;
        } else {
            fVar.o();
            int i14 = this.f31412g;
            if (i14 == 0) {
                this.k = true;
                this.f31416l = true;
            } else if (i14 == 1) {
                this.k = false;
                this.f31416l = false;
            } else if (this.f31414i) {
                boolean zF5 = fVar.f();
                this.k = zF5;
                if (zF5) {
                    this.f31416l = fVar.f();
                } else {
                    this.f31416l = false;
                }
            } else {
                this.k = true;
                this.f31416l = false;
            }
            if (this.k && this.f31416l) {
                fVar.g(2);
            }
        }
        fVar.o();
    }
}
