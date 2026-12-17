package xf;

import dg.e0;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vf.a f45249c = vf.a.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f45250b;

    public d(e0 e0Var) {
        this.f45250b = e0Var;
    }

    public static boolean d(e0 e0Var, int i11) {
        if (e0Var != null) {
            vf.a aVar = f45249c;
            if (i11 > 1) {
                aVar.f();
                return false;
            }
            for (Map.Entry entry : e0Var.w().entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    String strTrim = str.trim();
                    if (strTrim.isEmpty()) {
                        aVar.f();
                    } else if (strTrim.length() > 100) {
                        aVar.f();
                    } else if (((Long) entry.getValue()) == null) {
                        Objects.toString(entry.getValue());
                        aVar.f();
                        return false;
                    }
                }
                aVar.f();
                return false;
            }
            Iterator it = e0Var.B().iterator();
            while (it.hasNext()) {
                if (!d((e0) it.next(), i11 + 1)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e(e0 e0Var, int i11) {
        Long l11;
        vf.a aVar = f45249c;
        if (e0Var == null) {
            aVar.f();
            return false;
        }
        if (i11 > 1) {
            aVar.f();
            return false;
        }
        String name = e0Var.getName();
        if (name != null) {
            String strTrim = name.trim();
            if (!strTrim.isEmpty() && strTrim.length() <= 100) {
                if (e0Var.z() <= 0) {
                    aVar.f();
                    return false;
                }
                if (!e0Var.C()) {
                    aVar.f();
                    return false;
                }
                if (e0Var.getName().startsWith("_st_") && ((l11 = (Long) e0Var.w().get("_fr_tot")) == null || l11.compareTo((Long) 0L) <= 0)) {
                    aVar.f();
                    return false;
                }
                Iterator it = e0Var.B().iterator();
                while (it.hasNext()) {
                    if (!e((e0) it.next(), i11 + 1)) {
                        return false;
                    }
                }
                for (Map.Entry entry : e0Var.x().entrySet()) {
                    try {
                        e.b((String) entry.getKey(), (String) entry.getValue());
                    } catch (IllegalArgumentException e10) {
                        e10.getLocalizedMessage();
                        aVar.f();
                        return false;
                    }
                }
                return true;
            }
        }
        aVar.f();
        return false;
    }

    @Override // xf.e
    public final boolean a() {
        e0 e0Var = this.f45250b;
        boolean zE = e(e0Var, 0);
        vf.a aVar = f45249c;
        if (!zE) {
            e0Var.getName();
            aVar.f();
            return false;
        }
        if (e0Var.v() <= 0) {
            Iterator it = e0Var.B().iterator();
            do {
                if (it.hasNext()) {
                }
                return true;
            } while (((e0) it.next()).v() <= 0);
        }
        if (!d(e0Var, 0)) {
            aVar.f();
            return false;
        }
        return true;
    }
}
