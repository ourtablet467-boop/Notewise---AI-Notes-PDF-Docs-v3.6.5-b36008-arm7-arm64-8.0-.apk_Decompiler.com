package jx;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.yygg.note.app.purchase.unlimited.StripeUnlimitedActivationFragment;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements TextWatcher {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditText f25344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StripeUnlimitedActivationFragment f25345d;

    public /* synthetic */ i(StripeUnlimitedActivationFragment stripeUnlimitedActivationFragment, EditText editText, int i11) {
        this.f25343b = i11;
        this.f25345d = stripeUnlimitedActivationFragment;
        this.f25344c = editText;
    }

    private final void a(int i11, int i12, int i13, CharSequence charSequence) {
    }

    private final void b(int i11, int i12, int i13, CharSequence charSequence) {
    }

    private final void c(int i11, int i12, int i13, CharSequence charSequence) {
    }

    private final void d(int i11, int i12, int i13, CharSequence charSequence) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f25343b) {
            case 0:
                this.f25345d.F0.K(this.f25344c.getText().toString().trim());
                break;
            default:
                this.f25345d.F0.J(this.f25344c.getText().toString().trim());
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        int i14 = this.f25343b;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        int i14 = this.f25343b;
    }
}
