package u4;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f40912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f40913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f40914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f40915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f40916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f40917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f40918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f40919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f40920j;
    public static final e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f40921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e f40922m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f40923n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f40924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f40925p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f40926q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f40927a;

    static {
        boolean z5 = false;
        f40912b = new f(2, z5);
        int i11 = 4;
        f40913c = new f(i11, z5);
        boolean z11 = true;
        f40914d = new e(i11, z11);
        f40915e = new e(5, z11);
        f40916f = new f(3, z5);
        f40917g = new e(6, z11);
        f40918h = new e(7, z11);
        f40919i = new f(1, z5);
        f40920j = new e(2, z11);
        k = new e(3, z11);
        int i12 = 0;
        f40921l = new f(i12, z5);
        f40922m = new e(i12, z11);
        f40923n = new e(1, z11);
        f40924o = new f(5, z11);
        f40925p = new e(8, z11);
        f40926q = new e(9, z11);
    }

    public p0(boolean z5) {
        this.f40927a = z5;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public Object c(Object obj, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return d(value);
    }

    public abstract Object d(String str);

    public abstract void e(String str, Bundle bundle, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public final String toString() {
        return b();
    }
}
