package v0;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class n1 extends m1 {
    public n1(s1 s1Var, WindowInsets windowInsets) {
        super(s1Var, windowInsets);
    }

    @Override // v0.q1
    public s1 a() {
        return s1.g(null, this.f41863c.consumeDisplayCutout());
    }

    @Override // v0.q1
    public j e() {
        DisplayCutout displayCutout = this.f41863c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new j(displayCutout);
    }

    @Override // v0.l1, v0.q1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Objects.equals(this.f41863c, n1Var.f41863c) && Objects.equals(this.f41867g, n1Var.f41867g);
    }

    @Override // v0.q1
    public int hashCode() {
        return this.f41863c.hashCode();
    }
}
