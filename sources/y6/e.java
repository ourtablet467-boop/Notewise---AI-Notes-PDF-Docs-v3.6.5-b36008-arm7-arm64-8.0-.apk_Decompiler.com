package y6;

import io.ably.lib.rest.Auth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f45994c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f45995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f45996b;

    public e(String... strArr) {
        this.f45995a = Arrays.asList(strArr);
    }

    public final boolean a(int i11, String str) {
        List list = this.f45995a;
        if (i11 < list.size()) {
            boolean z5 = i11 == list.size() - 1;
            String str2 = (String) list.get(i11);
            if (!str2.equals("**")) {
                boolean z11 = str2.equals(str) || str2.equals(Auth.WILDCARD_CLIENTID);
                if (z5 || (i11 == list.size() - 2 && ((String) a2.b.d(1, list)).equals("**"))) {
                    if (z11) {
                        return true;
                    }
                }
            } else {
                if (!z5 && ((String) list.get(i11 + 1)).equals(str)) {
                    if (i11 != list.size() - 2) {
                        if (i11 == list.size() - 3 && ((String) a2.b.d(1, list)).equals("**")) {
                        }
                    }
                    return true;
                }
                if (z5) {
                    return true;
                }
                int i12 = i11 + 1;
                if (i12 >= list.size() - 1) {
                    return ((String) list.get(i12)).equals(str);
                }
            }
        }
        return false;
    }

    public final int b(int i11, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f45995a;
        if (!((String) list.get(i11)).equals("**")) {
            return 1;
        }
        if (i11 != list.size() - 1 && ((String) list.get(i11 + 1)).equals(str)) {
            return 2;
        }
        return 0;
    }

    public final boolean c(int i11, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f45995a;
        if (i11 >= list.size()) {
            return false;
        }
        return ((String) list.get(i11)).equals(str) || ((String) list.get(i11)).equals("**") || ((String) list.get(i11)).equals(Auth.WILDCARD_CLIENTID);
    }

    public final boolean d(int i11, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f45995a;
        return i11 < list.size() - 1 || ((String) list.get(i11)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f45995a.equals(eVar.f45995a)) {
                return false;
            }
            f fVar = this.f45996b;
            f fVar2 = eVar.f45996b;
            if (fVar != null) {
                return fVar.equals(fVar2);
            }
            if (fVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f45995a.hashCode() * 31;
        f fVar = this.f45996b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f45995a);
        sb2.append(",resolved=");
        return a2.b.l(sb2, this.f45996b != null, '}');
    }

    public e(e eVar) {
        this.f45995a = new ArrayList(eVar.f45995a);
        this.f45996b = eVar.f45996b;
    }
}
