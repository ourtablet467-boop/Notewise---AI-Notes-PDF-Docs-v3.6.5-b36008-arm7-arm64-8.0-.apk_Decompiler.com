package s7;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f39066b;

    public /* synthetic */ z(r rVar, int i11) {
        this.f39065a = i11;
        this.f39066b = rVar;
    }

    @Override // s7.r
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.f39065a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // s7.r
    public final q b(Object obj, int i11, int i12, m7.i iVar) {
        Uri uriFromFile;
        switch (this.f39065a) {
            case 0:
                String str = (String) obj;
                q qVarB = null;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile != null) {
                    r rVar = this.f39066b;
                    if (rVar.a(uriFromFile)) {
                        qVarB = rVar.b(uriFromFile, i11, i12, iVar);
                    }
                }
                return qVarB;
            default:
                return this.f39066b.b(new h((URL) obj), i11, i12, iVar);
        }
    }
}
