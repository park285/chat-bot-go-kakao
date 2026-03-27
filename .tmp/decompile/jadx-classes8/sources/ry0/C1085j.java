package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: Ur.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KTCryptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LUr/j;", "", "<init>", "()V", "", "n", "", "c", "(I)J", "", "source", "", "key", "b", "([BLjava/lang/String;)[B", "mode", "a", "([BLjava/lang/String;I)[B", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1085j {
    public static final C1085j a = new C1085j();

    /* JADX INFO: renamed from: Ur.j$a */
    /* JADX INFO: compiled from: KTCryptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0016"}, d2 = {"LUr/j$a;", "", "<init>", "()V", "", "key", "c", "(Ljava/lang/String;)LUr/j$a;", "", "source", "", "mode", "a", "([BI)[B", "", "data", "b", "(BI)B", "I", "lfsr_a", "lfsr_b", "lfsr_c", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int lfsr_a = 301989938;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int lfsr_b = 623357073;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public int lfsr_c = -2004086252;

        public final byte[] a(byte[] source, int mode) {
            Intrinsics.j(source, "source");
            byte[] bArr = new byte[source.length];
            int length = source.length;
            for (int i = 0; i < length; i++) {
                bArr[i] = b(source[i], mode);
            }
            return bArr;
        }

        public final byte b(byte data, int mode) {
            byte b = 0;
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = this.lfsr_a;
                if ((i4 & 1) != 0) {
                    this.lfsr_a = (((-2147483550) ^ i4) >> 1) | Integer.MIN_VALUE;
                    int i5 = this.lfsr_b;
                    if ((i5 & 1) != 0) {
                        this.lfsr_b = ((i5 ^ 1073741856) >> 1) | (-1073741824);
                        i2 = 1;
                    } else {
                        this.lfsr_b = (i5 >> 1) & 1073741823;
                        i2 = 0;
                    }
                } else {
                    this.lfsr_a = (i4 >> 1) & Integer.MAX_VALUE;
                    int i6 = this.lfsr_c;
                    if ((i6 & 1) != 0) {
                        this.lfsr_c = ((i6 ^ 268435458) >> 1) | (-268435456);
                        i = 1;
                    } else {
                        this.lfsr_c = (i6 >> 1) & 268435455;
                        i = 0;
                    }
                }
                b = (byte) ((b << 1) | (i2 ^ i));
            }
            byte b2 = (byte) (data ^ b);
            return (mode == 0 && b2 == 0) ? (byte) (b2 ^ b) : b2;
        }

        public final a c(String key) {
            Intrinsics.j(key, "key");
            byte[] bytes = key.getBytes(Charsets.b);
            Intrinsics.i(bytes, "getBytes(...)");
            int length = bytes.length;
            byte[] bArr = new byte[32];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) key.charAt(i);
            }
            int i2 = 0;
            while (length < 32) {
                bArr[length] = bArr[i2];
                i2++;
                length++;
            }
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = this.lfsr_a << 8;
                this.lfsr_a = i4;
                C1085j c1085j = C1085j.a;
                this.lfsr_a = i4 | ((int) c1085j.c(bArr[i3]));
                int i5 = this.lfsr_b << 8;
                this.lfsr_b = i5;
                this.lfsr_b = i5 | ((int) c1085j.c(bArr[i3 + 4]));
                int i6 = this.lfsr_c << 8;
                this.lfsr_c = i6;
                this.lfsr_c = i6 | ((int) c1085j.c(bArr[i3 + 8]));
            }
            if (this.lfsr_a == 0) {
                this.lfsr_a = 301989938;
            }
            if (this.lfsr_b == 0) {
                this.lfsr_b = 623357073;
            }
            if (this.lfsr_c == 0) {
                this.lfsr_c = -2004086252;
            }
            return this;
        }
    }

    public final byte[] a(byte[] source, String key, int mode) {
        return new a().c(key).a(source, mode);
    }

    public final byte[] b(byte[] source, String key) {
        Intrinsics.j(source, "source");
        Intrinsics.j(key, "key");
        return a(source, key, 1);
    }

    public final long c(int n) {
        return ((long) n) & 4294967295L;
    }
}
