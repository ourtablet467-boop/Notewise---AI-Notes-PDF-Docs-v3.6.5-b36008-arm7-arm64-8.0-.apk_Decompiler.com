package k7;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f25881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f25882c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f25880a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25883d = 0;

    public final boolean a() {
        return this.f25882c.f25871b != 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b b() {
        byte[] bArr;
        if (this.f25881b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f25882c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 6; i11++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f25882c.f25875f = this.f25881b.getShort();
            this.f25882c.f25876g = this.f25881b.getShort();
            int iC = c();
            b bVar = this.f25882c;
            bVar.f25877h = (iC & 128) != 0;
            bVar.f25878i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f25882c.f25879j = c();
            b bVar2 = this.f25882c;
            c();
            bVar2.getClass();
            if (this.f25882c.f25877h && !a()) {
                b bVar3 = this.f25882c;
                bVar3.f25870a = e(bVar3.f25878i);
                b bVar4 = this.f25882c;
                bVar4.k = bVar4.f25870a[bVar4.f25879j];
            }
        } else {
            this.f25882c.f25871b = 1;
        }
        if (!a()) {
            boolean z5 = false;
            loop1: while (true) {
                while (true) {
                    if (z5 || a() || this.f25882c.f25872c > Integer.MAX_VALUE) {
                        break loop1;
                    }
                    int iC2 = c();
                    if (iC2 == 33) {
                        int iC3 = c();
                        if (iC3 == 1) {
                            f();
                        } else if (iC3 == 249) {
                            this.f25882c.f25873d = new a();
                            c();
                            int iC4 = c();
                            a aVar = this.f25882c.f25873d;
                            int i12 = (iC4 & 28) >> 2;
                            aVar.f25866g = i12;
                            if (i12 == 0) {
                                aVar.f25866g = 1;
                            }
                            aVar.f25865f = (iC4 & 1) != 0;
                            short s4 = this.f25881b.getShort();
                            if (s4 < 2) {
                                s4 = 10;
                            }
                            a aVar2 = this.f25882c.f25873d;
                            aVar2.f25868i = s4 * 10;
                            aVar2.f25867h = c();
                            c();
                        } else if (iC3 == 254) {
                            f();
                        } else if (iC3 != 255) {
                            f();
                        } else {
                            d();
                            StringBuilder sb3 = new StringBuilder();
                            int i13 = 0;
                            while (true) {
                                bArr = this.f25880a;
                                if (i13 >= 11) {
                                    break;
                                }
                                sb3.append((char) bArr[i13]);
                                i13++;
                            }
                            if (sb3.toString().equals("NETSCAPE2.0")) {
                                while (true) {
                                    d();
                                    if (bArr[0] == 1) {
                                        byte b11 = bArr[1];
                                        byte b12 = bArr[2];
                                        this.f25882c.getClass();
                                    }
                                    if (this.f25883d > 0) {
                                        if (a()) {
                                        }
                                    }
                                }
                            } else {
                                f();
                            }
                        }
                    } else if (iC2 == 44) {
                        b bVar5 = this.f25882c;
                        if (bVar5.f25873d == null) {
                            bVar5.f25873d = new a();
                        }
                        bVar5.f25873d.f25860a = this.f25881b.getShort();
                        this.f25882c.f25873d.f25861b = this.f25881b.getShort();
                        this.f25882c.f25873d.f25862c = this.f25881b.getShort();
                        this.f25882c.f25873d.f25863d = this.f25881b.getShort();
                        int iC5 = c();
                        boolean z11 = (iC5 & 128) != 0;
                        int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                        a aVar3 = this.f25882c.f25873d;
                        aVar3.f25864e = (iC5 & 64) != 0;
                        if (z11) {
                            aVar3.k = e(iPow);
                        } else {
                            aVar3.k = null;
                        }
                        this.f25882c.f25873d.f25869j = this.f25881b.position();
                        c();
                        f();
                        if (!a()) {
                            b bVar6 = this.f25882c;
                            bVar6.f25872c++;
                            bVar6.f25874e.add(bVar6.f25873d);
                        }
                    } else if (iC2 != 59) {
                        this.f25882c.f25871b = 1;
                    } else {
                        z5 = true;
                    }
                }
            }
            b bVar7 = this.f25882c;
            if (bVar7.f25872c < 0) {
                bVar7.f25871b = 1;
            }
        }
        return this.f25882c;
    }

    public final int c() {
        try {
            return this.f25881b.get() & MessagePack.Code.EXT_TIMESTAMP;
        } catch (Exception unused) {
            this.f25882c.f25871b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f25883d = iC;
        if (iC > 0) {
            int i11 = 0;
            while (true) {
                try {
                    int i12 = this.f25883d;
                    if (i11 >= i12) {
                        break;
                    }
                    int i13 = i12 - i11;
                    this.f25881b.get(this.f25880a, i11, i13);
                    i11 += i13;
                } catch (Exception unused) {
                    Log.isLoggable("GifHeaderParser", 3);
                    this.f25882c.f25871b = 1;
                }
            }
        }
    }

    public final int[] e(int i11) {
        byte[] bArr = new byte[i11 * 3];
        int[] iArr = null;
        try {
            this.f25881b.get(bArr);
            iArr = new int[256];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = bArr[i13] & MessagePack.Code.EXT_TIMESTAMP;
                int i15 = i13 + 2;
                int i16 = bArr[i13 + 1] & MessagePack.Code.EXT_TIMESTAMP;
                i13 += 3;
                int i17 = i12 + 1;
                iArr[i12] = (i16 << 8) | (i14 << 16) | (-16777216) | (bArr[i15] & MessagePack.Code.EXT_TIMESTAMP);
                i12 = i17;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f25882c.f25871b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.f25881b.position(Math.min(this.f25881b.position() + iC, this.f25881b.limit()));
        } while (iC > 0);
    }
}
