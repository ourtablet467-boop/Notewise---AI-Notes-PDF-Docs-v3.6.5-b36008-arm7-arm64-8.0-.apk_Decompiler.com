package yc;

import com.huawei.hms.network.embedded.i7;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f46188d = new a(new int[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f46189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46190c;

    public a(int[] iArr) {
        int length = iArr.length;
        this.f46189b = iArr;
        this.f46190c = length;
    }

    public final boolean equals(Object obj) {
        a aVar;
        int i11;
        int i12;
        if (obj != this) {
            if ((obj instanceof a) && (i12 = this.f46190c) == (i11 = (aVar = (a) obj).f46190c)) {
                for (int i13 = 0; i13 < i12; i13++) {
                    tc.b.h(i13, i12);
                    int i14 = this.f46189b[i13];
                    tc.b.h(i13, i11);
                    if (i14 == aVar.f46189b[i13]) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i11 = 1;
        for (int i12 = 0; i12 < this.f46190c; i12++) {
            i11 = (i11 * 31) + this.f46189b[i12];
        }
        return i11;
    }

    public final String toString() {
        int i11 = this.f46190c;
        if (i11 == 0) {
            return i7.f12444n;
        }
        StringBuilder sb2 = new StringBuilder(i11 * 5);
        sb2.append('[');
        int[] iArr = this.f46189b;
        sb2.append(iArr[0]);
        for (int i12 = 1; i12 < i11; i12++) {
            sb2.append(", ");
            sb2.append(iArr[i12]);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
