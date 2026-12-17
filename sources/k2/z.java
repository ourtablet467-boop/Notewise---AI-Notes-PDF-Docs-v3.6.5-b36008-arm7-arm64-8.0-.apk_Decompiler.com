package k2;

import android.net.Uri;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f25712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f25714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uc.f1 f25715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25716e;

    static {
        a.b0(0, 1, 2, 3, 4);
        n2.d0.F(5);
        n2.d0.F(6);
        n2.d0.F(7);
    }

    public z(Uri uri, String str, na.s0 s0Var, List list, uc.f1 f1Var, long j11) {
        this.f25712a = uri;
        this.f25713b = i0.o(str);
        this.f25714c = list;
        this.f25715d = f1Var;
        uc.c1 c1VarK = uc.f1.k();
        for (int i11 = 0; i11 < f1Var.size(); i11++) {
            ((b0) f1Var.get(i11)).getClass();
            c1VarK.d(new b0());
        }
        c1VarK.g();
        this.f25716e = j11;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof z) {
                z zVar = (z) obj;
                if (!this.f25712a.equals(zVar.f25712a) || !Objects.equals(this.f25713b, zVar.f25713b) || !Objects.equals(null, null) || !this.f25714c.equals(zVar.f25714c) || !this.f25715d.equals(zVar.f25715d) || this.f25716e != zVar.f25716e) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f25712a.hashCode() * 31;
        String str = this.f25713b;
        return (int) ((((long) ((this.f25715d.hashCode() + ((this.f25714c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 961)) * 31)) * 31) + this.f25716e);
    }
}
