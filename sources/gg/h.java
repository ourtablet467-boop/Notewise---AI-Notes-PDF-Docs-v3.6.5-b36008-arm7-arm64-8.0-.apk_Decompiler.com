package gg;

import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f20547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f20548f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f20549a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f20550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f20551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f20552d;

    static {
        Charset.forName("UTF-8");
        f20547e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f20548f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public h(Executor executor, d dVar, d dVar2) {
        this.f20550b = executor;
        this.f20551c = dVar;
        this.f20552d = dVar2;
    }

    public static HashSet b(d dVar) {
        HashSet hashSet = new HashSet();
        e eVarC = dVar.c();
        if (eVarC != null) {
            Iterator<String> itKeys = eVarC.f20528b.keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    public static String c(d dVar, String str) {
        e eVarC = dVar.c();
        if (eVarC == null) {
            return null;
        }
        try {
            return eVarC.f20528b.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(String str, e eVar) {
        if (eVar == null) {
            return;
        }
        synchronized (this.f20549a) {
            try {
                Iterator it = this.f20549a.iterator();
                while (it.hasNext()) {
                    this.f20550b.execute(new a30.b((fg.e) it.next(), str, eVar, 17));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
