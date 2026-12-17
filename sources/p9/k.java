package p9;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends f implements com.google.android.gms.common.api.c {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context context, Looper looper, int i11, h hVar, com.google.android.gms.common.api.j jVar, com.google.android.gms.common.api.k kVar, int i12) {
        p0 p0VarA = p0.a(context);
        n9.e eVar = n9.e.f29947e;
        e0.g(jVar);
        e0.g(kVar);
        super(context, looper, p0VarA, eVar, i11, new o(jVar), new o(kVar), (String) hVar.f34487c);
        Set set = (Set) hVar.f34489e;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.E = set;
    }

    @Override // p9.f
    public final Account h() {
        return null;
    }

    @Override // p9.f
    public final Executor j() {
        return null;
    }

    @Override // p9.f
    public final Set m() {
        return this.E;
    }
}
