package at;

import android.graphics.Matrix;
import android.graphics.Path;
import android.util.Pair;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Matrix f1465b;

    public /* synthetic */ a(Matrix matrix, int i11) {
        this.f1464a = i11;
        this.f1465b = matrix;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1464a) {
            case 0:
                ((wt.b) obj).o(this.f1465b);
                break;
            case 1:
                ((wt.b) obj).o(this.f1465b);
                break;
            case 2:
                ((wt.b) obj).o(this.f1465b);
                break;
            default:
                ((Path) ((Pair) obj).first).transform(this.f1465b);
                break;
        }
    }
}
