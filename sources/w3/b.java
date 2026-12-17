package w3;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import k2.e0;
import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f43826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43827f;

    public b(int i11, int i12, String str, String str2, String str3, boolean z5) {
        tc.b.e(i12 == -1 || i12 > 0);
        this.f43822a = i11;
        this.f43823b = str;
        this.f43824c = str2;
        this.f43825d = str3;
        this.f43826e = z5;
        this.f43827f = i12;
    }

    public static b d(Map map) {
        boolean z5;
        int i11;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i12;
        List list = (List) map.get("icy-br");
        boolean z11 = true;
        int i13 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i12 = Integer.parseInt(str4) * 1000;
                if (i12 > 0) {
                    z5 = true;
                } else {
                    try {
                        n2.a.u("Invalid bitrate: " + str4);
                        z5 = false;
                        i12 = -1;
                    } catch (NumberFormatException unused) {
                        k2.a.e0("Invalid bitrate header: ", str4);
                        z5 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i12 = -1;
            }
            i11 = i12;
        } else {
            z5 = false;
            i11 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        b bVar = null;
        if (list2 != null) {
            str = (String) list2.get(0);
            z5 = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z5 = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z5 = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z5 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i14 = Integer.parseInt(str5);
                if (i14 > 0) {
                    i13 = i14;
                } else {
                    try {
                        n2.a.u("Invalid metadata interval: " + str5);
                        z11 = z5;
                    } catch (NumberFormatException unused3) {
                        i13 = i14;
                        k2.a.e0("Invalid metadata interval: ", str5);
                    }
                }
                z5 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        int i15 = i13;
        if (z5) {
            bVar = new b(i11, i15, str, str2, str3, zEquals);
        }
        return bVar;
    }

    @Override // k2.g0
    public final void b(e0 e0Var) {
        String str = this.f43824c;
        if (str != null) {
            e0Var.f25488x = str;
        }
        String str2 = this.f43823b;
        if (str2 != null) {
            e0Var.f25487w = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f43822a == bVar.f43822a && Objects.equals(this.f43823b, bVar.f43823b) && Objects.equals(this.f43824c, bVar.f43824c) && Objects.equals(this.f43825d, bVar.f43825d) && this.f43826e == bVar.f43826e && this.f43827f == bVar.f43827f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = (527 + this.f43822a) * 31;
        int iHashCode = 0;
        String str = this.f43823b;
        int iHashCode2 = (i11 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43824c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f43825d;
        if (str3 != null) {
            iHashCode = str3.hashCode();
        }
        return ((((iHashCode3 + iHashCode) * 31) + (this.f43826e ? 1 : 0)) * 31) + this.f43827f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f43824c + "\", genre=\"" + this.f43823b + "\", bitrate=" + this.f43822a + ", metadataInterval=" + this.f43827f;
    }
}
