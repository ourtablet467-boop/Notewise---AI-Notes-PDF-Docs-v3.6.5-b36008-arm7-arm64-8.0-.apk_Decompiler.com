package pr;

import androidx.lifecycle.j0;
import androidx.lifecycle.s0;
import com.yygg.note.app.note.NoteFragment;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s0 f35572c;

    public /* synthetic */ d(s0 s0Var, int i11) {
        this.f35571b = i11;
        this.f35572c = s0Var;
    }

    @Override // androidx.lifecycle.j0
    public final void a(Object obj) {
        int i11 = this.f35571b;
        s0 s0Var = this.f35572c;
        String str = (String) obj;
        switch (i11) {
            case 0:
                if (str != null) {
                    s0Var.d(null, "UnlockPremiumFeatureDialogFragment_RESULT_KEY_WATCH_ADS_COMPLETION_ACTION");
                }
                break;
            default:
                Duration duration = NoteFragment.X0;
                if (str != null) {
                    s0Var.d(null, "UnlockPremiumFeatureDialogFragment_RESULT_KEY_WATCH_ADS_COMPLETION_ACTION");
                }
                break;
        }
    }
}
