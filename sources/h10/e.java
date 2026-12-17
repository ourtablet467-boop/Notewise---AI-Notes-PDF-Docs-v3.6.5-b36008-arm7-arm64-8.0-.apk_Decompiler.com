package h10;

import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface e {
    e a(String str);

    void b();

    e c(g10.d dVar, Object obj);

    e d(i iVar);

    e e(Instant instant);

    default e f(b10.e eVar) {
        if (eVar != null && !eVar.isEmpty()) {
            eVar.forEach(new b10.b(this, 12));
        }
        return this;
    }
}
