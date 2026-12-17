package s7;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f39013b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", RemoteMessageConst.Notification.CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f39014a;

    public d0(c0 c0Var) {
        this.f39014a = c0Var;
    }

    @Override // s7.r
    public final boolean a(Object obj) {
        return f39013b.contains(((Uri) obj).getScheme());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s7.r
    public final q b(Object obj, int i11, int i12, m7.i iVar) {
        com.bumptech.glide.load.data.d aVar;
        Uri uri = (Uri) obj;
        h8.d dVar = new h8.d(uri);
        c0 c0Var = (c0) this.f39014a;
        switch (c0Var.f39008b) {
            case 0:
                aVar = new com.bumptech.glide.load.data.a(c0Var.f39009c, uri, c0Var.f39010d, 0);
                break;
            case 1:
                aVar = new com.bumptech.glide.load.data.a(c0Var.f39009c, uri, c0Var.f39010d, 1);
                break;
            default:
                aVar = new com.bumptech.glide.load.data.n(c0Var.f39009c, uri, c0Var.f39010d);
                break;
        }
        return new q(dVar, aVar);
    }
}
