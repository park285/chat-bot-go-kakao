package ry0;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ur.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitInputStream.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"LUr/c;", "", "Ljava/io/InputStream;", "inputStream", "<init>", "(Ljava/io/InputStream;)V", "", "width", "a", "(I)I", "I", "available", "b", "unread", "c", "Ljava/io/InputStream;", "", "d", "J", "nrBits", "e", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1078c {
    public static final int f = 8;
    public static final int[] g = {0, 1, 3, 7, 15, 31, 63, 127, 255};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int available;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int unread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InputStream inputStream;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long nrBits;

    public C1078c(InputStream inputStream) {
        Intrinsics.j(inputStream, "inputStream");
        this.inputStream = inputStream;
    }

    public int a(int width) throws IOException {
        int i = 0;
        if (width == 0) {
            return 0;
        }
        if (width < 0 || width > 32) {
            throw new IOException("Bad read width.");
        }
        while (width > 0) {
            if (this.available == 0) {
                int i2 = this.inputStream.read();
                this.unread = i2;
                if (i2 < 0) {
                    throw new IOException("Attempt to read past end.");
                }
                this.available = 8;
            }
            int i3 = this.available;
            int i4 = width > i3 ? i3 : width;
            width -= i4;
            i |= ((this.unread >>> (i3 - i4)) & g[i4]) << width;
            this.nrBits += (long) i4;
            this.available = i3 - i4;
        }
        return i;
    }
}
