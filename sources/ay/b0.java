package ay;

import java.util.HashMap;
import java.util.Locale;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1801c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1802d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1803e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1804f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1805g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f1806h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f1807i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1808j = true;
    public boolean k = true;

    public b0(String str, String str2) {
        this.f1799a = str;
        this.f1800b = str2;
    }

    public final void a(i iVar, boolean z5) {
        bo.y yVar = iVar.f1849h;
        String str = iVar.f1843b;
        if (yVar.getSerializedSize() > 800000) {
            return;
        }
        this.f1808j = this.f1808j && z5;
        HashMap map = this.f1803e;
        map.remove(str);
        HashMap map2 = this.f1802d;
        map2.remove(str);
        i iVar2 = (i) this.f1804f.remove(str);
        if (iVar2 == null) {
            map.put(str, iVar);
        } else {
            if (!iVar2.f1844c.equals(iVar.f1844c)) {
                map2.put(str, iVar);
            }
        }
    }

    public final void b(e eVar, boolean z5) {
        h2 h2Var = eVar.f1831g;
        String str = eVar.f1825a;
        if (h2Var.isEmpty()) {
            return;
        }
        this.k = this.k && z5;
        HashMap map = this.f1805g;
        map.remove(str);
        HashMap map2 = this.f1807i;
        map2.remove(str);
        if (((e) this.f1806h.remove(str)) == null) {
            map.put(str, eVar);
        } else {
            map2.put(str, eVar);
        }
    }

    public final void c(i iVar) {
        String str = iVar.f1843b;
        HashMap map = this.f1803e;
        if (!map.containsKey(str)) {
            this.f1804f.put(str, iVar);
        }
        this.f1802d.remove(str);
        map.remove(str);
    }

    public final boolean d() {
        return this.f1803e.isEmpty() && this.f1802d.isEmpty() && this.f1804f.isEmpty() && this.f1805g.isEmpty() && this.f1806h.isEmpty() && this.f1807i.isEmpty();
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "NPC: [C]%d, [U]%d [D]%d, [CG]%d, [UG]%d, [DG]%d, [NBO]%s, [NGO]%s", Integer.valueOf(this.f1803e.size()), Integer.valueOf(this.f1802d.size()), Integer.valueOf(this.f1804f.size()), Integer.valueOf(this.f1805g.size()), Integer.valueOf(this.f1807i.size()), Integer.valueOf(this.f1806h.size()), Boolean.valueOf(this.f1808j), Boolean.valueOf(this.k));
    }
}
