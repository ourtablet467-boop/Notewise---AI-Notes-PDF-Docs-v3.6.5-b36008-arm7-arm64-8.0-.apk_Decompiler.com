package u5;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.startup.StartupException;
import com.yygg.note.app.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import oa.v9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f40989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f40990e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f40993c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f40992b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f40991a = new HashMap();

    public a(Context context) {
        this.f40993c = context.getApplicationContext();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a c(Context context) {
        if (f40989d == null) {
            synchronized (f40990e) {
                try {
                    if (f40989d == null) {
                        f40989d = new a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f40989d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f40993c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                loop0: while (true) {
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        hashSet = this.f40992b;
                        if (!zHasNext) {
                            break loop0;
                        }
                        String next = it.next();
                        if (!string.equals(bundle.getString(next, null))) {
                            break;
                        }
                        Class<?> cls = Class.forName(next);
                        if (!b.class.isAssignableFrom(cls)) {
                            break;
                        } else {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException(e10);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Object b(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = this.f40991a;
        if (v9.b()) {
            try {
                Trace.beginSection(v9.c(cls.getSimpleName()));
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                List listA = bVar.a();
                if (!listA.isEmpty()) {
                    Iterator it = listA.iterator();
                    loop0: while (true) {
                        while (true) {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            Class cls2 = (Class) it.next();
                            if (!map.containsKey(cls2)) {
                                b(cls2, hashSet);
                            }
                        }
                    }
                }
                objB = bVar.b(this.f40993c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th3) {
                throw new StartupException(th3);
            }
        }
        Trace.endSection();
        return objB;
    }
}
