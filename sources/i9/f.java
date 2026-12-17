package i9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends q9.a {
    public static final Parcelable.Creator<f> CREATOR = new g.i(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f23205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f23206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f23210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f23211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f23212i;

    public f(e eVar, b bVar, String str, boolean z5, int i11, d dVar, c cVar, boolean z11) {
        e0.g(eVar);
        this.f23205b = eVar;
        e0.g(bVar);
        this.f23206c = bVar;
        this.f23207d = str;
        this.f23208e = z5;
        this.f23209f = i11;
        this.f23210g = dVar == null ? new d(null, false, null) : dVar;
        this.f23211h = cVar == null ? new c(false, null) : cVar;
        this.f23212i = z11;
    }

    public static a g() {
        a aVar = new a();
        aVar.f23182a = new e(false);
        aVar.f23183b = new b(false, null, null, true, null, null, false, null, null);
        aVar.f23184c = new d(null, false, null);
        aVar.f23185d = new c(false, null);
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return e0.k(this.f23205b, fVar.f23205b) && e0.k(this.f23206c, fVar.f23206c) && e0.k(this.f23210g, fVar.f23210g) && e0.k(this.f23211h, fVar.f23211h) && e0.k(this.f23207d, fVar.f23207d) && this.f23208e == fVar.f23208e && this.f23209f == fVar.f23209f && this.f23212i == fVar.f23212i;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23205b, this.f23206c, this.f23210g, this.f23211h, this.f23207d, Boolean.valueOf(this.f23208e), Integer.valueOf(this.f23209f), Boolean.valueOf(this.f23212i)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f23205b, i11);
        tf.g(parcel, 2, this.f23206c, i11);
        tf.h(parcel, 3, this.f23207d);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f23208e ? 1 : 0);
        tf.l(parcel, 5, 4);
        parcel.writeInt(this.f23209f);
        tf.g(parcel, 6, this.f23210g, i11);
        tf.g(parcel, 7, this.f23211h, i11);
        tf.l(parcel, 8, 4);
        parcel.writeInt(this.f23212i ? 1 : 0);
        tf.n(iM, parcel);
    }
}
