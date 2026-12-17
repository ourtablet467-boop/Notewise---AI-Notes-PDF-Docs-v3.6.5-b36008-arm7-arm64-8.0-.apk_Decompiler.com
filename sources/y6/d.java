package y6;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f45989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f45990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f45991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45993e;

    public d(ArrayList arrayList, char c8, double d11, String str, String str2) {
        this.f45989a = arrayList;
        this.f45990b = c8;
        this.f45991c = d11;
        this.f45992d = str;
        this.f45993e = str2;
    }

    public static int a(char c8, String str, String str2) {
        return str2.hashCode() + k2.a.T(c8 * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.f45990b, this.f45993e, this.f45992d);
    }
}
