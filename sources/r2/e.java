package r2;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k2.t f37293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k2.t f37294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37296e;

    public e(String str, k2.t tVar, k2.t tVar2, int i11, int i12) {
        tc.b.e(i11 == 0 || i12 == 0);
        tc.b.e(true ^ TextUtils.isEmpty(str));
        this.f37292a = str;
        tVar.getClass();
        this.f37293b = tVar;
        tVar2.getClass();
        this.f37294c = tVar2;
        this.f37295d = i11;
        this.f37296e = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f37295d == eVar.f37295d && this.f37296e == eVar.f37296e && this.f37292a.equals(eVar.f37292a) && this.f37293b.equals(eVar.f37293b) && this.f37294c.equals(eVar.f37294c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f37294c.hashCode() + ((this.f37293b.hashCode() + k2.a.T((((527 + this.f37295d) * 31) + this.f37296e) * 31, 31, this.f37292a)) * 31);
    }
}
