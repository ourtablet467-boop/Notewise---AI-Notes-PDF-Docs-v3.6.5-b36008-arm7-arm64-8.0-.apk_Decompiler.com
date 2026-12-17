package o2;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31423d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f31424e;

    public r(byte[] bArr, int i11, int i12) {
        this.f31424e = bArr;
        this.f31421b = i11;
        this.f31422c = i11;
        this.f31420a = i12;
        a();
    }

    public void a() {
        int i11;
        int i12 = this.f31422c;
        tc.b.q(i12 >= 0 && (i12 < (i11 = this.f31420a) || (i12 == i11 && this.f31423d == 0)));
    }

    public boolean b(int i11) {
        int i12 = this.f31422c;
        int i13 = i11 / 8;
        int i14 = i12 + i13;
        int i15 = (this.f31423d + i11) - (i13 * 8);
        if (i15 > 7) {
            i14++;
            i15 -= 8;
        }
        boolean z5 = true;
        loop0: while (true) {
            while (true) {
                i12++;
                if (i12 > i14 || i14 > this.f31420a) {
                    break loop0;
                }
                if (h(i12)) {
                    i14++;
                    i12 += 2;
                }
            }
        }
        int i16 = this.f31420a;
        if (i14 >= i16 && (i14 != i16 || i15 != 0)) {
            z5 = false;
        }
        return z5;
    }

    public boolean c() {
        int i11 = this.f31422c;
        int i12 = this.f31423d;
        int i13 = 0;
        while (this.f31422c < this.f31420a && !d()) {
            i13++;
        }
        boolean z5 = this.f31422c == this.f31420a;
        this.f31422c = i11;
        this.f31423d = i12;
        return !z5 && b((i13 * 2) + 1);
    }

    public boolean d() {
        boolean z5 = (this.f31424e[this.f31422c] & (128 >> this.f31423d)) != 0;
        i();
        return z5;
    }

    public int e(int i11) {
        int i12;
        int i13;
        this.f31423d += i11;
        int i14 = 0;
        while (true) {
            i12 = this.f31423d;
            i13 = 2;
            if (i12 <= 8) {
                break;
            }
            int i15 = i12 - 8;
            this.f31423d = i15;
            byte[] bArr = this.f31424e;
            int i16 = this.f31422c;
            i14 |= (bArr[i16] & MessagePack.Code.EXT_TIMESTAMP) << i15;
            if (!h(i16 + 1)) {
                i13 = 1;
            }
            this.f31422c = i16 + i13;
        }
        byte[] bArr2 = this.f31424e;
        int i17 = this.f31422c;
        int i18 = ((-1) >>> (32 - i11)) & (i14 | ((bArr2[i17] & MessagePack.Code.EXT_TIMESTAMP) >> (8 - i12)));
        if (i12 == 8) {
            this.f31423d = 0;
            if (!h(i17 + 1)) {
                i13 = 1;
            }
            this.f31422c = i17 + i13;
        }
        a();
        return i18;
    }

    public int f() {
        int iE = 0;
        int i11 = 0;
        while (!d()) {
            i11++;
        }
        int i12 = (1 << i11) - 1;
        if (i11 > 0) {
            iE = e(i11);
        }
        return i12 + iE;
    }

    public int g() {
        int iF = f();
        return ((iF + 1) / 2) * (iF % 2 == 0 ? -1 : 1);
    }

    public boolean h(int i11) {
        int i12 = i11 - 2;
        if (this.f31421b <= i12 && i11 < this.f31420a) {
            byte[] bArr = this.f31424e;
            if (bArr[i11] == 3 && bArr[i12] == 0 && bArr[i11 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        int i11 = 1;
        int i12 = this.f31423d + 1;
        this.f31423d = i12;
        if (i12 == 8) {
            this.f31423d = 0;
            int i13 = this.f31422c;
            if (h(i13 + 1)) {
                i11 = 2;
            }
            this.f31422c = i13 + i11;
        }
        a();
    }

    public void j(int i11) {
        int i12 = this.f31422c;
        int i13 = i11 / 8;
        int i14 = i12 + i13;
        this.f31422c = i14;
        int i15 = (i11 - (i13 * 8)) + this.f31423d;
        this.f31423d = i15;
        if (i15 > 7) {
            this.f31422c = i14 + 1;
            this.f31423d = i15 - 8;
        }
        while (true) {
            while (true) {
                i12++;
                if (i12 > this.f31422c) {
                    a();
                    return;
                } else if (h(i12)) {
                    this.f31422c++;
                    i12 += 2;
                }
            }
        }
    }
}
