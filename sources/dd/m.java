package dd;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.network.embedded.c4;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import na.eg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Comparable, Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16884c;

    public m(long j11, int i11) {
        c.a(i11, j11);
        this.f16883b = j11;
        this.f16884c = i11;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(m other) {
        Intrinsics.checkNotNullParameter(other, "other");
        d50.a[] selectors = {k.f16881b, l.f16882b};
        Intrinsics.checkNotNullParameter(selectors, "selectors");
        for (int i11 = 0; i11 < 2; i11++) {
            d50.a aVar = selectors[i11];
            int iA = eg.a((Comparable) aVar.invoke(this), (Comparable) aVar.invoke(other));
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof m) && compareTo((m) obj) == 0);
    }

    public final int hashCode() {
        long j11 = this.f16883b;
        return (((((int) j11) * 1369) + ((int) (j11 >> 32))) * 37) + this.f16884c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Timestamp(seconds=");
        sb2.append(this.f16883b);
        sb2.append(", nanoseconds=");
        return k2.a.X(sb2, this.f16884c, c4.f11940l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f16883b);
        dest.writeInt(this.f16884c);
    }

    public m(Date date) {
        o40.h hVar;
        Intrinsics.checkNotNullParameter(date, "date");
        long j11 = 1000;
        long time = date.getTime() / j11;
        int time2 = (int) ((date.getTime() % j11) * ((long) 1000000));
        if (time2 < 0) {
            hVar = new o40.h(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000));
        } else {
            hVar = new o40.h(Long.valueOf(time), Integer.valueOf(time2));
        }
        long jLongValue = ((Number) hVar.f31491b).longValue();
        int iIntValue = ((Number) hVar.f31492c).intValue();
        c.a(iIntValue, jLongValue);
        this.f16883b = jLongValue;
        this.f16884c = iIntValue;
    }
}
