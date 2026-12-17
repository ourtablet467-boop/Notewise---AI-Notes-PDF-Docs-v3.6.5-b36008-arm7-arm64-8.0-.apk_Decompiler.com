package o60;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public StringBuilder f31613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f31614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f31615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f31616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public StringBuilder f31617h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31610a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f31611b = new StringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f31612c = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31618i = false;

    public final void a() {
        if (this.f31618i) {
            String strA = q60.a.a(this.f31615f);
            StringBuilder sb2 = this.f31617h;
            String strA2 = sb2 != null ? q60.a.a(sb2.toString()) : null;
            String str = this.f31614e;
            r60.n nVar = new r60.n();
            nVar.f37787g = str;
            nVar.f37788h = strA;
            nVar.f37789i = strA2;
            this.f31612c.add(nVar);
            this.f31613d = null;
            this.f31618i = false;
            this.f31614e = null;
            this.f31615f = null;
            this.f31617h = null;
        }
    }
}
