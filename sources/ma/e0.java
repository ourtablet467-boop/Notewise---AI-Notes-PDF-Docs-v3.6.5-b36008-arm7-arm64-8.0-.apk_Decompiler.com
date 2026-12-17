package ma;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f28732b;

    public e0(Boolean bool) {
        this.f28732b = bool;
    }

    public static boolean d(e0 e0Var) {
        Serializable serializable = e0Var.f28732b;
        if (serializable instanceof Number) {
            Number number = (Number) serializable;
            if (!(number instanceof BigInteger)) {
                if (!(number instanceof Long)) {
                    if (!(number instanceof Integer)) {
                        if (!(number instanceof Short)) {
                            if (number instanceof Byte) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Number a() {
        Serializable serializable = this.f28732b;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new v0((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String b() {
        Serializable serializable = this.f28732b;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return a().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(serializable.getClass())));
    }

    public final BigInteger c() {
        Serializable serializable = this.f28732b;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (d(this)) {
            return BigInteger.valueOf(a().longValue());
        }
        String strB = b();
        t0.x(strB);
        return new BigInteger(strB);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e0.class == obj.getClass()) {
                e0 e0Var = (e0) obj;
                Serializable serializable = e0Var.f28732b;
                Serializable serializable2 = this.f28732b;
                if (serializable2 == null) {
                    if (serializable == null) {
                    }
                } else if (d(this) && d(e0Var)) {
                    if ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) {
                        return c().equals(e0Var.c());
                    }
                    if (a().longValue() == e0Var.a().longValue()) {
                    }
                } else {
                    if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
                        return serializable2.equals(serializable);
                    }
                    if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
                        if ((serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : t0.g(b())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : t0.g(e0Var.b())) == 0) {
                        }
                    } else {
                        double dDoubleValue = serializable2 instanceof Number ? a().doubleValue() : Double.parseDouble(b());
                        double dDoubleValue2 = serializable instanceof Number ? e0Var.a().doubleValue() : Double.parseDouble(e0Var.b());
                        if (dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.f28732b;
        if (serializable == null) {
            return 31;
        }
        if (d(this)) {
            jDoubleToLongBits = a().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(a().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public e0(String str) {
        Objects.requireNonNull(str);
        this.f28732b = str;
    }

    public e0(v0 v0Var) {
        this.f28732b = v0Var;
    }
}
