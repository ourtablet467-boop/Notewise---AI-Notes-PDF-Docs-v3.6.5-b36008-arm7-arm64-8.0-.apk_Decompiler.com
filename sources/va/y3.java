package va;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y3 extends q9.a {
    public static final Parcelable.Creator<y3> CREATOR = new s1.c1(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f43066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f43067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f43069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Double f43070h;

    public y3(int i11, String str, long j11, Long l11, Float f10, String str2, String str3, Double d11) {
        this.f43064b = i11;
        this.f43065c = str;
        this.f43066d = j11;
        this.f43067e = l11;
        if (i11 == 1) {
            if (f10 != null) {
                d11 = Double.valueOf(f10.doubleValue());
            } else {
                d11 = null;
            }
        }
        this.f43070h = d11;
        this.f43068f = str2;
        this.f43069g = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        s1.c1.b(this, parcel);
    }

    public final Object zza() {
        Long l11 = this.f43067e;
        if (l11 != null) {
            return l11;
        }
        Double d11 = this.f43070h;
        if (d11 != null) {
            return d11;
        }
        String str = this.f43068f;
        if (str != null) {
            return str;
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public y3(long j11, Object obj, String str, String str2) {
        p9.e0.d(str);
        this.f43064b = 2;
        this.f43065c = str;
        this.f43066d = j11;
        this.f43069g = str2;
        if (obj == null) {
            this.f43067e = null;
            this.f43070h = null;
            this.f43068f = null;
            return;
        }
        if (obj instanceof Long) {
            this.f43067e = (Long) obj;
            this.f43070h = null;
            this.f43068f = null;
        } else if (obj instanceof String) {
            this.f43067e = null;
            this.f43070h = null;
            this.f43068f = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f43067e = null;
                this.f43070h = (Double) obj;
                this.f43068f = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    public y3(z3 z3Var) {
        this(z3Var.f43087d, z3Var.f43088e, z3Var.f43086c, z3Var.f43085b);
    }
}
