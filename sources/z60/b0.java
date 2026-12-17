package z60;

import java.util.HashMap;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final HashMap f47445y = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w6.c f47447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f47448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47449d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[][] f47452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m[] f47453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[][] f47454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f47455j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f47456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f47457m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f47458n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f47459o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f47460p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f47461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f47462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f47463s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f47464t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f47465u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f47466v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f47467w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f47468x;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f47450e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f47451f = new HashMap();
    public char k = CharCompanionObject.MAX_VALUE;

    public b0(int i11, Object obj, String str, int i12, float f10, float f11, float f12, String str2, String str3, String str4, String str5, String str6) {
        this.f47455j = null;
        this.f47446a = i11;
        this.f47448c = obj;
        this.f47449d = str;
        this.f47456l = f10;
        this.f47457m = f11;
        this.f47458n = f12;
        this.f47464t = str2;
        this.f47465u = str3;
        this.f47466v = str4;
        this.f47467w = str5;
        this.f47468x = str6;
        if (i12 != 0) {
            this.f47455j = new HashMap(i12);
        } else {
            i12 = 256;
        }
        this.f47452g = new float[i12][];
        this.f47453h = new m[i12];
        this.f47454i = new int[i12][];
        f47445y.put(Integer.valueOf(i11), this);
    }

    public final w6.c a() {
        if (this.f47447b == null) {
            Object obj = this.f47448c;
            String str = this.f47449d;
            if (obj == null) {
                this.f47447b = t.a(str);
            } else {
                this.f47447b = t.a(str);
            }
        }
        return this.f47447b;
    }
}
