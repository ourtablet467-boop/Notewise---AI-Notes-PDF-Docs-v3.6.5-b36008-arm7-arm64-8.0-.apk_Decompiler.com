package kq;

import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26664a = new HashMap();

    public final String a() {
        return (String) this.f26664a.get("template_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        HashMap map = this.f26664a;
        String str = CqsJUZKtUNme.SUICeXyyspN;
        if (map.containsKey(str) != cVar.f26664a.containsKey(str)) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(cVar.a())) {
                return false;
            }
            return true;
        }
        if (cVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "MarketplaceTemplateDetailsFragmentArgs{templateId=" + a() + "}";
    }
}
