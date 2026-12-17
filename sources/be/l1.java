package be;

import android.os.Build;
import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2887f;

    public l1(int i11, int i12, long j11, long j12, boolean z5, int i13) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f2882a = i11;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f2883b = i12;
        this.f2884c = j11;
        this.f2885d = j12;
        this.f2886e = z5;
        this.f2887f = i13;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        if (this.f2882a != l1Var.f2882a) {
            return false;
        }
        String str = Build.MODEL;
        if (!str.equals(str) || this.f2883b != l1Var.f2883b || this.f2884c != l1Var.f2884c || this.f2885d != l1Var.f2885d || this.f2886e != l1Var.f2886e || this.f2887f != l1Var.f2887f) {
            return false;
        }
        String str2 = Build.MANUFACTURER;
        if (!str2.equals(str2)) {
            return false;
        }
        String str3 = Build.PRODUCT;
        return str3.equals(str3);
    }

    public final int hashCode() {
        int iHashCode = (((((this.f2882a ^ 1000003) * 1000003) ^ Build.MODEL.hashCode()) * 1000003) ^ this.f2883b) * 1000003;
        long j11 = this.f2884c;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f2885d;
        return ((((((((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ (this.f2886e ? 1231 : 1237)) * 1000003) ^ this.f2887f) * 1000003) ^ Build.MANUFACTURER.hashCode()) * 1000003) ^ Build.PRODUCT.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f2882a);
        sb2.append(", model=");
        sb2.append(Build.MODEL);
        sb2.append(", availableProcessors=");
        sb2.append(this.f2883b);
        sb2.append(sFYok.FRtePONCele);
        sb2.append(this.f2884c);
        sb2.append(", diskSpace=");
        sb2.append(this.f2885d);
        sb2.append(", isEmulator=");
        sb2.append(this.f2886e);
        sb2.append(", state=");
        sb2.append(this.f2887f);
        sb2.append(", manufacturer=");
        sb2.append(Build.MANUFACTURER);
        sb2.append(", modelClass=");
        return a2.b.k(sb2, Build.PRODUCT, "}");
    }
}
