package ww;

import com.yygg.note.app.jni.pdfiumutility.JNIPdfLink;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44741c;

    public f(JNIPdfLink jNIPdfLink) {
        int iAction = jNIPdfLink.action();
        int i11 = 1;
        if (iAction == 1) {
            i11 = 2;
        } else if (iAction == 3) {
            i11 = 3;
        }
        this.f44739a = i11;
        this.f44740b = jNIPdfLink.uriPath();
        this.f44741c = jNIPdfLink.destPageIndex();
    }

    public final int a() {
        if (z.d.b(this.f44739a, 2)) {
            return this.f44741c;
        }
        return -1;
    }

    public final String toString() {
        int iE = z.d.e(this.f44739a);
        if (iE != 1) {
            return iE != 2 ? "unknown" : df.f.l("URI(", this.f44740b, ")");
        }
        Locale locale = Locale.ENGLISH;
        return a2.b.f(this.f44741c, "GOTO(", ")");
    }
}
