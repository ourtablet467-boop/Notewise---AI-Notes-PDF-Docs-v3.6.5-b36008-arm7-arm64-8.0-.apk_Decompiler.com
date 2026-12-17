package x00;

import io.realm.v1;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f44782e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // x00.h
    public final v1 b() {
        String strA = a(f44782e);
        if (strA != null) {
            return f(q60.b.a(strA));
        }
        return null;
    }

    @Override // x00.h
    public final char d() {
        return '&';
    }
}
