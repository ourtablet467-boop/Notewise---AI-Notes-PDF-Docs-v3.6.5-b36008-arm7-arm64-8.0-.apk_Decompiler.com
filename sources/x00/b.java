package x00;

import io.realm.v1;
import java.util.regex.Pattern;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f44777e = i.f44790n;

    @Override // x00.h
    public final v1 b() {
        this.f44787d++;
        char c8 = c();
        if (c8 == '(' || c8 == ')' || c8 == '[' || c8 == ']') {
            return null;
        }
        if (c8 == '\n') {
            r60.g gVar = new r60.g();
            this.f44787d++;
            return gVar;
        }
        if (this.f44787d < this.f44786c.length()) {
            String str = this.f44786c;
            int i11 = this.f44787d;
            if (f44777e.matcher(str.substring(i11, i11 + 1)).matches()) {
                String str2 = this.f44786c;
                int i12 = this.f44787d;
                this.f44784a.getClass();
                u uVar = new u(str2.substring(i12, i12 + 1));
                this.f44787d++;
                return uVar;
            }
        }
        return f("\\");
    }

    @Override // x00.h
    public final char d() {
        return '\\';
    }
}
