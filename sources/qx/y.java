package qx;

import android.widget.EditText;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.InvalidProtocolBufferException;
import com.yygg.note.app.color.picker.ColorPickerDialogFragment;
import com.yygg.note.app.note.singlepage.SinglePageCacheBitmapView;
import io.realm.s1;
import java.util.function.Consumer;
import uc.f1;
import xy.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37178a;

    public /* synthetic */ y(int i11) {
        this.f37178a = 13;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        bo.y yVarZ = null;
        switch (this.f37178a) {
            case 0:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 1:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 2:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 3:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 4:
                try {
                    ((bh.a) ((lh.f) obj)).close();
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 5:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 6:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 7:
                int i11 = uy.p.f41748p;
                break;
            case 8:
                EditText editText = (EditText) obj;
                f1 f1Var = ColorPickerDialogFragment.f14953b1;
                editText.setOnEditorActionListener(new ax.i(editText, 15));
                break;
            case 9:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 10:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 11:
                ((ListenableFuture) obj).cancel(true);
                break;
            case 12:
                ((SinglePageCacheBitmapView) ((ys.a) obj).f47050b.f5128d).invalidate();
                break;
            case 13:
                ((yn.a) obj).f();
                break;
            case 14:
                ((co.g) obj).g();
                break;
            case 15:
                ((co.q) obj).g();
                break;
            case 16:
                ((s1) obj).f();
                break;
            case 17:
                ((co.d) obj).d();
                break;
            case 18:
                ((co.r) obj).d();
                break;
            case 19:
                ((co.c) obj).w(0L);
                break;
            case 20:
                ((co.g) obj).E(0L);
                break;
            case 21:
                io.realm.p pVar = (io.realm.p) obj;
                try {
                    yVarZ = bo.y.Z(pVar.k("blockData"));
                    break;
                } catch (InvalidProtocolBufferException unused2) {
                }
                if (yVarZ != null && yVarZ.S()) {
                    bo.x xVar = (bo.x) yVarZ.m27toBuilder();
                    l2 l2Var = (l2) yVarZ.H().m27toBuilder();
                    l2Var.n();
                    xVar.u(l2Var);
                    pVar.u("blockData", ((bo.y) xVar.m19build()).toByteArray());
                }
                break;
            case 22:
                ((y.h) obj).a(yVarZ);
                break;
            case 23:
                ((d1) obj).d();
                break;
            case 24:
                ((re.b0) obj).remove();
                break;
            case 25:
                ((d1) obj).a();
                break;
            case 26:
                ((d1) obj).stop();
                break;
            case 27:
                az.h hVarQ = az.j.q();
                hVarQ.m(az.i.STATE_IN_PROGRESS);
                hVarQ.l(0.0f);
                ((yy.o) obj).s((az.j) hVarQ.m19build());
                break;
            case 28:
                az.h hVarQ2 = az.j.q();
                hVarQ2.m(az.i.STATE_FAILED);
                hVarQ2.j();
                ((yy.o) obj).s((az.j) hVarQ2.m19build());
                break;
            default:
                az.h hVarQ3 = az.j.q();
                hVarQ3.m(az.i.STATE_COMPLETED);
                hVarQ3.j();
                ((yy.o) obj).s((az.j) hVarQ3.m19build());
                break;
        }
    }

    public /* synthetic */ y(int i11, byte b11) {
        this.f37178a = i11;
    }
}
