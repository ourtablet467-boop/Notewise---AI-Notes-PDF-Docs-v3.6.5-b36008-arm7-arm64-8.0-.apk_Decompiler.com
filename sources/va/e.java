package va;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends q9.a {
    public static final Parcelable.Creator<e> CREATOR = new s1.c1(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y3 f42521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f42522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f42524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f42525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f42526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f42527j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t f42528l;

    public e(String str, String str2, y3 y3Var, long j11, boolean z5, String str3, t tVar, long j12, t tVar2, long j13, t tVar3) {
        this.f42519b = str;
        this.f42520c = str2;
        this.f42521d = y3Var;
        this.f42522e = j11;
        this.f42523f = z5;
        this.f42524g = str3;
        this.f42525h = tVar;
        this.f42526i = j12;
        this.f42527j = tVar2;
        this.k = j13;
        this.f42528l = tVar3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 2, this.f42519b);
        tf.h(parcel, 3, this.f42520c);
        tf.g(parcel, 4, this.f42521d, i11);
        long j11 = this.f42522e;
        tf.l(parcel, 5, 8);
        parcel.writeLong(j11);
        boolean z5 = this.f42523f;
        tf.l(parcel, 6, 4);
        parcel.writeInt(z5 ? 1 : 0);
        tf.h(parcel, 7, this.f42524g);
        tf.g(parcel, 8, this.f42525h, i11);
        long j12 = this.f42526i;
        tf.l(parcel, 9, 8);
        parcel.writeLong(j12);
        tf.g(parcel, 10, this.f42527j, i11);
        tf.l(parcel, 11, 8);
        parcel.writeLong(this.k);
        tf.g(parcel, 12, this.f42528l, i11);
        tf.n(iM, parcel);
    }

    public e(e eVar) {
        p9.e0.g(eVar);
        this.f42519b = eVar.f42519b;
        this.f42520c = eVar.f42520c;
        this.f42521d = eVar.f42521d;
        this.f42522e = eVar.f42522e;
        this.f42523f = eVar.f42523f;
        this.f42524g = eVar.f42524g;
        this.f42525h = eVar.f42525h;
        this.f42526i = eVar.f42526i;
        this.f42527j = eVar.f42527j;
        this.k = eVar.k;
        this.f42528l = eVar.f42528l;
    }
}
