package s7;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f39020b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f39021a;

    public e0(r rVar) {
        this.f39021a = rVar;
    }

    @Override // s7.r
    public final boolean a(Object obj) {
        return f39020b.contains(((Uri) obj).getScheme());
    }

    @Override // s7.r
    public final q b(Object obj, int i11, int i12, m7.i iVar) {
        return this.f39021a.b(new h(((Uri) obj).toString()), i11, i12, iVar);
    }
}
