package s30;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f38920b;

    public /* synthetic */ a(Object obj, int i11) {
        this.f38919a = i11;
        this.f38920b = obj;
    }

    public final a a(Serializable serializable) {
        switch (this.f38919a) {
            case 0:
                ((PrintStream) this.f38920b).print(serializable);
                break;
            default:
                ((PrintWriter) this.f38920b).print(serializable);
                break;
        }
        return this;
    }
}
