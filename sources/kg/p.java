package kg;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import la.w7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f26416c;

    public /* synthetic */ p(Context context, int i11) {
        this.f26415b = i11;
        this.f26416c = context;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        switch (this.f26415b) {
            case 0:
                File fileA = w7.a(this.f26416c, "firebaseSessions/sessionConfigsDataStore.data");
                q.c(fileA);
                return fileA;
            default:
                File fileA2 = w7.a(this.f26416c, "firebaseSessions/sessionDataStore.data");
                q.c(fileA2);
                return fileA2;
        }
    }
}
