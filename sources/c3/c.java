package c3;

import ae.s;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Arrays;
import v0.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3907d;

    public c() {
        this.f3904a = 3;
        this.f3907d = new Object[4];
        this.f3905b = 0;
    }

    @Override // v0.w0
    public void a() {
        this.f3906c = true;
    }

    @Override // v0.w0
    public void b() {
        super/*android.view.View*/.setVisibility(0);
        this.f3906c = false;
    }

    @Override // v0.w0
    public void c() {
        if (this.f3906c) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f3907d;
        actionBarContextView.f581g = null;
        super/*android.view.View*/.setVisibility(this.f3905b);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void d(Object obj) {
        int i11;
        int length = ((Object[]) this.f3907d).length;
        int i12 = this.f3905b;
        int i13 = i12 + 1;
        if (i13 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i13 <= length) {
            i11 = length;
        } else {
            i11 = (length >> 1) + length + 1;
            if (i11 < i13) {
                int iHighestOneBit = Integer.highestOneBit(i12);
                i11 = iHighestOneBit + iHighestOneBit;
            }
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
        }
        if (i11 > length || this.f3906c) {
            this.f3907d = Arrays.copyOf((Object[]) this.f3907d, i11);
            this.f3906c = false;
        }
        Object[] objArr = (Object[]) this.f3907d;
        int i14 = this.f3905b;
        this.f3905b = i14 + 1;
        objArr[i14] = obj;
    }

    public String toString() {
        switch (this.f3904a) {
            case 1:
                s sVarX = tc.b.x(this);
                sVarX.d((f00.d) this.f3907d, "callOptions");
                sVarX.f("previousAttempts", String.valueOf(this.f3905b));
                sVarX.e("isTransparentRetry", this.f3906c);
                return sVarX.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c(int i11) {
        this.f3904a = i11;
    }

    public c(FloatingActionButton floatingActionButton) {
        this.f3904a = 5;
        this.f3906c = false;
        this.f3905b = 0;
        this.f3907d = floatingActionButton;
    }

    public c(f00.d dVar, int i11, boolean z5) {
        this.f3904a = 1;
        tc.b.k(dVar, "callOptions");
        this.f3907d = dVar;
        this.f3905b = i11;
        this.f3906c = z5;
    }

    public c(ActionBarContextView actionBarContextView) {
        this.f3904a = 4;
        this.f3907d = actionBarContextView;
        this.f3906c = false;
    }
}
