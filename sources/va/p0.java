package va;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f42776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f42777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f42778e;

    public p0(long j11, long j12, Bundle bundle, String str, String str2) {
        this.f42774a = str;
        this.f42775b = str2;
        this.f42778e = bundle;
        this.f42776c = j11;
        this.f42777d = j12;
    }

    public static p0 a(t tVar) {
        String str = tVar.f42849b;
        String str2 = tVar.f42851d;
        return new p0(tVar.f42852e, tVar.f42853f, tVar.f42850c.m(), str, str2);
    }

    public final t b() {
        s sVar = new s(new Bundle(this.f42778e));
        return new t(this.f42774a, sVar, this.f42775b, this.f42776c, this.f42777d);
    }

    public final String toString() {
        String string = this.f42778e.toString();
        String str = this.f42775b;
        int length = String.valueOf(str).length();
        String str2 = this.f42774a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        a2.b.q(sb2, "origin=", str, ",name=", str2);
        return a2.b.k(sb2, ",params=", string);
    }
}
