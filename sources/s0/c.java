package s0;

import android.util.Base64;
import com.huawei.hms.network.ai.a0;
import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f38494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38495e;

    public c(String str, List list, String str2, String str3) {
        str.getClass();
        this.f38491a = str;
        str2.getClass();
        this.f38492b = str2;
        this.f38493c = str3;
        list.getClass();
        this.f38494d = list;
        this.f38495e = str + a0.f11194n + str2 + a0.f11194n + str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f38491a + ", mProviderPackage: " + this.f38492b + ", mQuery: " + this.f38493c + ", mCertificates:");
        int i11 = 0;
        while (true) {
            List list = this.f38494d;
            if (i11 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List list2 = (List) list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                sb2.append(vkdmqDzoxZk.DfknjdpXKRDWEqg);
                sb2.append(Base64.encodeToString((byte[]) list2.get(i12), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i11++;
        }
    }
}
