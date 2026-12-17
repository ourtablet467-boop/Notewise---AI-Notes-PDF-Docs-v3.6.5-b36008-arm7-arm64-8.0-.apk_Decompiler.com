package n9;

import android.os.Parcel;
import android.os.Parcelable;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Arrays;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends q9.a {
    public static final Parcelable.Creator<d> CREATOR = new g.i(29);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29945e;

    public d(long j11, int i11, String str, boolean z5) {
        this.f29942b = str;
        this.f29943c = i11;
        this.f29944d = j11;
        this.f29945e = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (e0.k(this.f29942b, dVar.f29942b) && g() == dVar.g() && this.f29945e == dVar.f29945e) {
                return true;
            }
        }
        return false;
    }

    public final long g() {
        long j11 = this.f29944d;
        return j11 == -1 ? this.f29943c : j11;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29942b, Long.valueOf(g()), Boolean.valueOf(this.f29945e)});
    }

    public final String toString() {
        oc.d dVar = new oc.d(this);
        dVar.b(this.f29942b, DiagnosticsEntry.NAME_KEY);
        dVar.b(Long.valueOf(g()), "version");
        dVar.b(Boolean.valueOf(this.f29945e), "is_fully_rolled_out");
        return dVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f29942b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f29943c);
        long jG = g();
        tf.l(parcel, 3, 8);
        parcel.writeLong(jG);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f29945e ? 1 : 0);
        tf.n(iM, parcel);
    }

    public d(String str, long j11) {
        this(j11, -1, str, false);
    }
}
