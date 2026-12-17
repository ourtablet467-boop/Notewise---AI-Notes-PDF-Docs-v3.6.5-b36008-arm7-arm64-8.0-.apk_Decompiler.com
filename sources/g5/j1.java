package g5;

import android.util.SparseArray;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f20070a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20071b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f20072c = Collections.newSetFromMap(new IdentityHashMap());

    public final i1 a(int i11) {
        SparseArray sparseArray = this.f20070a;
        i1 i1Var = (i1) sparseArray.get(i11);
        if (i1Var == null) {
            i1Var = new i1();
            sparseArray.put(i11, i1Var);
        }
        return i1Var;
    }
}
