package k8;

import io.ably.lib.rest.Auth;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f26018c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f26019d = null;

    public o(int i11, String str) {
        this.f26016a = 0;
        this.f26017b = null;
        if (i11 == 0) {
            i11 = 1;
        }
        this.f26016a = i11;
        this.f26017b = str;
    }

    public final void a(int i11, String str, String str2) {
        if (this.f26018c == null) {
            this.f26018c = new ArrayList();
        }
        this.f26018c.add(new b(str, i11, str2));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f26016a;
        if (i11 == 2) {
            sb2.append("> ");
        } else if (i11 == 3) {
            sb2.append("+ ");
        }
        String str = this.f26017b;
        if (str == null) {
            str = Auth.WILDCARD_CLIENTID;
        }
        sb2.append(str);
        ArrayList arrayList = this.f26018c;
        int i12 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList.get(i13);
                i13++;
                b bVar = (b) obj;
                sb2.append('[');
                String str2 = bVar.f25910a;
                String str3 = bVar.f25912c;
                sb2.append(str2);
                int iE = z.d.e(bVar.f25911b);
                if (iE == 1) {
                    sb2.append('=');
                    sb2.append(str3);
                } else if (iE == 2) {
                    sb2.append("~=");
                    sb2.append(str3);
                } else if (iE == 3) {
                    sb2.append("|=");
                    sb2.append(str3);
                }
                sb2.append(']');
            }
        }
        ArrayList arrayList2 = this.f26019d;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                sb2.append(':');
                sb2.append((e) obj2);
            }
        }
        return sb2.toString();
    }
}
