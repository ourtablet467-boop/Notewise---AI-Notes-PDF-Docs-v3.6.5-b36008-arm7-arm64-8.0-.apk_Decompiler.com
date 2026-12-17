package g1;

import android.os.ParcelFileDescriptor;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0 f19766c;

    public /* synthetic */ s0(x0 x0Var, int i11) {
        this.f19765b = i11;
        this.f19766c = x0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpen;
        switch (this.f19765b) {
            case 0:
                x0 x0Var = this.f19766c;
                File file = new File(x0Var.f19805b.getAbsolutePath() + x0Var.f19807d);
                x0.f(file);
                return file;
            case 1:
                e1 e1Var = g1.f19667a;
                s0 produceFile = new s0(this.f19766c, 2);
                e1Var.getClass();
                Intrinsics.checkNotNullParameter(produceFile, "produceFile");
                try {
                    parcelFileDescriptorOpen = ParcelFileDescriptor.open((File) produceFile.invoke(), 939524096);
                    try {
                        Intrinsics.checkNotNull(parcelFileDescriptorOpen);
                        f1 f1VarA = e1.a(parcelFileDescriptorOpen);
                        parcelFileDescriptorOpen.close();
                        return f1VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        if (parcelFileDescriptorOpen != null) {
                            parcelFileDescriptorOpen.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    parcelFileDescriptorOpen = null;
                }
                break;
            default:
                x0 x0Var2 = this.f19766c;
                File file2 = new File(x0Var2.f19805b.getAbsolutePath() + x0Var2.f19808e);
                x0.f(file2);
                return file2;
        }
    }
}
