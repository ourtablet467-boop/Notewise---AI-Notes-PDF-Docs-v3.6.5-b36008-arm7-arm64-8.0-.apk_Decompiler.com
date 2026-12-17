package op;

import cy.g2;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a a() {
        a aVar = new a();
        aVar.f33426a = Optional.empty();
        aVar.f33427b = Optional.empty();
        aVar.f33430e = Optional.empty();
        aVar.f33428c = false;
        aVar.f33433h = (byte) (aVar.f33433h | 1);
        Optional optionalEmpty = Optional.empty();
        if (optionalEmpty == null) {
            throw new NullPointerException("Null downloadingPercentage");
        }
        aVar.f33430e = optionalEmpty;
        aVar.f33431f = false;
        byte b11 = (byte) (aVar.f33433h | 4);
        aVar.f33432g = g2.HOME_VIEW_MODE_GRID;
        aVar.f33429d = false;
        aVar.f33433h = (byte) (b11 | 2);
        return aVar;
    }

    public final long b() {
        b bVar = (b) this;
        Optional optional = bVar.f33434a;
        if (optional.isPresent()) {
            return ((f) optional.get()).f33444b.getCreationTimestamp();
        }
        Optional optional2 = bVar.f33435b;
        if (optional2.isPresent()) {
            return ((d) optional2.get()).f33443b.getCreationTimestamp();
        }
        return 0L;
    }

    public final String c() {
        b bVar = (b) this;
        Optional optional = bVar.f33434a;
        if (optional.isPresent()) {
            return "NOTE_" + ((f) optional.get()).f33444b.getNoteId();
        }
        Optional optional2 = bVar.f33435b;
        if (!optional2.isPresent()) {
            return "INVALID_ITEM";
        }
        return "FOLDER_" + ((d) optional2.get()).f33443b.getId();
    }

    public final boolean d() {
        return h() > 0;
    }

    public final long e() {
        b bVar = (b) this;
        Optional optional = bVar.f33434a;
        if (optional.isPresent()) {
            return ((f) optional.get()).f33444b.getLastUpdatedTimestamp();
        }
        Optional optional2 = bVar.f33435b;
        if (optional2.isPresent()) {
            return ((d) optional2.get()).f33443b.getLastUpdatedTimestamp();
        }
        return 0L;
    }

    public final long f() {
        b bVar = (b) this;
        Optional optional = bVar.f33434a;
        if (optional.isPresent()) {
            return ((f) optional.get()).f33444b.F();
        }
        Optional optional2 = bVar.f33435b;
        if (optional2.isPresent()) {
            return ((d) optional2.get()).f33443b.getLastUpdatedTimestamp();
        }
        return 0L;
    }

    public final String g() {
        b bVar = (b) this;
        Optional optional = bVar.f33434a;
        if (optional.isPresent()) {
            return ((f) optional.get()).f33444b.G();
        }
        Optional optional2 = bVar.f33435b;
        return optional2.isPresent() ? ((d) optional2.get()).f33443b.getName() : "";
    }

    public final long h() {
        b bVar = (b) this;
        Optional optional = bVar.f33434a;
        if (optional.isPresent()) {
            return ((f) optional.get()).f33444b.J();
        }
        Optional optional2 = bVar.f33435b;
        if (optional2.isPresent()) {
            return ((d) optional2.get()).f33443b.x();
        }
        return 0L;
    }
}
