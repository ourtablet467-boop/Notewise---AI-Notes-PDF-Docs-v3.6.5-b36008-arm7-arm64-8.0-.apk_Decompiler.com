package x00;

import io.realm.v1;
import java.util.regex.Pattern;
import r60.m;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f44775e = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f44776f = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");

    @Override // x00.h
    public final v1 b() {
        String strA = a(f44775e);
        if (strA != null) {
            String strH = df.f.h(1, 1, strA);
            m mVar = new m(df.f.k("mailto:", strH), null);
            mVar.d(new u(strH));
            return mVar;
        }
        String strA2 = a(f44776f);
        if (strA2 == null) {
            return null;
        }
        String strH2 = df.f.h(1, 1, strA2);
        m mVar2 = new m(strH2, null);
        mVar2.d(new u(strH2));
        return mVar2;
    }

    @Override // x00.h
    public final char d() {
        return '<';
    }
}
