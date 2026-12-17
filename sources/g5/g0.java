package g5;

import android.view.View;
import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20028a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20033f;

    public g0(int i11) {
        this.f20029b = i11;
        byte[] bArr = new byte[131];
        this.f20033f = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i11, int i12) {
        if (this.f20030c) {
            int i13 = i12 - i11;
            byte[] bArr2 = (byte[]) this.f20033f;
            int length = bArr2.length;
            int i14 = this.f20032e;
            if (length < i14 + i13) {
                this.f20033f = Arrays.copyOf(bArr2, (i14 + i13) * 2);
            }
            System.arraycopy(bArr, i11, (byte[]) this.f20033f, this.f20032e, i13);
            this.f20032e += i13;
        }
    }

    public void b() {
        this.f20032e = this.f20030c ? ((p0) this.f20033f).i() : ((p0) this.f20033f).m();
    }

    public void c(View view, int i11) {
        if (this.f20030c) {
            this.f20032e = ((p0) this.f20033f).o() + ((p0) this.f20033f).d(view);
        } else {
            this.f20032e = ((p0) this.f20033f).g(view);
        }
        this.f20029b = i11;
    }

    public void d(View view, int i11) {
        int iO = ((p0) this.f20033f).o();
        if (iO >= 0) {
            c(view, i11);
            return;
        }
        this.f20029b = i11;
        if (this.f20030c) {
            int i12 = (((p0) this.f20033f).i() - iO) - ((p0) this.f20033f).d(view);
            this.f20032e = ((p0) this.f20033f).i() - i12;
            if (i12 > 0) {
                int iE = this.f20032e - ((p0) this.f20033f).e(view);
                int iM = ((p0) this.f20033f).m();
                int iMin = iE - (Math.min(((p0) this.f20033f).g(view) - iM, 0) + iM);
                if (iMin < 0) {
                    this.f20032e = Math.min(i12, -iMin) + this.f20032e;
                }
            }
        } else {
            int iG = ((p0) this.f20033f).g(view);
            int iM2 = iG - ((p0) this.f20033f).m();
            this.f20032e = iG;
            if (iM2 > 0) {
                int i13 = (((p0) this.f20033f).i() - Math.min(0, (((p0) this.f20033f).i() - iO) - ((p0) this.f20033f).d(view))) - (((p0) this.f20033f).e(view) + iG);
                if (i13 < 0) {
                    this.f20032e -= Math.min(iM2, -i13);
                }
            }
        }
    }

    public boolean e(int i11) {
        if (!this.f20030c) {
            return false;
        }
        this.f20032e -= i11;
        this.f20030c = false;
        this.f20031d = true;
        return true;
    }

    public void f(int i11) {
        this.f20030c |= i11 > 0;
        this.f20029b += i11;
    }

    public void g() {
        switch (this.f20028a) {
            case 0:
                this.f20029b = -1;
                this.f20032e = IntCompanionObject.MIN_VALUE;
                this.f20030c = false;
                this.f20031d = false;
                break;
            default:
                this.f20030c = false;
                this.f20031d = false;
                break;
        }
    }

    public void h(int i11) {
        boolean z5 = true;
        tc.b.q(!this.f20030c);
        if (i11 != this.f20029b) {
            z5 = false;
        }
        this.f20030c = z5;
        if (z5) {
            this.f20032e = 3;
            this.f20031d = false;
        }
    }

    public String toString() {
        switch (this.f20028a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
                sb2.append(this.f20029b);
                sb2.append(", mCoordinate=");
                sb2.append(this.f20032e);
                sb2.append(", mLayoutFromEnd=");
                sb2.append(this.f20030c);
                sb2.append(", mValid=");
                return a2.b.l(sb2, this.f20031d, '}');
            default:
                return super.toString();
        }
    }

    public g0(r2.x0 x0Var) {
        this.f20033f = x0Var;
    }

    public g0() {
        g();
    }
}
