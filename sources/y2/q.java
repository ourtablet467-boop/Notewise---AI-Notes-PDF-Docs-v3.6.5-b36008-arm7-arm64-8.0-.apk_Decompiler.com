package y2;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f45920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45921c;

    public q(String str, boolean z5, boolean z11) {
        this.f45919a = str;
        this.f45920b = z5;
        this.f45921c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == q.class) {
            q qVar = (q) obj;
            if (TextUtils.equals(this.f45919a, qVar.f45919a) && this.f45920b == qVar.f45920b && this.f45921c == qVar.f45921c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = 1237;
        int iT = (k2.a.T(31, 31, this.f45919a) + (this.f45920b ? 1231 : 1237)) * 31;
        if (this.f45921c) {
            i11 = 1231;
        }
        return iT + i11;
    }
}
