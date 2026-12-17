package bd;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import ko.q;
import ko.x;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cd.a f2682a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public e(byte[] bArr) {
        if (ad.a.f298a.get()) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Given public key's length is not 32.");
        }
        this.f2682a = new cd.a(bArr.length, bArr);
    }

    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = bArr;
        if (bArr3.length != 64) {
            throw new GeneralSecurityException("The length of the signature is not 64.");
        }
        byte[] bArr4 = this.f2682a.f4198a;
        byte[] bArr5 = new byte[bArr4.length];
        System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
        if (bArr3.length == 64) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 32, 64);
            int i11 = 31;
            while (i11 >= 0) {
                int i12 = bArrCopyOfRange[i11] & MessagePack.Code.EXT_TIMESTAMP;
                int i13 = c.f2669b[i11] & MessagePack.Code.EXT_TIMESTAMP;
                if (i12 != i13) {
                    if (i12 >= i13) {
                        break;
                    }
                    MessageDigest messageDigest = (MessageDigest) g.f2683b.f2684a.h();
                    messageDigest.update(bArr3, 0, 32);
                    messageDigest.update(bArr5);
                    messageDigest.update(bArr2);
                    byte[] bArrDigest = messageDigest.digest();
                    long jE = c.e(0, bArrDigest) & 2097151;
                    long jF = (c.f(2, bArrDigest) >> 5) & 2097151;
                    long jE2 = (c.e(5, bArrDigest) >> 2) & 2097151;
                    long jF2 = (c.f(7, bArrDigest) >> 7) & 2097151;
                    long jF3 = (c.f(10, bArrDigest) >> 4) & 2097151;
                    long jE3 = (c.e(13, bArrDigest) >> 1) & 2097151;
                    long jF4 = (c.f(15, bArrDigest) >> 6) & 2097151;
                    long jE4 = (c.e(18, bArrDigest) >> 3) & 2097151;
                    long jE5 = c.e(21, bArrDigest) & 2097151;
                    long jF5 = (c.f(23, bArrDigest) >> 5) & 2097151;
                    long jE6 = (c.e(26, bArrDigest) >> 2) & 2097151;
                    long jF6 = (c.f(28, bArrDigest) >> 7) & 2097151;
                    long jF7 = (c.f(31, bArrDigest) >> 4) & 2097151;
                    long jE7 = (c.e(34, bArrDigest) >> 1) & 2097151;
                    long jF8 = (c.f(36, bArrDigest) >> 6) & 2097151;
                    long jE8 = (c.e(39, bArrDigest) >> 3) & 2097151;
                    long jE9 = c.e(42, bArrDigest) & 2097151;
                    long jF9 = (c.f(44, bArrDigest) >> 5) & 2097151;
                    long jE10 = (c.e(47, bArrDigest) >> 2) & 2097151;
                    long jF10 = (c.f(49, bArrDigest) >> 7) & 2097151;
                    long jF11 = (c.f(52, bArrDigest) >> 4) & 2097151;
                    long jE11 = (c.e(55, bArrDigest) >> 1) & 2097151;
                    long jF12 = (c.f(57, bArrDigest) >> 6) & 2097151;
                    long jF13 = c.f(60, bArrDigest) >> 3;
                    long j11 = (jF13 * 666643) + jF6;
                    long j12 = (jF13 * 470296) + jF7;
                    long j13 = (jF13 * 654183) + jE7;
                    long j14 = jF8 - (jF13 * 997805);
                    long j15 = (jF13 * 136657) + jE8;
                    long j16 = jE9 - (jF13 * 683901);
                    long j17 = (jF12 * 666643) + jE6;
                    long j18 = (jF12 * 470296) + j11;
                    long j19 = (jF12 * 654183) + j12;
                    long j21 = j13 - (jF12 * 997805);
                    long j22 = (jF12 * 136657) + j14;
                    long j23 = j15 - (jF12 * 683901);
                    long j24 = (jE11 * 666643) + jF5;
                    long j25 = (jE11 * 470296) + j17;
                    long j26 = (jE11 * 654183) + j18;
                    long j27 = j19 - (jE11 * 997805);
                    long j28 = (jE11 * 136657) + j21;
                    long j29 = j22 - (jE11 * 683901);
                    long j31 = (jF11 * 666643) + jE5;
                    long j32 = (jF11 * 470296) + j24;
                    long j33 = (jF11 * 654183) + j25;
                    long j34 = j26 - (jF11 * 997805);
                    long j35 = (jF11 * 136657) + j27;
                    long j36 = j28 - (jF11 * 683901);
                    long j37 = (jF10 * 666643) + jE4;
                    long j38 = (jF10 * 470296) + j31;
                    long j39 = (jF10 * 654183) + j32;
                    long j40 = j33 - (jF10 * 997805);
                    long j41 = (jF10 * 136657) + j34;
                    long j42 = j35 - (jF10 * 683901);
                    long j43 = (jE10 * 666643) + jF4;
                    long j44 = (jE10 * 470296) + j37;
                    long j45 = (jE10 * 654183) + j38;
                    long j46 = j39 - (jE10 * 997805);
                    long j47 = (jE10 * 136657) + j40;
                    long j48 = j41 - (jE10 * 683901);
                    long j49 = (j43 + 1048576) >> 21;
                    long j51 = j44 + j49;
                    long j52 = j43 - (j49 << 21);
                    long j53 = (j45 + 1048576) >> 21;
                    long j54 = j46 + j53;
                    long j55 = j45 - (j53 << 21);
                    long j56 = (j47 + 1048576) >> 21;
                    long j57 = j48 + j56;
                    long j58 = j47 - (j56 << 21);
                    long j59 = (j42 + 1048576) >> 21;
                    long j61 = j36 + j59;
                    long j62 = j42 - (j59 << 21);
                    long j63 = (j29 + 1048576) >> 21;
                    long j64 = j23 + j63;
                    long j65 = j29 - (j63 << 21);
                    long j66 = (j16 + 1048576) >> 21;
                    long j67 = jF9 + j66;
                    long j68 = j16 - (j66 << 21);
                    long j69 = (j51 + 1048576) >> 21;
                    long j70 = j55 + j69;
                    long j71 = j51 - (j69 << 21);
                    long j72 = (j54 + 1048576) >> 21;
                    long j73 = j58 + j72;
                    long j74 = j54 - (j72 << 21);
                    long j75 = (j57 + 1048576) >> 21;
                    long j76 = j62 + j75;
                    long j77 = j57 - (j75 << 21);
                    long j78 = (j61 + 1048576) >> 21;
                    long j79 = j65 + j78;
                    long j80 = j61 - (j78 << 21);
                    long j81 = (j64 + 1048576) >> 21;
                    long j82 = j68 + j81;
                    long j83 = j64 - (j81 << 21);
                    long j84 = (j67 * 666643) + jE3;
                    long j85 = (j67 * 470296) + j52;
                    long j86 = (j67 * 654183) + j71;
                    long j87 = j70 - (j67 * 997805);
                    long j88 = (j67 * 136657) + j74;
                    long j89 = j73 - (j67 * 683901);
                    long j90 = (j82 * 666643) + jF3;
                    long j91 = (j82 * 470296) + j84;
                    long j92 = (j82 * 654183) + j85;
                    long j93 = j86 - (j82 * 997805);
                    long j94 = (j82 * 136657) + j87;
                    long j95 = j88 - (j82 * 683901);
                    long j96 = (j83 * 666643) + jF2;
                    long j97 = (j83 * 470296) + j90;
                    long j98 = (j83 * 654183) + j91;
                    long j99 = (j83 * 136657) + j93;
                    long j100 = j94 - (j83 * 683901);
                    long j101 = (j79 * 666643) + jE2;
                    long j102 = (j79 * 470296) + j96;
                    long j103 = (j79 * 654183) + j97;
                    long j104 = (j79 * 136657) + (j92 - (j83 * 997805));
                    long j105 = (j80 * 666643) + jF;
                    long j106 = (j80 * 470296) + j101;
                    long j107 = (j80 * 654183) + j102;
                    long j108 = j103 - (j80 * 997805);
                    long j109 = (j80 * 136657) + (j98 - (j79 * 997805));
                    long j110 = j104 - (j80 * 683901);
                    long j111 = (j76 * 666643) + jE;
                    long j112 = (j76 * 470296) + j105;
                    long j113 = (j76 * 654183) + j106;
                    long j114 = j107 - (j76 * 997805);
                    long j115 = (j76 * 136657) + j108;
                    long j116 = j109 - (j76 * 683901);
                    long j117 = (j111 + 1048576) >> 21;
                    long j118 = j112 + j117;
                    long j119 = j111 - (j117 << 21);
                    long j120 = (j113 + 1048576) >> 21;
                    long j121 = j114 + j120;
                    long j122 = j113 - (j120 << 21);
                    long j123 = (j115 + 1048576) >> 21;
                    long j124 = j116 + j123;
                    long j125 = j115 - (j123 << 21);
                    long j126 = (j110 + 1048576) >> 21;
                    long j127 = (j99 - (j79 * 683901)) + j126;
                    long j128 = j110 - (j126 << 21);
                    long j129 = (j100 + 1048576) >> 21;
                    long j130 = j95 + j129;
                    long j131 = j100 - (j129 << 21);
                    long j132 = (j89 + 1048576) >> 21;
                    long j133 = j77 + j132;
                    long j134 = j89 - (j132 << 21);
                    long j135 = (j118 + 1048576) >> 21;
                    long j136 = j122 + j135;
                    long j137 = j118 - (j135 << 21);
                    long j138 = (j121 + 1048576) >> 21;
                    long j139 = j125 + j138;
                    long j140 = j121 - (j138 << 21);
                    long j141 = (j124 + 1048576) >> 21;
                    long j142 = j128 + j141;
                    long j143 = j124 - (j141 << 21);
                    long j144 = (j127 + 1048576) >> 21;
                    long j145 = j131 + j144;
                    long j146 = j127 - (j144 << 21);
                    long j147 = (j130 + 1048576) >> 21;
                    long j148 = j134 + j147;
                    long j149 = j130 - (j147 << 21);
                    long j150 = (j133 + 1048576) >> 21;
                    long j151 = (j150 * 666643) + j119;
                    long j152 = (j150 * 136657) + j139;
                    long j153 = j151 >> 21;
                    long j154 = (j150 * 470296) + j137 + j153;
                    long j155 = j151 - (j153 << 21);
                    long j156 = j154 >> 21;
                    long j157 = (j150 * 654183) + j136 + j156;
                    long j158 = j154 - (j156 << 21);
                    long j159 = j157 >> 21;
                    long j160 = (j140 - (j150 * 997805)) + j159;
                    long j161 = j157 - (j159 << 21);
                    long j162 = j160 >> 21;
                    long j163 = j152 + j162;
                    long j164 = j160 - (j162 << 21);
                    long j165 = j163 >> 21;
                    long j166 = (j143 - (j150 * 683901)) + j165;
                    long j167 = j163 - (j165 << 21);
                    long j168 = j166 >> 21;
                    long j169 = j142 + j168;
                    long j170 = j166 - (j168 << 21);
                    long j171 = j169 >> 21;
                    long j172 = j146 + j171;
                    long j173 = j169 - (j171 << 21);
                    long j174 = j172 >> 21;
                    long j175 = j145 + j174;
                    long j176 = j172 - (j174 << 21);
                    long j177 = j175 >> 21;
                    long j178 = j149 + j177;
                    long j179 = j175 - (j177 << 21);
                    long j180 = j178 >> 21;
                    long j181 = j148 + j180;
                    long j182 = j178 - (j180 << 21);
                    long j183 = j181 >> 21;
                    long j184 = (j133 - (j150 << 21)) + j183;
                    long j185 = j181 - (j183 << 21);
                    long j186 = j184 >> 21;
                    long j187 = j184 - (j186 << 21);
                    long j188 = (666643 * j186) + j155;
                    long j189 = (654183 * j186) + j161;
                    long j190 = j164 - (997805 * j186);
                    long j191 = (136657 * j186) + j167;
                    long j192 = j170 - (j186 * 683901);
                    long j193 = j188 >> 21;
                    long j194 = (470296 * j186) + j158 + j193;
                    long j195 = j188 - (j193 << 21);
                    long j196 = j194 >> 21;
                    long j197 = j189 + j196;
                    long j198 = j194 - (j196 << 21);
                    long j199 = j197 >> 21;
                    long j200 = j190 + j199;
                    long j201 = j197 - (j199 << 21);
                    long j202 = j200 >> 21;
                    long j203 = j191 + j202;
                    long j204 = j200 - (j202 << 21);
                    long j205 = j203 >> 21;
                    long j206 = j192 + j205;
                    long j207 = j203 - (j205 << 21);
                    long j208 = j206 >> 21;
                    long j209 = j173 + j208;
                    long j210 = j206 - (j208 << 21);
                    long j211 = j209 >> 21;
                    long j212 = j176 + j211;
                    long j213 = j209 - (j211 << 21);
                    long j214 = j212 >> 21;
                    long j215 = j179 + j214;
                    long j216 = j212 - (j214 << 21);
                    long j217 = j215 >> 21;
                    long j218 = j182 + j217;
                    long j219 = j215 - (j217 << 21);
                    long j220 = j218 >> 21;
                    long j221 = j185 + j220;
                    long j222 = j218 - (j220 << 21);
                    long j223 = j221 >> 21;
                    long j224 = j187 + j223;
                    long j225 = j221 - (j223 << 21);
                    bArrDigest[0] = (byte) j195;
                    bArrDigest[1] = (byte) (j195 >> 8);
                    bArrDigest[2] = (byte) ((j195 >> 16) | (j198 << 5));
                    bArrDigest[3] = (byte) (j198 >> 3);
                    bArrDigest[4] = (byte) (j198 >> 11);
                    bArrDigest[5] = (byte) ((j198 >> 19) | (j201 << 2));
                    bArrDigest[6] = (byte) (j201 >> 6);
                    bArrDigest[7] = (byte) ((j201 >> 14) | (j204 << 7));
                    bArrDigest[8] = (byte) (j204 >> 1);
                    bArrDigest[9] = (byte) (j204 >> 9);
                    bArrDigest[10] = (byte) ((j204 >> 17) | (j207 << 4));
                    bArrDigest[11] = (byte) (j207 >> 4);
                    bArrDigest[12] = (byte) (j207 >> 12);
                    bArrDigest[13] = (byte) ((j207 >> 20) | (j210 << 1));
                    bArrDigest[14] = (byte) (j210 >> 7);
                    bArrDigest[15] = (byte) ((j210 >> 15) | (j213 << 6));
                    bArrDigest[16] = (byte) (j213 >> 2);
                    bArrDigest[17] = (byte) (j213 >> 10);
                    bArrDigest[18] = (byte) ((j213 >> 18) | (j216 << 3));
                    bArrDigest[19] = (byte) (j216 >> 5);
                    bArrDigest[20] = (byte) (j216 >> 13);
                    bArrDigest[21] = (byte) j219;
                    bArrDigest[22] = (byte) (j219 >> 8);
                    bArrDigest[23] = (byte) ((j219 >> 16) | (j222 << 5));
                    bArrDigest[24] = (byte) (j222 >> 3);
                    bArrDigest[25] = (byte) (j222 >> 11);
                    bArrDigest[26] = (byte) ((j222 >> 19) | (j225 << 2));
                    bArrDigest[27] = (byte) (j225 >> 6);
                    bArrDigest[28] = (byte) ((j225 >> 14) | (j224 << 7));
                    bArrDigest[29] = (byte) (j224 >> 1);
                    bArrDigest[30] = (byte) (j224 >> 9);
                    bArrDigest[31] = (byte) (j224 >> 17);
                    long[] jArr = new long[10];
                    long[] jArrD = c.d(bArr5);
                    long[] jArr2 = new long[10];
                    jArr2[0] = 1;
                    long[] jArr3 = new long[10];
                    long[] jArr4 = new long[10];
                    long[] jArr5 = new long[10];
                    long[] jArr6 = new long[10];
                    long[] jArr7 = new long[10];
                    c.k(jArr4, jArrD);
                    c.g(jArr5, jArr4, d.f2674a);
                    c.m(jArr4, jArr4, jArr2);
                    c.n(jArr5, jArr5, jArr2);
                    long[] jArr8 = new long[10];
                    c.k(jArr8, jArr5);
                    c.g(jArr8, jArr8, jArr5);
                    c.k(jArr, jArr8);
                    c.g(jArr, jArr, jArr5);
                    c.g(jArr, jArr, jArr4);
                    long[] jArr9 = new long[10];
                    long[] jArr10 = new long[10];
                    long[] jArr11 = new long[10];
                    c.k(jArr9, jArr);
                    c.k(jArr10, jArr9);
                    c.k(jArr10, jArr10);
                    c.g(jArr10, jArr, jArr10);
                    c.g(jArr9, jArr9, jArr10);
                    c.k(jArr9, jArr9);
                    c.g(jArr9, jArr10, jArr9);
                    c.k(jArr10, jArr9);
                    for (int i14 = 1; i14 < 5; i14++) {
                        c.k(jArr10, jArr10);
                    }
                    c.g(jArr9, jArr10, jArr9);
                    c.k(jArr10, jArr9);
                    for (int i15 = 1; i15 < 10; i15++) {
                        c.k(jArr10, jArr10);
                    }
                    c.g(jArr10, jArr10, jArr9);
                    c.k(jArr11, jArr10);
                    for (int i16 = 1; i16 < 20; i16++) {
                        c.k(jArr11, jArr11);
                    }
                    c.g(jArr10, jArr11, jArr10);
                    c.k(jArr10, jArr10);
                    for (int i17 = 1; i17 < 10; i17++) {
                        c.k(jArr10, jArr10);
                    }
                    c.g(jArr9, jArr10, jArr9);
                    c.k(jArr10, jArr9);
                    for (int i18 = 1; i18 < 50; i18++) {
                        c.k(jArr10, jArr10);
                    }
                    c.g(jArr10, jArr10, jArr9);
                    c.k(jArr11, jArr10);
                    for (int i19 = 1; i19 < 100; i19++) {
                        c.k(jArr11, jArr11);
                    }
                    c.g(jArr10, jArr11, jArr10);
                    c.k(jArr10, jArr10);
                    for (int i21 = 1; i21 < 50; i21++) {
                        c.k(jArr10, jArr10);
                    }
                    c.g(jArr9, jArr10, jArr9);
                    c.k(jArr9, jArr9);
                    c.k(jArr9, jArr9);
                    c.g(jArr, jArr9, jArr);
                    c.g(jArr, jArr, jArr8);
                    c.g(jArr, jArr, jArr4);
                    c.k(jArr6, jArr);
                    c.g(jArr6, jArr6, jArr5);
                    c.m(jArr7, jArr6, jArr4);
                    if (c.a(jArr7)) {
                        c.n(jArr7, jArr6, jArr4);
                        if (c.a(jArr7)) {
                            throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                        }
                        c.g(jArr, jArr, d.f2676c);
                    }
                    if (!c.a(jArr) && ((bArr5[31] & MessagePack.Code.EXT_TIMESTAMP) >> 7) != 0) {
                        throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                    }
                    if ((c.c(jArr)[0] & 1) == ((bArr5[31] & MessagePack.Code.EXT_TIMESTAMP) >> 7)) {
                        for (int i22 = 0; i22 < 10; i22++) {
                            jArr[i22] = -jArr[i22];
                        }
                    }
                    c.g(jArr3, jArr, jArrD);
                    b[] bVarArr = new b[8];
                    bVarArr[0] = new b(new q(1, new x(jArr, jArrD, jArr2), jArr3));
                    x xVar = new x(1);
                    long[] jArr12 = (long[]) xVar.f26646d;
                    long[] jArr13 = (long[]) xVar.f26644b;
                    long[] jArr14 = new long[10];
                    gf.h hVar = new gf.h(1, xVar, jArr14);
                    long[] jArr15 = new long[10];
                    c.k(jArr13, jArr);
                    c.k(jArr12, jArrD);
                    c.k(jArr14, jArr2);
                    c.n(jArr14, jArr14, jArr14);
                    long[] jArr16 = (long[]) xVar.f26645c;
                    c.n(jArr16, jArr, jArrD);
                    c.k(jArr15, jArr16);
                    c.n(jArr16, jArr12, jArr13);
                    c.m(jArr12, jArr12, jArr13);
                    c.m(jArr13, jArr15, jArr16);
                    c.m(jArr14, jArr14, jArr12);
                    q qVar = new q(hVar);
                    for (int i23 = 1; i23 < 8; i23++) {
                        c.b(hVar, qVar, bVarArr[i23 - 1]);
                        bVarArr[i23] = new b(new q(hVar));
                    }
                    byte[] bArrJ = c.j(bArrDigest);
                    byte[] bArrJ2 = c.j(bArrCopyOfRange);
                    gf.h hVar2 = new gf.h(1);
                    long[] jArr17 = (long[]) hVar2.f20506d;
                    x xVar2 = (x) hVar2.f20505c;
                    q qVar2 = new q(1);
                    int i24 = 255;
                    while (i24 >= 0 && bArrJ[i24] == 0 && bArrJ2[i24] == 0) {
                        i24--;
                    }
                    while (i24 >= 0) {
                        long[] jArr18 = new long[10];
                        long[] jArr19 = new long[10];
                        long[] jArr20 = new long[10];
                        long[] jArr21 = (long[]) xVar2.f26644b;
                        long[] jArr22 = (long[]) xVar2.f26646d;
                        long[] jArr23 = (long[]) xVar2.f26645c;
                        c.g(jArr18, jArr21, jArr17);
                        c.g(jArr19, jArr23, jArr22);
                        c.g(jArr20, jArr22, jArr17);
                        long[] jArr24 = new long[10];
                        c.k(jArr21, jArr18);
                        c.k(jArr22, jArr19);
                        c.k(jArr17, jArr20);
                        c.n(jArr17, jArr17, jArr17);
                        c.n(jArr23, jArr18, jArr19);
                        c.k(jArr24, jArr23);
                        c.n(jArr23, jArr22, jArr21);
                        c.m(jArr22, jArr22, jArr21);
                        c.m(jArr21, jArr24, jArr23);
                        c.m(jArr17, jArr17, jArr22);
                        byte b11 = bArrJ[i24];
                        if (b11 > 0) {
                            q.b(qVar2, hVar2);
                            c.b(hVar2, qVar2, bVarArr[bArrJ[i24] / 2]);
                        } else if (b11 < 0) {
                            q.b(qVar2, hVar2);
                            c.l(hVar2, qVar2, bVarArr[(-bArrJ[i24]) / 2]);
                        }
                        byte b12 = bArrJ2[i24];
                        if (b12 > 0) {
                            q.b(qVar2, hVar2);
                            c.b(hVar2, qVar2, d.f2678e[bArrJ2[i24] / 2]);
                        } else if (b12 < 0) {
                            q.b(qVar2, hVar2);
                            c.l(hVar2, qVar2, d.f2678e[(-bArrJ2[i24]) / 2]);
                        }
                        i24--;
                    }
                    long[] jArr25 = new long[10];
                    long[] jArr26 = new long[10];
                    long[] jArr27 = new long[10];
                    long[] jArr28 = (long[]) xVar2.f26644b;
                    long[] jArr29 = (long[]) xVar2.f26646d;
                    c.g(jArr25, jArr28, jArr17);
                    c.g(jArr26, (long[]) xVar2.f26645c, jArr29);
                    c.g(jArr27, jArr29, jArr17);
                    long[] jArr30 = new long[10];
                    long[] jArr31 = new long[10];
                    long[] jArr32 = new long[10];
                    long[] jArr33 = new long[10];
                    long[] jArr34 = new long[10];
                    long[] jArr35 = new long[10];
                    long[] jArr36 = new long[10];
                    long[] jArr37 = new long[10];
                    long[] jArr38 = new long[10];
                    long[] jArr39 = new long[10];
                    long[] jArr40 = new long[10];
                    long[] jArr41 = new long[10];
                    long[] jArr42 = new long[10];
                    c.k(jArr33, jArr27);
                    c.k(jArr42, jArr33);
                    c.k(jArr41, jArr42);
                    c.g(jArr34, jArr41, jArr27);
                    c.g(jArr35, jArr34, jArr33);
                    c.k(jArr41, jArr35);
                    c.g(jArr36, jArr41, jArr34);
                    c.k(jArr41, jArr36);
                    c.k(jArr42, jArr41);
                    c.k(jArr41, jArr42);
                    c.k(jArr42, jArr41);
                    c.k(jArr41, jArr42);
                    c.g(jArr37, jArr41, jArr36);
                    c.k(jArr41, jArr37);
                    c.k(jArr42, jArr41);
                    for (int i25 = 2; i25 < 10; i25 += 2) {
                        c.k(jArr41, jArr42);
                        c.k(jArr42, jArr41);
                    }
                    c.g(jArr38, jArr42, jArr37);
                    c.k(jArr41, jArr38);
                    c.k(jArr42, jArr41);
                    for (int i26 = 2; i26 < 20; i26 += 2) {
                        c.k(jArr41, jArr42);
                        c.k(jArr42, jArr41);
                    }
                    c.g(jArr41, jArr42, jArr38);
                    c.k(jArr42, jArr41);
                    c.k(jArr41, jArr42);
                    for (int i27 = 2; i27 < 10; i27 += 2) {
                        c.k(jArr42, jArr41);
                        c.k(jArr41, jArr42);
                    }
                    c.g(jArr39, jArr41, jArr37);
                    c.k(jArr41, jArr39);
                    c.k(jArr42, jArr41);
                    for (int i28 = 2; i28 < 50; i28 += 2) {
                        c.k(jArr41, jArr42);
                        c.k(jArr42, jArr41);
                    }
                    c.g(jArr40, jArr42, jArr39);
                    c.k(jArr42, jArr40);
                    c.k(jArr41, jArr42);
                    for (int i29 = 2; i29 < 100; i29 += 2) {
                        c.k(jArr42, jArr41);
                        c.k(jArr41, jArr42);
                    }
                    c.g(jArr42, jArr41, jArr40);
                    c.k(jArr41, jArr42);
                    c.k(jArr42, jArr41);
                    for (int i31 = 2; i31 < 50; i31 += 2) {
                        c.k(jArr41, jArr42);
                        c.k(jArr42, jArr41);
                    }
                    c.g(jArr41, jArr42, jArr39);
                    c.k(jArr42, jArr41);
                    c.k(jArr41, jArr42);
                    c.k(jArr42, jArr41);
                    c.k(jArr41, jArr42);
                    c.k(jArr42, jArr41);
                    c.g(jArr30, jArr42, jArr35);
                    c.g(jArr31, jArr25, jArr30);
                    c.g(jArr32, jArr26, jArr30);
                    byte[] bArrC = c.c(jArr32);
                    bArrC[31] = (byte) (bArrC[31] ^ ((c.c(jArr31)[0] & 1) << 7));
                    for (int i32 = 0; i32 < 32; i32++) {
                        if (bArrC[i32] != bArr[i32]) {
                            break;
                        }
                    }
                    return;
                }
                i11--;
                bArr3 = bArr;
            }
        }
        throw new GeneralSecurityException("Signature check failed.");
    }
}
