package va;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends q9.a {
    public static final Parcelable.Creator<t> CREATOR = new s1.c1(13);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f42850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f42852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f42853f;

    public t(String str, s sVar, String str2, long j11, long j12) {
        this.f42849b = str;
        this.f42850c = sVar;
        this.f42851d = str2;
        this.f42852e = j11;
        this.f42853f = j12;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f42850c);
        String str = this.f42851d;
        int length = String.valueOf(str).length();
        String str2 = this.f42849b;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        a2.b.q(sb2, "origin=", str, ",name=", str2);
        return a2.b.k(sb2, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        s1.c1.a(this, parcel, i11);
    }

    public t(t tVar, long j11, long j12) {
        p9.e0.g(tVar);
        this.f42849b = tVar.f42849b;
        this.f42850c = tVar.f42850c;
        this.f42851d = tVar.f42851d;
        this.f42852e = j11;
        this.f42853f = j12;
    }
}
