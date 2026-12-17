package x00;

import io.realm.v1;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import r60.s;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f44803e = Pattern.compile(" *$");

    @Override // x00.h
    public final v1 b() {
        this.f44787d++;
        v1 v1Var = (v1) this.f44785b.f23942d;
        if (v1Var instanceof u) {
            u uVar = (u) v1Var;
            if (uVar.f37793g.endsWith(" ")) {
                String str = uVar.f37793g;
                Matcher matcher = f44803e.matcher(str);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    uVar.f37793g = df.f.h(iEnd, 0, str);
                }
                return iEnd >= 2 ? new r60.g() : new s();
            }
        }
        return new s();
    }

    @Override // x00.h
    public final char d() {
        return '\n';
    }
}
